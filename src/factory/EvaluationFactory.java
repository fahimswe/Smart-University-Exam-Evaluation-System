package factory;

import strategy.*;

public class EvaluationFactory {

    public static EvaluationStrategy getEvaluationStrategy(String type) {
        if (type.equalsIgnoreCase("mcq"))
            return new MCQEvaluation();
        else
            return new DescriptiveEvaluation();
    }
}
