package model;

import service.CalculateAge;

public class Car {
    private String typeCar;
    private int rollingYear;
    private CalculateAge age;

    public Car(String typeCar, int rollingYear, CalculateAge age){
        this.typeCar = typeCar;
        this.rollingYear = rollingYear;
        this.age = age;
    }
    public void printAgeCar(){
        System.out.println("Tên xe: " + typeCar + "- tuổi đời xe: " + age.ageCalculate(rollingYear));
    }

}
