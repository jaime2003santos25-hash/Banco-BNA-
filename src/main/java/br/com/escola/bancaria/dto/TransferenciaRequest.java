package br.com.escola.bancaria.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class TransferenciaRequest {

    @NotBlank(message = "A conta de origem é obrigatória.")
    private String contaOrigem;

    @NotBlank(message = "A conta de destino é obrigatória.")
    private String contaDestino;

    @NotNull(message = "O valor da transferência é obrigatório.")
    @DecimalMin(value = "0.01", message = "O valor deve ser maior que zero.")
    private BigDecimal valor;

    private boolean simularFalha = false;

    public String getContaOrigem() {
        return contaOrigem;
    }

    public void setContaOrigem(String contaOrigem) {
        this.contaOrigem = contaOrigem;
    }

    public String getContaDestino() {
        return contaDestino;
    }

    public void setContaDestino(String contaDestino) {
        this.contaDestino = contaDestino;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public boolean isSimularFalha() {
        return simularFalha;
    }

    public void setSimularFalha(boolean simularFalha) {
        this.simularFalha = simularFalha;
    }
}