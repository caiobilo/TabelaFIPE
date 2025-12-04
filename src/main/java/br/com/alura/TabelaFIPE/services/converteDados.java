package br.com.alura.TabelaFIPE.services;

import br.com.alura.TabelaFIPE.model.dadosOpcao;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

public class converteDados implements IconverteDados {
    //responsavel por ler o json e converter para objetos Java
    private ObjectMapper mapper = new ObjectMapper();

    @Override
    public <T> T obterDados(String json, Class<T> classe) {
        try {
            return mapper.readValue(json, classe);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public <T> List<T> obterLista(String jsonCodigo, Class<T> classe) {
        try {
            return mapper.readValue(jsonCodigo,
                    mapper.getTypeFactory().constructCollectionType(List.class, classe));
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
