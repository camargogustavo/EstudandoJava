package ZZEStreams.test;

import ZZEStreams.dominio.LightNovel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
//Colecao trabalhacom os dados em espaço e strema trabalha com dados no tempo, trabalhando com o fluxo de dados

public class StreamTest01 {
    private static List<LightNovel> lightNovels = new ArrayList<>(List.of(
            new LightNovel("Tensei Shiratta", 8.99),
            new LightNovel("Overlod", 3.99),
            new LightNovel("Violet Evergarden", 5.99),
            new LightNovel("No game no life", 2.99),
            new LightNovel("Fullmetal Alchemist", 5.99),
            new LightNovel("Kumo desuga", 1.99),
            new LightNovel("Mono Gatari", 4.00)
    ));
    public static void main(String[] args) {
        //Stream é uma sequencia de ddados
        //Stream usam operacoes finais
        lightNovels.forEach(System.out::println);
        System.out.println("------------");

        lightNovels.sort(Comparator.comparing(LightNovel::getTitle));
        lightNovels.forEach(System.out::println);
        System.out.println("------------");

        List<String> titulos = new ArrayList<>();
        for (LightNovel lightNovel : lightNovels) {
            if (lightNovel.getPrice() <=4){
                titulos.add(lightNovel.getTitle());
            }
            if (titulos.size() >= 4){ break;}

        }
        titulos.forEach(System.out::println);




    }


}
