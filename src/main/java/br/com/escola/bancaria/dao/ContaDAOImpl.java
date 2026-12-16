package br.com.escola.bancaria.dao;

import br.com.escola.bancaria.entity.Conta;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ContaDAOImpl implements ContaDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Conta salvar(Conta conta) {
        entityManager.persist(conta);
        return conta;
    }

    @Override
    public Optional<Conta> buscarPorId(Long id) {
        return Optional.ofNullable(
            entityManager.find(Conta.class, id)
        );
    }

    @Override
    public Optional<Conta> buscarPorNumero(String numero) {
        List<Conta> resultado = entityManager.createQuery(
            "SELECT c FROM Conta c WHERE c.numero = :numero",
            Conta.class
        )
        .setParameter("numero", numero)
        .getResultList();

        return resultado.stream().findFirst();
    }

    @Override
    public List<Conta> listarTodas() {
        return entityManager.createQuery(
            "SELECT c FROM Conta c ORDER BY c.id",
            Conta.class
        ).getResultList();
    }

    @Override
    public void atualizar(Conta conta) {
        entityManager.merge(conta);
    }

    @Override
    public void excluir(Conta conta) {
        entityManager.remove(
            entityManager.contains(conta)
                ? conta
                : entityManager.merge(conta)
        );
    }

    @Override
    public void sincronizar() {
        entityManager.flush();
    }
}