package br.com.bianca.gpc_api;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TesteController {

    @GetMapping("/teste")
    public Map<String, String> teste() {
        return Map.of("teste", "a julia é sapatao");
    }
}