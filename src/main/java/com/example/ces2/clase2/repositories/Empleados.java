package com.example.ces2.clase2.repositories;

import com.example.ces2.clase2.models.Empleado;
import com.example.ces2.clase2.models.Persona;

import java.util.Arrays;
import java.util.List;

public class Empleados {
    public final static List<Empleado> lista = Arrays.asList(
            new Empleado("Brayan","Uribe",List.of()),
            new Empleado("Natalia","Perez",List.of("natalia@example.gmail.co","perez@example.org")),
            new Empleado("Nestor","Tamayo",List.of("nestor@example.com","tamayo@example.com","nestorta@gmail.cl")),
            new Empleado("David","Lopera",List.of("david@example.com")),
            new Empleado("Raul","Castrillón",List.of("raul@example.org","castrillon@example.com")),
            new Empleado("Sara","Gallego",List.of("sara@example.org","gallego@example.com","saraga@example.com","galle@example.com")),
            new Empleado("Manuel","Ochoa",List.of("manuel@example.com")),
            new Empleado("Samuel","Duque",List.of()),
            new Empleado("Zoraida","Calderon",List.of("zoraida@example.edu.co","calderon@example.com")),
            new Empleado("Juan","Bedoya",List.of("juan@gmail.mx","bedoya@example.com","bedoya2@example.com")),
            new Empleado("Jane","Galeano",List.of("jane@example.org","@galeanoexample.com","jane5@example.org")),
            new Empleado("Greg","Garcia",List.of("greg@example.com","garcia@example.edu.mx")),
            new Empleado("Tomas","Medina",List.of("tomas@example.com","medina@example.org"))
    );
}
