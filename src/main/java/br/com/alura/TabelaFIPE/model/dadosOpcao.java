package br.com.alura.TabelaFIPE.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record dadosOpcao(@JsonAlias ("codigo") String CodOpcao,
                         @JsonAlias("nome") String Marca) {

}
