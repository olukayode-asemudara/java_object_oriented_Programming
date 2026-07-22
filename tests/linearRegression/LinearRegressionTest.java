package linearRegression;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LinearRegressionTest {

    private LinearRegression regression;
    private int[] years;
    private double[] salaries;

    @BeforeEach
    public void setUp() {
        regression = new LinearRegression();
        years = new int[]{0, 1, 2, 3};
        salaries = new double[]{30000, 80000, 130000, 180000};
    }

    @Test
    public void testToPredictSalaryForFiveYearsExperience() {
        double predictedSalary = regression.calculateSalary(years, salaries, 5);
        assertEquals(280000.0, predictedSalary);
    }

    @Test
    public void testToPredictSalaryForTenYearsExperience() {
        double predictedSalary = regression.calculateSalary(years, salaries, 10);
        assertEquals(530000.0, predictedSalary);
    }

    @Test
    public void testToPredictSalaryForNegativeYearsExperience() {
        try {
            regression.calculateSalary(years, salaries, -10);
        } catch (IllegalArgumentException e) {
            assertEquals("Years of experience cannot be negative",
                    e.getMessage());
            return;
        }

        throw new AssertionError("Expected IllegalArgumentException");
    }
}