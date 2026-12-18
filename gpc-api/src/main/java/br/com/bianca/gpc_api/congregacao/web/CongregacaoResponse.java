package br.com.bianca.gpc_api.congregacao.web;

import br.com.bianca.gpc_api.congregacao.dominio.Congregacao;
import br.com.bianca.gpc_api.shared.dominio.Endereco;

public record CongregacaoResponse(Long id, String nome, Endereco endereco) {

    public static CongregacaoResponse de(Congregacao congregacao) {
        return new CongregacaoResponse(
                congregacao.getId(),
                congregacao.getNome(),
                congregacao.getEndereco());
    }
}