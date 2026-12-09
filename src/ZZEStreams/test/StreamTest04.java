package ZZEStreams.test;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class StreamTest04 {
    public static void main(String[] args) {
        List<List<String>> devdojo = new ArrayList<>();
        List<String> graphicDesigners = List.of("Gustavo", "Alana", "Andre");
        List<String> developers = List.of("Faisca", "Fumaca", "Mago");
        List<String> students = List.of("Edson", "Alysson", "Maria Luzia");
        devdojo.add(graphicDesigners);
        devdojo.add(developers);
        devdojo.add(students);

        for (List<String> people : devdojo) {
            for (String person : people) {
                System.out.println(person);
            }

        }
        System.out.println("------------");
        //flatMap servi para tirar o atributo de dentro de outro lugar
        devdojo.stream().flatMap(Collection::stream).forEach(System.out::println);

        List<List<Double>> nums = new ArrayList<>();
        List<Double> inteiros = new ArrayList<>(List.of(1.0,2.0,3.0,4.0));
        List<Double> racionais = new ArrayList<>(List.of(1.4,2.5,3.7,4.9));
        nums.add(inteiros);
        nums.add(racionais);

        for (List<Double> num : nums) {
            for (Double valor : num) {
                System.out.println(valor);
            }

        }

        nums.stream().flatMap(Collection::stream).forEach(System.out::println);

        List<Integer> nums1 = List.of(5, 2, 8, 2, 9, 1);
        nums1.stream().filter(n -> {
            System.out.println("testanto" + n);
            return n > 3;
        });
        List<String> vazia = new ArrayList<>();
        var resultado = vazia.stream().filter(n -> n.startsWith("a")).findFirst();
        System.out.println(resultado);


    }
}
