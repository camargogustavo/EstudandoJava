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



    }
}
