package br.com.alura.TabelaFIPE.services;

public interface IconverteDados {
    <T> T obterDados(String json, Class<T> classe);
}
