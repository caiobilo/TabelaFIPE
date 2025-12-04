package br.com.alura.TabelaFIPE.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record dadosVeiculo(@JsonAlias ("codigo") String CodigoVeiculo,
                           @JsonAlias ("nome") String NomeVeiculo){


}
