package linearRegression;

public class LinearRegression {

    public double calculateSalary(int[] years, double[] salaries, int numberOfYears) {
        if (years.length < 2) {
            throw new IllegalArgumentException(
                    "At least two data points are required");
        }

        if (numberOfYears < 0) {
            throw new IllegalArgumentException(
                    "Years of experience cannot be negative");
        }
        double increment = (salaries[salaries.length - 1] - salaries[0]) / (years[years.length - 1] - years[0]);
        double startingSalary = salaries[0];
        return (increment * numberOfYears) + startingSalary;
    }
}

/*
y = mx + b

where:

y = predicted outcome
x = input variable
m = slope (how much y changes when x increases by 1)
b = intercept (value of y when x=0)

 */