package RecruitmentATSProject;

public class Application {
    private Applicant applicant;
    private Job job;
    private String stage;
    private int score;
    private String remarks;

    public Application(Applicant applicant, Job job) {
        this.applicant = applicant;
        this.job = job;
        this.stage = "Applied";
        this.score = 0;
        this.remarks = "Pending";
    }

    public void advanceStage() {
        switch (stage) {
            case "Applied": stage = "Screening"; break;
            case "Screening": stage = "Interview"; break;
            case "Interview": stage = "Offer"; break;
            case "Offer": stage = "Hired"; break;
        }
    }

    public void updateScore(int score, String remarks) {
        this.score = score;
        this.remarks = remarks;
    }

    public int getScore() { return score; }
    public Applicant getApplicant() { return applicant; }

    public void display() {
        System.out.println("Applicant: " + applicant.getName() + " | Job: " + job.getTitle() +
                " | Stage: " + stage + " | Score: " + score + " | Remarks: " + remarks);
    }
}
