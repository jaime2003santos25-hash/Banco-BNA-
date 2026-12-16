package br.com.escola.bancaria.dto;

import br.com.escola.bancaria.entity.Conta;
import java.math.BigDecimal;

public class ContaResponse {

    private Long id;
    private String titular;
    private String numero;
    private BigDecimal saldo;

    public ContaResponse() {
    }

    public ContaResponse(Long id, String titular, String numero, BigDecimal saldo) {
        this.id = id;
        this.titular = titular;
        this.numero = numero;
        this.saldo = saldo;
    }

    public static ContaResponse deConta(Conta conta) {
        return new ContaResponse(
            conta.getId(),
            conta.getTitular(),
            conta.getNumero(),
            conta.getSaldo()
        );
    }

    public Long getId() {
        return id;
    }

    public String getTitular() {
        return titular;
    }

    public String getNumero() {
        return numero;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }
}