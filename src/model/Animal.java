package model;

import service.CalculateAge;

public class Animal {
    private String name;
    private int age;
    private CalculateAge ageAnimal;

    public Animal(String name, int age, CalculateAge ageAnimal){
        this.name = name;
        this.age = age;
        this.ageAnimal = ageAnimal;
    }
    public void DisplayInfo(){
        System.out.println("Tên động vật : " + name + "- tuổi: " + ageAnimal.ageCalculate(age));
    }
}
