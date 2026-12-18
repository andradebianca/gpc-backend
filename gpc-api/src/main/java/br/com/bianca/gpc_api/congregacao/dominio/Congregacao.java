package br.com.bianca.gpc_api.congregacao.dominio;

import br.com.bianca.gpc_api.shared.dominio.Endereco;
import br.com.bianca.gpc_api.shared.excecao.RegraDeNegocioException;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "congregacao")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Congregacao {

    private static final int TAMANHO_MAXIMO_NOME = 150;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = TAMANHO_MAXIMO_NOME)
    private String nome;

    @Embedded
    private Endereco endereco;

    public static Congregacao cadastrar(String nome, Endereco endereco) {
        Congregacao congregacao = new Congregacao();
        congregacao.nome = nome == null ? null : nome.strip();
        congregacao.endereco = endereco;
        congregacao.validarRegras();
        return congregacao;
    }

    public void alterarDados(String nome, Endereco endereco) {
        this.nome = nome == null ? null : nome.strip();
        this.endereco = endereco;
        validarRegras();
    }

    private void validarRegras() {
        if (nome == null || nome.isEmpty()) {
            throw new RegraDeNegocioException("O nome da congregação é obrigatório.");
        }
        if (nome.length() > TAMANHO_MAXIMO_NOME) {
            throw new RegraDeNegocioException(
                    "O nome da congregação deve ter no máximo " + TAMANHO_MAXIMO_NOME + " caracteres.");
        }
        if (endereco == null) {
            throw new RegraDeNegocioException("O endereço da congregação é obrigatório.");
        }
    }

}