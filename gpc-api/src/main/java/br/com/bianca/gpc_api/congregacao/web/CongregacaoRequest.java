package br.com.bianca.gpc_api.congregacao.web;

import br.com.bianca.gpc_api.shared.dominio.Endereco;
import br.com.bianca.gpc_api.shared.web.EnderecoRequest;

public record CongregacaoRequest(String nome, EnderecoRequest endereco) {

    public Endereco paraEndereco() {
        return endereco == null ? null : endereco.paraEndereco();
    }
}