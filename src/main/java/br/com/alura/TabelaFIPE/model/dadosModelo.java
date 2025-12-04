package br.com.alura.TabelaFIPE.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record dadosModelo(  @JsonAlias ("codigo") String codModelo,
                            @JsonAlias ("nome") String nomeModelo){

    @Override
    public String toString() {
        return "dadosModelo{" +
                "codModelo='" + codModelo + '\'' +
                '}';
    }
}
