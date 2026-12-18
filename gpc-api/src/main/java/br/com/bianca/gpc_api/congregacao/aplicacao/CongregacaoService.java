package br.com.bianca.gpc_api.congregacao.aplicacao;

import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import br.com.bianca.gpc_api.congregacao.dominio.Congregacao;
import br.com.bianca.gpc_api.congregacao.dominio.CongregacaoRepository;
import br.com.bianca.gpc_api.shared.dominio.Endereco;
import br.com.bianca.gpc_api.shared.excecao.RecursoNaoEncontradoException;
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
        congregacao.alterarDados(nome, endereco);
        return congregacao;
    }
}