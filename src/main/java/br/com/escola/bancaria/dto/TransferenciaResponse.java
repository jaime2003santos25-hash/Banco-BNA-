package br.com.escola.bancaria.dto;

import java.math.BigDecimal;

public class TransferenciaResponse {

    private String mensagem;
    private String contaOrigem;
    private String contaDestino;
    private BigDecimal valor;

    public TransferenciaResponse() {
    }

    public TransferenciaResponse(
            String mensagem,
            String contaOrigem,
            String contaDestino,
            BigDecimal valor) {

        this.mensagem = mensagem;
        this.contaOrigem = contaOrigem;
        this.contaDestino = contaDestino;
        this.valor = valor;
    }

    public String getMensagem() {
        return mensagem;
    }

    public String getContaOrigem() {
        return contaOrigem;
    }

    public String getContaDestino() {
        return contaDestino;
    }

    public BigDecimal getValor() {
        return valor;
    }
}