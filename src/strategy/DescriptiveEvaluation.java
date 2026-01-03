package strategy;

public class DescriptiveEvaluation implements EvaluationStrategy {
    public int evaluate() {
        System.out.println("Evaluating Descriptive answers");
        return 65;
    }
}
