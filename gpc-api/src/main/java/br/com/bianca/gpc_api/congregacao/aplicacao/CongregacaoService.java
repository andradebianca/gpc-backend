package br.com.bianca.gpc_api.congregacao.aplicacao;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.bianca.gpc_api.congregacao.dominio.Congregacao;
import br.com.bianca.gpc_api.congregacao.dominio.CongregacaoRepository;
import br.com.bianca.gpc_api.shared.dominio.Endereco;
import br.com.bianca.gpc_api.shared.excecao.RecursoNaoEncontradoException;
import br.com.bianca.gpc_api.shared.excecao.RegraDeNegocioException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CongregacaoService {

    private final CongregacaoRepository repository;

    //@PreAuthorize("hasRole('ADMIN')") quando entrar o Spring Security
    @Transactional
    public Congregacao cadastrar(String nome, Endereco endereco) {
        Congregacao congregacao = Congregacao.cadastrar(nome, endereco);
        if (repository.existsByNomeIgnoreCaseAndEnderecoCidadeIgnoreCaseAndEnderecoUf(
                congregacao.getNome(), endereco.cidade(), endereco.uf())) {
            throw duplicada(endereco);
        }
        return repository.save(congregacao);
    }

    //@PreAuthorize("hasRole('ADMIN')") quando entrar o Spring Security
    public List<Congregacao> listar() {
        return repository.findAll(Sort.by("nome"));
    }

    public Congregacao buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Congregação " + id + " não encontrada."));
    }

    @Transactional
    public Congregacao alterarDados(Long id, String nome, Endereco endereco) {
        Congregacao congregacao = buscarPorId(id);
        if (nome != null && endereco != null
                && repository.existsByNomeIgnoreCaseAndEnderecoCidadeIgnoreCaseAndEnderecoUfAndIdNot(
                        nome.strip(), endereco.cidade(), endereco.uf(), id)) {
            throw duplicada(endereco);
        }
        congregacao.alterarDados(nome, endereco);
        return congregacao;
    }

    private RegraDeNegocioException duplicada(Endereco endereco) {
        return new RegraDeNegocioException(
                "Já existe uma congregação com esse nome em " + endereco.cidade() + "/" + endereco.uf() + ".");
    }
} 