package com.example.ces2.clase2.controllers;

import com.example.ces2.clase2.models.Persona;
import com.example.ces2.clase2.repositories.Personas;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

@Controller
public class Controlador1 {

    @GetMapping("peticion1")
    public String peticion1(Model model){

        final String str = "They have to do it 100 times";
/*
        List<Character> characters = str.chars()
                .mapToObj(c -> (char) c)
                .toList();
        model.addAttribute("output",characters);
*/

        List<String> characters2 = str.chars()
                .mapToObj(c -> String.valueOf((char) c))
                .toList();
        model.addAttribute("output",characters2);


        return "vista1";
    }

    @GetMapping("peticion2")
    public String peticion2(Model model){

        final String str = "They have to do it 100 times";

        List<String> characters = str.chars()
                .filter(ch -> Character.isDigit(ch)) // Character::isDigit
                .mapToObj(c -> String.valueOf((char) c))
                .toList();

        model.addAttribute("output",characters);

        return "vista1";
    }

    @GetMapping("peticion3")
    public String peticion3(Model model){

        List<Persona> ascendenteEdad = Personas.lista.stream()
                        .sorted((person1, person2) -> person1.diferenciaEdad(person2))
                        .collect(toList());

        model.addAttribute("ascendenteEdad",ascendenteEdad);

        return "vista2";
    }

    @GetMapping("peticion4")
    public String peticion4(Model model){

        List<Persona> descendenteEdad = Personas.lista.stream()
                .sorted((person1, person2) -> person2.diferenciaEdad(person1))
                .collect(toList());

        model.addAttribute("descendenteEdad",descendenteEdad);

        return "vista3";
    }

    @GetMapping("peticion5")
    public String peticion5(Model model){

        List<Persona> ascendenteNombre = Personas.lista.stream()
                .sorted((person1, person2) -> person1.getName().compareTo(person2.getName()))
                .toList();

        model.addAttribute("ascendenteNombre",ascendenteNombre);

        return "vista4";
    }

    @GetMapping("peticion6")
    public String peticion6(Model model){



        String resultado = Personas.lista.stream()
                .min(Persona::diferenciaEdad)
                .map(masJoven -> masJoven.toString())
                .orElse("No se encontró una persona");

        model.addAttribute("resultado",resultado);

        return "vista5";
    }

    @GetMapping("peticion7")
    public String peticion7(Model model){



        String resultado = Personas.lista.stream()
                .max(Persona::diferenciaEdad)
                .map(masJoven -> masJoven.toString())
                .orElse("No se encontró una persona");

        model.addAttribute("resultado",resultado);

        return "vista6";
    }

    @GetMapping("peticion8")
    public String peticion8(Model model){

        final Function<Persona, String> byName = person -> person.getName();

        List<Persona> ordenadasPorNombre = Personas.lista.stream()
                        .sorted(Comparator.comparing(byName))
                        .toList();

        model.addAttribute("resultado",ordenadasPorNombre);

        return "vista7";
    }

    @GetMapping("peticion9")
    public String peticion9(Model model){

        final Function<Persona, Integer> byAge = person -> person.getAge();

        final Function<Persona, String> byTheirName = person -> person.getName();

        List<Persona> ordenadasPorNombreYEdad = Personas.lista.stream()
                        .sorted(Comparator.comparing(byAge).thenComparing(byTheirName))
                        .toList();

        model.addAttribute("resultado",ordenadasPorNombreYEdad);

        return "vista8";
    }

    @GetMapping("peticion10")
    public String peticion10(Model model){

        List<Persona> olderThan20 = new ArrayList<>();
        /*

        Personas.lista.stream()
                .filter(person -> person.getAge() > 20)
                .forEach(person -> olderThan20.add(person)); //BAD IDEA

         */

        /*

        olderThan20 = Personas.lista.stream()
                .filter(person -> person.getAge() > 20)
                .collect(ArrayList:: new , ArrayList::add, ArrayList::addAll); //VERBOSE
        */


        olderThan20 = Personas.lista.stream()
                        .filter(person -> person.getAge() > 20)
                        .collect(Collectors.toList());

        model.addAttribute("resultado",olderThan20);
        return "vista9";
    }

    @GetMapping("peticion11")
    public String peticion11(Model model){

        Map<Integer, List<Persona>> peopleByAge =
                Personas.lista.stream()
                        .collect(Collectors.groupingBy(Persona::getAge));

        model.addAttribute("resultado",peopleByAge);
        return "vista10";
    }

    @GetMapping("peticion12")
    public String peticion12(Model model){

        Map<Integer, List<String>> nameOfPeopleByAge =
                Personas.lista.stream()
                        .collect(
                                Collectors.groupingBy(Persona::getAge, Collectors.mapping(Persona::getName, toList())));

        model.addAttribute("resultado",nameOfPeopleByAge);
        return "vista11";
    }

    @GetMapping("peticion13")
    public String peticion13(Model model){

        Comparator<Persona> byAge = Comparator.comparing(Persona::getAge);
        /*
        Map<Character, List<String>> oldestPersonOfEachLetter =
                Personas.lista.stream()
                        .collect(Collectors.groupingBy(person -> person.getName().charAt(0)
                                , Collectors.mapping(Persona::getName, toList())));
        */


        Map<Character, Optional<Persona>> oldestPersonOfEachLetter =
                Personas.lista.stream()
                        .collect(Collectors.groupingBy(person -> person.getName().charAt(0),
                                Collectors.reducing(BinaryOperator.maxBy(byAge))));


        Map<Character, List<Persona>> oldestPersonOfEachLetter2 = oldestPersonOfEachLetter.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e -> e.getValue().map(Collections::singletonList).orElse(Collections.emptyList())
                ));

        model.addAttribute("resultado",oldestPersonOfEachLetter2);

        //model.addAttribute("resultado",oldestPersonOfEachLetter);

        return "vista12";
    }

}
