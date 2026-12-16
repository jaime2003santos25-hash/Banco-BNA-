package br.com.escola.bancaria.dto;

import java.time.LocalDateTime;

public class ErroResponse {

    private LocalDateTime dataHora;
    private int status;
    private String erro;
    private String mensagem;
    private String caminho;

    public ErroResponse() {
        this.dataHora = LocalDateTime.now();
    }

    public ErroResponse(int status, String erro, String mensagem, String caminho) {
        this.dataHora = LocalDateTime.now();
        this.status = status;
        this.erro = erro;
        this.mensagem = mensagem;
        this.caminho = caminho;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public int getStatus() {
        return status;
    }

    public String getErro() {
        return erro;
    }

    public String getMensagem() {
        return mensagem;
    }

    public String getCaminho() {
        return caminho;
    }
}