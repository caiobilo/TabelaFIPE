package br.com.alura.TabelaFIPE.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record dadosValor(@JsonAlias ("Valor") String ValorFipe,
                         @JsonAlias("Marca") String marca,
                         @JsonAlias("Modelo") String modelo,
                         @JsonAlias("AnoModelo") Integer anoModelo,
                         @JsonAlias("Combustivel") String combustivel,
                         @JsonAlias("CodigoFipe") String codigoFipe,
                         @JsonAlias("MesReferencia") String mesReferencia
) {
    @Override
    public String toString() {
        return "dadosValor{" +
                "ValorFipe=" + ValorFipe +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", anoModelo=" + anoModelo +
                ", combustivel='" + combustivel + '\'' +
                ", codigoFipe='" + codigoFipe + '\'' +
                ", mesReferencia='" + mesReferencia + '\'' +
                '}';
    }
}
