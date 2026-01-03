package template;

public abstract class ExamProcessor {

    public final void processExam() {
        verifySubmission();
        evaluateExam();
        publishResult();
    }
    protected abstract void verifySubmission();
    protected abstract void evaluateExam();

    protected void publishResult() {
        System.out.println("Result Published");
    }
}
