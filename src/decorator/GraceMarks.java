package decorator;

public class GraceMarks extends EvaluationDecorator {

    public GraceMarks(Evaluation evaluation) {
        super(evaluation);
    }

    public int getMarks() {
        return evaluation.getMarks() + 3;
    }

    public String getRemarks() {
        return evaluation.getRemarks() + " | Grace Marks Added";
    }
}
