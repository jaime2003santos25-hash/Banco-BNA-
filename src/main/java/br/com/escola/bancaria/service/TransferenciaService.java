package br.com.escola.bancaria.service;

import br.com.escola.bancaria.dao.ContaDAO;
import br.com.escola.bancaria.dto.TransferenciaRequest;
import br.com.escola.bancaria.dto.TransferenciaResponse;
import br.com.escola.bancaria.entity.Conta;
import br.com.escola.bancaria.exception.RecursoNaoEncontradoException;
import br.com.escola.bancaria.exception.RegraNegocioException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class TransferenciaService {

    private final ContaDAO contaDAO;

    public TransferenciaService(ContaDAO contaDAO) {
        this.contaDAO = contaDAO;
    }

    @Transactional
    public TransferenciaResponse transferir(TransferenciaRequest request) {

        if (request.getContaOrigem().equals(request.getContaDestino())) {
            throw new RegraNegocioException(
                "A conta de origem e destino não podem ser iguais."
            );
        }

        Conta origem = contaDAO.buscarPorNumero(request.getContaOrigem())
            .orElseThrow(() ->
                new RecursoNaoEncontradoException(
                    "Conta de origem não encontrada."
                )
            );

        Conta destino = contaDAO.buscarPorNumero(request.getContaDestino())
            .orElseThrow(() ->
                new RecursoNaoEncontradoException(
                    "Conta de destino não encontrada."
                )
            );

        BigDecimal valor = request.getValor();

        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RegraNegocioException(
                "O valor da transferência deve ser maior que zero."
            );
        }

        if (origem.getSaldo().compareTo(valor) < 0) {
            throw new RegraNegocioException(
                "Saldo insuficiente para realizar a transferência."
            );
        }

        origem.setSaldo(origem.getSaldo().subtract(valor));

        contaDAO.atualizar(origem);
        contaDAO.sincronizar();

        if (request.isSimularFalha()) {
            throw new IllegalStateException(
                "Falha simulada para testar o rollback."
            );
        }

        destino.setSaldo(destino.getSaldo().add(valor));

        contaDAO.atualizar(destino);

        return new TransferenciaResponse(
            "Transferência realizada com sucesso.",
            origem.getNumero(),
            destino.getNumero(),
            valor
        );
    }
}