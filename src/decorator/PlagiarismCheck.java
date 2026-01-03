package decorator;

public class PlagiarismCheck extends EvaluationDecorator {

    public PlagiarismCheck(Evaluation evaluation) {
        super(evaluation);
    }

    public int getMarks() {
        return evaluation.getMarks() - 5;
    }

    public String getRemarks() {
        return evaluation.getRemarks() + " | Plagiarism Checked";
    }
}
