package br.com.bianca.gpc_api.shared.web;

import br.com.bianca.gpc_api.shared.dominio.Endereco;

public record EnderecoRequest(
        String cep,
        String logradouro,
        String numero,
        String complemento,
        String bairro,
        String cidade,
        String uf) {

    public Endereco paraEndereco() {
        return new Endereco(cep, logradouro, numero, complemento, bairro, cidade, uf);
    }
}