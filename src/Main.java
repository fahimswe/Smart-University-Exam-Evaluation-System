import decorator.*;
import factory.EvaluationFactory;
import strategy.EvaluationStrategy;
import template.*;

public class Main {

    public static void main(String[] args) {

        // Strategy + Factory
        EvaluationStrategy strategy =
                EvaluationFactory.getEvaluationStrategy("mcq");

        int baseMarks = strategy.evaluate();

        // Decorator
        Evaluation evaluation = new BaseEvaluation(baseMarks);
        evaluation = new PlagiarismCheck(evaluation);
        evaluation = new GraceMarks(evaluation);

        System.out.println("Final Marks: " + evaluation.getMarks());
        System.out.println("Remarks: " + evaluation.getRemarks());

        // Template
        ExamProcessor processor = new FinalExamProcessor();
        processor.processExam();
    }
}
