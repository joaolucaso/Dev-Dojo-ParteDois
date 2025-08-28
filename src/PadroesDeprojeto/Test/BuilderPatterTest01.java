package PadroesDeprojeto.Test;

import PadroesDeprojeto.Person;


public class BuilderPatterTest01 {
    public static void main(String[] args) {
Person build = new Person.PersonBuilder()
        .firstName("joao1")
        .lastName("lucas2")
        .userName("broto3")
        .email("peiwdipie@gmail.com4")
        .build();
        System.out.println(build);
    }

}
