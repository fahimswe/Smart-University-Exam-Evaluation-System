package strategy;

public class MCQEvaluation implements EvaluationStrategy {
    public int evaluate() {
        System.out.println("Evaluating MCQ answers");
        return 70;
    }
}
