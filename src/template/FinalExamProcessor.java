package template;

public class FinalExamProcessor extends ExamProcessor {

    protected void verifySubmission() {
        System.out.println("Final exam submission verified");
    }

    protected void evaluateExam() {
        System.out.println("Final exam evaluated");
    }
}
