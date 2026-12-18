package br.com.bianca.gpc_api.congregacao.aplicacao;

import org.springframework.stereotype.Service;

import br.com.bianca.gpc_api.congregacao.dominio.Congregacao;
import br.com.bianca.gpc_api.congregacao.dominio.CongregacaoRepository;
import br.com.bianca.gpc_api.shared.dominio.Endereco;
import br.com.bianca.gpc_api.shared.excecao.RecursoNaoEncontradoException;
import jakarta.transaction.TransactionScoped;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

//@PreAuthorize("hasRole('ADMIN')")

@Service
@RequiredArgsConstructor
public class CongregacaoService {
    
    private final CongregacaoRepository repository;

    public Congregacao cadastrar(String nome, Endereco endereco){
        Congregacao congregacao = Congregacao.cadastrar(nome, endereco);
        return repository.save(congregacao);
    }

    public Congregacao buscarPorId(Long id){
        return repository.findById(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Congregação" + id + " não encontrada."));    
    }

    @Transactional
    public Congregacao alterarDados(Long id, String nome, Endereco endereco) {
        Congregacao congregacao = buscarPorId(id);
        congregacao.alterarDados(nome, endereco);
        return congregacao;
    }

}
