package RecruitmentATSProject;

public class Job {
    private int jobId;
    private String title, dept, location, status;

    public Job(int jobId, String title, String dept, String location, String status) {
        this.jobId = jobId;
        this.title = title;
        this.dept = dept;
        this.location = location;
        this.status = status;
    }

    public int getJobId() { return jobId; }
    public String getTitle() { return title; }
    public void setStatus(String status) { this.status = status; }

    public void display() {
        System.out.println("JobID: " + jobId + " | " + title + " | " + dept + " | " + location + " | " + status);
    }
}
