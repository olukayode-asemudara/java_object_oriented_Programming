package problems;

import java.util.ArrayList;
import java.util.List;

public abstract class Person {
    private List<Problem> problems;

    public Person() {
        this.problems = new ArrayList<>();
    }

    public void addProblem(Problem problem) {
        problems.add(problem);
    }

    public void solveProblem(Problem problem) {
        problem.setSolved(true);
    }

    public void tellUnsolvedProblems() {
        System.out.println("my unsolved problems:");
        for (Problem p : problems) {
            if (!p.isSolved()) {
                System.out.println("- " + p.getDetails());
            }
        }
    }
}
