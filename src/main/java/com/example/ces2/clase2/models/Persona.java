package com.example.ces2.clase2.models;

public class Persona {

    private final String name;
    private final int age;

    public Persona(final String name, final int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int diferenciaEdad(final Persona otra){
        return this.getAge() - otra.getAge();
    }

    public String toString(){
        return String.format("Nombre: %s, Edad: %s",this.getName(),this.getAge());
    }
}
