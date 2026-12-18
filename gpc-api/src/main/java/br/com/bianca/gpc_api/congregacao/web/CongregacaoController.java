package br.com.bianca.gpc_api.congregacao.web;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import br.com.bianca.gpc_api.congregacao.aplicacao.CongregacaoService;
import br.com.bianca.gpc_api.congregacao.dominio.Congregacao;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/congregacoes")
@RequiredArgsConstructor
public class CongregacaoController {

    private final CongregacaoService service;

    @PostMapping
    public ResponseEntity<CongregacaoResponse> cadastrar(@RequestBody CongregacaoRequest requisicao) {
    Congregacao congregacao = service.cadastrar(requisicao.nome(), requisicao.paraEndereco());
    return ResponseEntity.status(HttpStatus.CREATED).body(CongregacaoResponse.de(congregacao));
    }

    @GetMapping("/{id}")
    public CongregacaoResponse buscar(@PathVariable Long id) {
    Congregacao congregacao = service.buscarPorId(id);
    return CongregacaoResponse.de(congregacao);
    }

    @GetMapping
    public List<CongregacaoResponse> listar() {
    return service.listar().stream()
            .map(CongregacaoResponse::de)
            .toList();
    }

    @PutMapping("/{id}")
    public CongregacaoResponse alterarDados(@PathVariable Long id, @RequestBody CongregacaoRequest requisicao) {
    Congregacao congregacao = service.alterarDados(id, requisicao.nome(), requisicao.paraEndereco());
    return CongregacaoResponse.de(congregacao);
    }
    
}