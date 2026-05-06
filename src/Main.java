package tpstreams;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {

    public static void main(String[] args) {

        // =========================
        // Seccion 1
        // =========================

        System.out.println("EJERCICIO 1.1");

        Predicate<Integer> esPar = n -> n % 2 == 0;
        System.out.println("10 es par? " + esPar.test(10));

        Function<String, Integer> longitudTexto = texto -> texto.length();
        System.out.println("Longitud de Hola: " + longitudTexto.apply("Hola"));

        Consumer<Integer> imprimirNumero = n -> System.out.println("Numero recibido: " + n);
        imprimirNumero.accept(25);

        Supplier<Double> numeroAleatorio = () -> Math.random();
        System.out.println("Numero aleatorio: " + numeroAleatorio.get());


        System.out.println("\nEJERCICIO 1.2");

        List<String> textos = new ArrayList<>();
        textos.add("Java");
        textos.add("Programacion");
        textos.add("Sol");
        textos.add("Lambda");
        textos.add("Streams");

        textos.sort((a, b) -> a.length() - b.length());

        System.out.println("Textos ordenados por longitud:");
        System.out.println(textos);


        System.out.println("\nEJERCICIO 1.3");

        IntPredicate esParPrimitivo = n -> n % 2 == 0;
        System.out.println("7 es par? " + esParPrimitivo.test(7));

        ToIntFunction<String> longitudPrimitiva = texto -> texto.length();
        System.out.println("Longitud de NetBeans: " + longitudPrimitiva.applyAsInt("NetBeans"));


        // =========================
        // Seccion 2
        // =========================

        System.out.println("\nEJERCICIO 2.1");

        long cantidad = Stream.of(2, 5, 3, 3, 6, 2, 4)
                .distinct()
                .skip(1)
                .limit(3)
                .count();

        System.out.println("Cantidad resultante: " + cantidad);


        System.out.println("\nEJERCICIO 2.2");

        long mayoresA3 = Stream.of(1, 2, 3, 4, 5, 6, 7)
                .filter(s -> s > 3)
                .peek(n -> System.out.println("Valor que fluye: " + n))
                .count();

        System.out.println("Cantidad de mayores a 3: " + mayoresA3);


        // =========================
        // Seccion 3
        // =========================

        System.out.println("\nEJERCICIO 3.1");

        Stream.of("Juan", "Maria", "Ana")
                .map(s -> s.toUpperCase())
                .forEach(s -> System.out.println(s));


        System.out.println("\nEJERCICIO 3.2");

        int sumaLetras = Stream.of("Juan", "Maria", "Ana")
                .mapToInt(s -> s.length())
                .sum();

        System.out.println("Suma total de letras: " + sumaLetras);


        System.out.println("\nEJERCICIO 3.3");

        List<List<String>> datos = Arrays.asList(
                Arrays.asList("Juan", "Maria"),
                Arrays.asList("Ana", "Roberto"),
                Arrays.asList("Luis", "Carolina")
        );

        long nombresMasDe4 = datos.stream()
                .flatMap(l -> l.stream())
                .filter(nombre -> nombre.length() > 4)
                .count();

        System.out.println("Cantidad de nombres con mas de 4 caracteres: " + nombresMasDe4);


        System.out.println("\nEJERCICIO 3.4");

        System.out.println("Orden natural:");
        Stream.of("Pera", "Manzana", "Kiwi", "Banana")
                .sorted()
                .forEach(s -> System.out.println(s));

        System.out.println("Orden por longitud:");
        Stream.of("Pera", "Manzana", "Kiwi", "Banana")
                .sorted((a, b) -> a.length() - b.length())
                .forEach(s -> System.out.println(s));


        // =========================
        // Seccion 4
        // =========================

        System.out.println("\nEJERCICIO 4.1");

        boolean hayMayorA5 = Stream.of(2, 5, 7, 3, 6, 2, 3)
                .anyMatch(n -> n > 5);

        boolean todosMayoresA0 = Stream.of(2, 5, 7, 3, 6, 2, 3)
                .allMatch(n -> n > 0);

        boolean ningunoNegativo = Stream.of(2, 5, 7, 3, 6, 2, 3)
                .noneMatch(n -> n < 0);

        System.out.println("Hay alguno mayor a 5? " + hayMayorA5);
        System.out.println("Todos son mayores a 0? " + todosMayoresA0);
        System.out.println("Ninguno es negativo? " + ningunoNegativo);


        System.out.println("\nEJERCICIO 4.2");

        Optional<Integer> primerPar = Stream.of(1, 3, 5, 8, 10)
                .filter(n -> n % 2 == 0)
                .findFirst();

        if (primerPar.isPresent()) {
            System.out.println("Primer numero par encontrado: " + primerPar.get());
        } else {
            System.out.println("No se encontro ningun numero par");
        }


        System.out.println("\nEJERCICIO 4.3");

        Optional<Integer> suma = Stream.of(4, 5, 6, 7)
                .reduce((a, b) -> a + b);

        System.out.println("Suma total: " + suma.get());


        System.out.println("\nEJERCICIO 4.4");

        List<Integer> numerosSinDuplicados = Stream.of(1, 2, 2, 3, 4, 4, 5)
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Lista sin duplicados: " + numerosSinDuplicados);

        List<Persona> personas = Arrays.asList(
                new Persona(111, "Ana"),
                new Persona(222, "Juan"),
                new Persona(333, "Maria")
        );

        Map<Integer, String> mapaPersonas = personas.stream()
                .collect(Collectors.toMap(
                        p -> p.getDni(),
                        p -> p.getNombre()
                ));

        System.out.println("Mapa de personas:");
        System.out.println(mapaPersonas);
    }
}
