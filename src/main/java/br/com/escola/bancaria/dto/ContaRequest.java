package br.com.escola.bancaria.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class ContaRequest {

    @NotBlank(message = "O titular é obrigatório.")
    @Size(max = 100, message = "O titular deve ter no máximo 100 caracteres.")
    private String titular;

    @NotBlank(message = "O número da conta é obrigatório.")
    @Size(max = 20, message = "O número deve ter no máximo 20 caracteres.")
    private String numero;

    @NotNull(message = "O saldo é obrigatório.")
    @DecimalMin(value = "0.00", message = "O saldo não pode ser negativo.")
    private BigDecimal saldo;

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }
}