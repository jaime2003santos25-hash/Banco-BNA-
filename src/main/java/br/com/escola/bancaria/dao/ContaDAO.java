package br.com.escola.bancaria.dao;

import br.com.escola.bancaria.entity.Conta;
import java.util.List;
import java.util.Optional;

public interface ContaDAO {

    Conta salvar(Conta conta);

    Optional<Conta> buscarPorId(Long id);

    Optional<Conta> buscarPorNumero(String numero);

    List<Conta> listarTodas();

    void atualizar(Conta conta);

    void excluir(Conta conta);

    void sincronizar();
}