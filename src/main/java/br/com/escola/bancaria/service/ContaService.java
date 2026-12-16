package br.com.escola.bancaria.service;

import br.com.escola.bancaria.dao.ContaDAO;
import br.com.escola.bancaria.dto.ContaRequest;
import br.com.escola.bancaria.dto.ContaResponse;
import br.com.escola.bancaria.entity.Conta;
import br.com.escola.bancaria.exception.ConflitoException;
import br.com.escola.bancaria.exception.RecursoNaoEncontradoException;
import br.com.escola.bancaria.exception.RegraNegocioException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ContaService {

    private final ContaDAO contaDAO;

    public ContaService(ContaDAO contaDAO) {
        this.contaDAO = contaDAO;
    }

    @Transactional
    public ContaResponse cadastrar(ContaRequest request) {

        if (contaDAO.buscarPorNumero(request.getNumero()).isPresent()) {
            throw new ConflitoException("Já existe uma conta com esse número.");
        }

        if (request.getSaldo().signum() < 0) {
            throw new RegraNegocioException("O saldo não pode ser negativo.");
        }

        Conta conta = new Conta(
            request.getTitular(),
            request.getNumero(),
            request.getSaldo()
        );

        return ContaResponse.deConta(contaDAO.salvar(conta));
    }

    @Transactional(readOnly = true)
    public List<ContaResponse> listarTodas() {
        return contaDAO.listarTodas()
            .stream()
            .map(ContaResponse::deConta)
            .toList();
    }

    @Transactional(readOnly = true)
    public ContaResponse buscarPorId(Long id) {
        Conta conta = contaDAO.buscarPorId(id)
            .orElseThrow(() ->
                new RecursoNaoEncontradoException("Conta não encontrada.")
            );

        return ContaResponse.deConta(conta);
    }

    @Transactional
    public ContaResponse atualizar(Long id, ContaRequest request) {

        Conta conta = contaDAO.buscarPorId(id)
            .orElseThrow(() ->
                new RecursoNaoEncontradoException("Conta não encontrada.")
            );

        contaDAO.buscarPorNumero(request.getNumero())
            .filter(existente -> !existente.getId().equals(id))
            .ifPresent(existente -> {
                throw new ConflitoException("Esse número já pertence a outra conta.");
            });

        if (request.getSaldo().signum() < 0) {
            throw new RegraNegocioException("O saldo não pode ser negativo.");
        }

        conta.setTitular(request.getTitular());
        conta.setNumero(request.getNumero());
        conta.setSaldo(request.getSaldo());

        contaDAO.atualizar(conta);

        return ContaResponse.deConta(conta);
    }

    @Transactional
    public void excluir(Long id) {

        Conta conta = contaDAO.buscarPorId(id)
            .orElseThrow(() ->
                new RecursoNaoEncontradoException("Conta não encontrada.")
            );

        contaDAO.excluir(conta);
    }
}