package br.com.domus.app.service.excecoes;

public class RegraNegocio extends RuntimeException{
    public RegraNegocio(String mensagem){
        super(mensagem);
    }
}
