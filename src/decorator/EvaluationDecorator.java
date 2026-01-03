package decorator;

public abstract class EvaluationDecorator implements Evaluation {
    protected Evaluation evaluation;

    public EvaluationDecorator(Evaluation evaluation) {
        this.evaluation = evaluation;
    }
}
