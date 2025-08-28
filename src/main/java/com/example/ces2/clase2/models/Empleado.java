package com.example.ces2.clase2.models;

import java.util.List;

public class Empleado {
    private final String firstName;
    private final String lastName;
    private final List<String> emailAddresses;

    public Empleado(final String name,final String last,final List<String> emails){
        this.firstName = name;
        this.lastName = last;
        this.emailAddresses = emails;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public List<String> getEmailAddresses() {
        return emailAddresses;
    }

    @Override
    public String toString() {
        return firstName + ", " + lastName + ", emailAddresses=" + emailAddresses;
    }
}
