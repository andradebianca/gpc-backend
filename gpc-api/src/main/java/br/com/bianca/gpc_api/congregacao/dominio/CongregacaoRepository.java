package br.com.bianca.gpc_api.congregacao.dominio;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CongregacaoRepository extends JpaRepository<Congregacao, Long> {
    boolean existsByNomeIgnoreCaseAndEnderecoCidadeIgnoreCaseAndEnderecoUf(
        String nome, String cidade, String uf);

    boolean existsByNomeIgnoreCaseAndEnderecoCidadeIgnoreCaseAndEnderecoUfAndIdNot(
        String nome, String cidade, String uf, Long id);
}