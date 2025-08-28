package com.example.ces2.clase2.controllers;

import com.example.ces2.clase2.models.Empleado;
import com.example.ces2.clase2.models.Persona;
import com.example.ces2.clase2.repositories.Personas;
import com.example.ces2.clase2.repositories.Empleados;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;

@Controller
public class Controlador2 {

    @GetMapping("peticion14")
    public String peticion14(Model model){
        /*
       Double promedio = Empleados.lista.stream()
               .map(Empleado::getEmailAddresses)
               .mapToDouble(List::size)
               //.sum() / Empleados.lista.size();
               .average()
               .orElse(0);
       */

       // USANDO collect():

        Double promedio = Empleados.lista.stream()
                .collect(Collectors.averagingDouble(empleado->empleado.getEmailAddresses().size()));


       model.addAttribute("resultado",promedio);

        return "vista14";
    }

    @GetMapping("peticion15")
    public String peticion15(Model model){

        DoubleSummaryStatistics estadisticas = Empleados.lista.stream()
                .collect(Collectors.summarizingDouble(empleado->empleado.getEmailAddresses().size()));

        model.addAttribute("conteo",estadisticas.getCount());
        model.addAttribute("sumatotal",estadisticas.getSum());
        model.addAttribute("promedio",estadisticas.getAverage());
        model.addAttribute("min",estadisticas.getMin());
        model.addAttribute("max",estadisticas.getMax());

        return "vista15";
    }

    @GetMapping("peticion16")
    public String peticion16(Model model){

        List<String> firstNames = Empleados.lista.stream()
                .map(Empleado::getFirstName)
                .toList();

        model.addAttribute("firstNames",firstNames);

        return "vista16";
    }

    @GetMapping("peticion17")
    public String peticion17(Model model){

        List<List<String>> listOfListOfEmailAdddresses = Empleados.lista.stream()
                .map(Empleado::getEmailAddresses)
                .toList();

        model.addAttribute("listOfListOfEmailAdddresses",listOfListOfEmailAdddresses);

        return "vista17";
    }

    @GetMapping("peticion18")
    public String peticion18(Model model){

        List<String> emailAddresses = Empleados.lista.stream()
                .flatMap(empleado->empleado.getEmailAddresses().stream())
                .toList();

        model.addAttribute("emailAddresses",emailAddresses);

        return "vista18";
    }

    @GetMapping("peticion19")
    public String peticion19(Model model){

        Boolean sincorreos = Empleados.lista.stream()
                .anyMatch(empleado -> empleado.getEmailAddresses().isEmpty());

        Boolean masdedos = Empleados.lista.stream()
                .anyMatch(empleado -> empleado.getEmailAddresses().size() > 2);

        model.addAttribute("sincorreos",sincorreos);
        model.addAttribute("masdedos",masdedos);

        return "vista19";
    }

    @GetMapping("peticion20")
    public String peticion20(Model model){

        Boolean cincoomas = Empleados.lista.stream()
                .noneMatch(empleado -> empleado.getEmailAddresses().size() >= 5);

        model.addAttribute("cincoomas",cincoomas);

        return "vista20";
    }

    @GetMapping("peticion21")
    public String peticion21(Model model){

        Map<Boolean, List<Empleado>> thoseWithAndWithoutMultipleEmails =
                Empleados.lista.stream()
                        .collect(Collectors.partitioningBy(empleado -> !empleado.getEmailAddresses().isEmpty()));



        model.addAttribute("sincorreos",thoseWithAndWithoutMultipleEmails.get(true));
        model.addAttribute("masdeuno",thoseWithAndWithoutMultipleEmails.get(false));

        return "vista21";
    }


}
