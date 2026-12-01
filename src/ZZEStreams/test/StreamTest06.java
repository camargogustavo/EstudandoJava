package ZZEStreams.test;

import ZZEStreams.dominio.LightNovel;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StreamTest06 {
    private static List<LightNovel> lightNovels = new ArrayList<>(List.of(
            new LightNovel("Tensei Shiratta", 8.99),
            new LightNovel("Overlod", 3.99),
            new LightNovel("Violet Evergarden", 5.99),
            new LightNovel("No game no life", 2.99),
            new LightNovel("Fullmetal Alchemist", 5.99),
            new LightNovel("Kumo desuga", 1.99),
            new LightNovel("Kumo desuga", 1.99),
            new LightNovel("Mono Gatari", 4.00)
    ));
    public static void main(String[] args) {
        boolean b = lightNovels.stream().anyMatch(ln -> ln.getPrice() > 9); //se tem alguem com o preco maior q ue 9
        System.out.println("Tem alguem com o preco maior que 9: " + (b ? "Verdade" : "Falso"));

        boolean b1 = lightNovels.stream().allMatch(ln -> ln.getPrice() > 0);//se todos da lista forem maior que zero true se nao false
        System.out.println("Todos elementos da lista forem maior que zero true se nao false: " + (b1 ? "Verdade" : "Falso"));

        boolean b2 = lightNovels.stream().noneMatch(ln -> ln.getPrice() < 0);//nenhum elemento é menor que zero
        System.out.println("nenhum elemento é menor que zero: " + (b2 ? "Verdade" : "Falso"));

        lightNovels.stream()
                .filter(ln -> ln.getPrice() > 3)
                .findAny()
                .ifPresent(System.out::println);

        lightNovels.stream()
                .filter(ln -> ln.getPrice() > 3)
                .sorted(Comparator.comparing(LightNovel::getPrice))
                .findFirst()
                .ifPresent(System.out::println);

        lightNovels.stream()
                .filter(ln -> ln.getPrice() > 3).min(Comparator.comparing(LightNovel::getPrice))
                .ifPresent(System.out::println);
    }

}
