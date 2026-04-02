package model;

import service.CalculateAge;

public class Person {
    private String name;
    private int birthYear;
    private CalculateAge age;

    public Person(String name, int birthYear, CalculateAge age){
        this.name = name;
        this.birthYear = birthYear;
        this.age = age;
    }
    public void DisplayInfo(){
        System.out.println("Tên: " + name  + "- tuổi: " + age.ageCalculate(birthYear));
    }
}
