package br.com.alura.TabelaFIPE.principal;


import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import br.com.alura.TabelaFIPE.model.*;
import br.com.alura.TabelaFIPE.services.consumoAPI;
import br.com.alura.TabelaFIPE.services.converteDados;

public class Principal {
    private Scanner leitura = new Scanner(System.in);

    private consumoAPI consumo = new consumoAPI();

    private converteDados conversor = new converteDados();

    private final String ENDERECO = "https://parallelum.com.br/fipe/api/v1/";

    public void exibeMenu() {
        System.out.println("---- OPÇÕES ----");
        System.out.println("Carros");
        System.out.println("Motos");
        System.out.println("Caminhões");
        System.out.println("Digite uma das opções para consultar valores: ");
        var opcao = leitura.nextLine();
        var json =consumo.obterDados(ENDERECO +  opcao + "/marcas");
        List<dadosOpcao> marcas = conversor.obterLista(json, dadosOpcao.class);
        marcas.stream()
                .sorted(Comparator.comparing (dadosOpcao::Marca))
                .map(e -> "Codigo: " + e.CodOpcao() + " Nome: " + e.Marca())
                .forEach(System.out::println);


        System.out.println("Informe o código da marca para consulta: ");
        var codigo = leitura.nextLine();
        var jsonCodigo = consumo.obterDados(ENDERECO + opcao + "/marcas/" + codigo + "/modelos" );
        responseModelos response = conversor.obterDados(jsonCodigo, responseModelos.class);
        List<dadosModelo> modelos = response.modelos();
        modelos.stream()
                .sorted(Comparator.comparing(dadosModelo:: nomeModelo))
                .map(m -> "Codigo: " + m.codModelo() + " Nome: " + m.nomeModelo())
                .forEach(System.out::println);

        System.out.println("Digite um trecho do nome do veículo para consulta: ");
        var veiculo = leitura.nextLine();
        //var jsonVeiculo = consumo.obterDados(ENDERECO + opcao + "/marcas/" + codigo + "/modelos" + veiculo + "/anos");
        List<dadosModelo> veiculos =modelos.stream()
                        .filter(m -> m.nomeModelo().toLowerCase().contains(veiculo.toLowerCase()))
                        .sorted(Comparator.comparing(dadosModelo::nomeModelo))
                        .toList();
        veiculos.forEach(m -> System.out.println("Código: " + m.codModelo() + " Nome: " + m.nomeModelo()));

        System.out.println("Digite o código do modelo para verificar os valores da FIPE: ");
        var modelo = leitura.nextLine();
        var jsonValor = consumo.obterDados(ENDERECO + opcao + "/marcas/" + codigo + "/modelos/" + modelo + "/anos/");
        List<dadosAno> anos = conversor.obterLista(jsonValor, dadosAno.class);


        anos.forEach(a -> {
            String urlValor = ENDERECO + opcao +
                    "/marcas/" + codigo +
                    "/modelos/" + modelo +
                    "/anos/" + a.codigo();

            var jsonAnoValor = consumo.obterDados(urlValor);
            dadosValor valorFipe = conversor.obterDados(jsonAnoValor, dadosValor.class);

            System.out.println("\n===== Ano: " + a.codigo() + " =====");
            System.out.println("Valor: " + valorFipe.ValorFipe());
            System.out.println("Marca: " + valorFipe.marca());
            System.out.println("Modelo: " + valorFipe.modelo());
            System.out.println("Ano Modelo: " + valorFipe.anoModelo());
            System.out.println("Combustível: " + valorFipe.combustivel());
            System.out.println("Código FIPE: " + valorFipe.codigoFipe());
            System.out.println("Mês Referência: " + valorFipe.mesReferencia());
        });
    }

}
