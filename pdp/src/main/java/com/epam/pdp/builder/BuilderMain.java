package com.epam.pdp.builder;

public class BuilderMain {
    public static void main(String[] args) {
        Employee.Builder e1 = Employee.builder(101,"mahammad")
                .department("java")
                .email("mahammad098@gmail.com")
                .salary(25000);
        System.out.println(e1.build());

        Employee first = e1.department("python").build();
        System.out.println(first);



    }
}
