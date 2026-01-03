package decorator;

public class BaseEvaluation implements Evaluation {

    private int marks;

    public BaseEvaluation(int marks) {
        this.marks = marks;
    }

    public int getMarks() {
        return marks;
    }

    public String getRemarks() {
        return "Base Evaluation Completed";
    }
}
