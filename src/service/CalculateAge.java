package service;
import java.time.LocalDate;

public class CalculateAge {
        public int ageCalculate(int year) {
            int currentYear = LocalDate.now().getYear();
            return currentYear - year;
        }
}
