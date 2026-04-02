import model.Animal;
import model.Car;
import model.Person;
import service.CalculateAge;

public class Main {
    public static void main(String[] args) {
        CalculateAge calAge = new CalculateAge();
        Person person = new Person("Cuong", 2004, calAge);
        Animal animal = new Animal("Husky", 2020, calAge);
        Car car = new Car("Toyota Camry", 2015, calAge);
        person.DisplayInfo();
        animal.DisplayInfo();
        car.printAgeCar();
    }
}