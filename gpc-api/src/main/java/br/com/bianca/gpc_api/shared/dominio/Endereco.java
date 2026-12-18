package br.com.bianca.gpc_api.shared.dominio;

import java.util.Set;

import br.com.bianca.gpc_api.shared.excecao.RegraDeNegocioException;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public record Endereco(
        @Column(nullable = false, length = 8) String cep,
        @Column(nullable = false, length = 150) String logradouro,
        @Column(nullable = false, length = 10) String numero,
        @Column(length = 100) String complemento,
        @Column(nullable = false, length = 100) String bairro,
        @Column(nullable = false, length = 100) String cidade,
        @Column(nullable = false, length = 2) String uf) {

    private static final Set<String> UFS = Set.of(
            "AC", "AL", "AP", "AM", "BA", "CE", "DF", "ES", "GO", "MA", "MT", "MS", "MG", "PA",
            "PB", "PR", "PE", "PI", "RJ", "RN", "RS", "RO", "RR", "SC", "SP", "SE", "TO");

    public Endereco {
        cep = cep == null ? null : cep.replaceAll("[^0-9]", "");
        logradouro = obrigatorio(logradouro, "logradouro", 150);
        numero = obrigatorio(numero, "número", 10);
        complemento = opcional(complemento, "complemento", 100);
        bairro = obrigatorio(bairro, "bairro", 100);
        cidade = obrigatorio(cidade, "cidade", 100);
        uf = uf == null ? null : uf.strip().toUpperCase();

        if (cep == null || !cep.matches("[0-9]{8}")) {
            throw new RegraDeNegocioException("O CEP deve ter 8 dígitos.");
        }
        if (uf == null || !UFS.contains(uf)) {
            throw new RegraDeNegocioException("UF inválida.");
        }
    }

    private static String obrigatorio(String valor, String campo, int tamanhoMaximo) {
        String limpo = valor == null ? "" : valor.strip();
        if (limpo.isEmpty()) {
            throw new RegraDeNegocioException("O campo " + campo + " do endereço é obrigatório.");
        }
        if (limpo.length() > tamanhoMaximo) {
            throw new RegraDeNegocioException(
                    "O campo " + campo + " do endereço deve ter no máximo " + tamanhoMaximo + " caracteres.");
        }
        return limpo;
    }

    private static String opcional(String valor, String campo, int tamanhoMaximo) {
        if (valor == null || valor.isBlank()) {
            return null;
        }
        return obrigatorio(valor, campo, tamanhoMaximo);
    }
}