package RecruitmentATSProject;

import java.util.*;

public class ATSAppMain {
    public static void main(String[] args) {
        ATSService service = new ATSService();

        // Jobs
        Job j1 = new Job(1, "Software Engineer", "IT", "Bangalore", "Open");
        Job j2 = new Job(2, "HR Manager", "HR", "Chennai", "Open");
        service.addJob(j1);
        service.addJob(j2);

        // Applicants
        Applicant a1 = new TechApplicant(101, "Darshan", "darshan@mail.com", 3, "Java, SQL", "Java");
        Applicant a2 = new TechApplicant(102, "Shri", "shri@mail.com", 5, "Python, ML", "Python");
        Applicant a3 = new NonTechApplicant(103, "Avakthiya", "avakthiya@mail.com", 4, "Recruitment, Training", "HR");
        service.addApplicant(a1);
        service.addApplicant(a2);
        service.addApplicant(a3);

        // Applications
        service.apply(a1, j1);
        service.apply(a2, j1);
        service.apply(a3, j2);

        // Display
        System.out.println("\n--- Jobs ---");
        service.listJobs();
        System.out.println("\n--- Applicants ---");
        service.listApplicants();
        System.out.println("\n--- Applications ---");
        service.listApplications();

        // Advance & score
        System.out.println("\n--- Evaluation ---");
        a1.evaluate();
        a2.evaluate();
        a3.evaluate();

        System.out.println("\n--- Scoring ---");
        Random rand = new Random();
        for (Application app : service.applications) {
            app.updateScore(rand.nextInt(100), "Reviewed");
            app.advanceStage();
            app.display();
        }

        // Ranking
        System.out.println("\n--- Ranked Applicants ---");
        service.rankByScore();

        // Search
        System.out.println("\n--- Search by Skill (Java) ---");
        for (Applicant a : service.searchApplicants("Java")) System.out.println(a.getName());

        System.out.println("\n--- Search by Experience (>=4) ---");
        for (Applicant a : service.searchApplicants(4)) System.out.println(a.getName());
    }
}
