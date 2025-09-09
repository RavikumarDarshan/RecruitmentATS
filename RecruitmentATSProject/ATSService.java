package RecruitmentATSProject;

import java.util.*;

public class ATSService {
    public List<Job> jobs = new ArrayList<>();
    public List<Applicant> applicants = new ArrayList<>();
    public List<Application> applications = new ArrayList<>();

    public void addJob(Job job) { jobs.add(job); }
    public void listJobs() { jobs.forEach(Job::display); }

    public void addApplicant(Applicant app) { applicants.add(app); }
    public void listApplicants() { applicants.forEach(Applicant::display); }

    public void apply(Applicant app, Job job) { applications.add(new Application(app, job)); }
    public void listApplications() { applications.forEach(Application::display); }

    // Overloading
    public List<Applicant> searchApplicants(String skill) {
        List<Applicant> result = new ArrayList<>();
        for (Applicant a : applicants)
            if (a.getSkills().toLowerCase().contains(skill.toLowerCase())) result.add(a);
        return result;
    }

    public List<Applicant> searchApplicants(int minExp) {
        List<Applicant> result = new ArrayList<>();
        for (Applicant a : applicants)
            if (a.getExperience() >= minExp) result.add(a);
        return result;
    }

    public void rankByScore() {
        applications.sort((a, b) -> b.getScore() - a.getScore());
        applications.forEach(Application::display);
    }
}
