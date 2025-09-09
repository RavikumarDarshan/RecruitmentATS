package RecruitmentATSProject;

public class TechApplicant extends Applicant {
    private String language;

    public TechApplicant(int appId, String name, String email, int experience, String skills, String language) {
        super(appId, name, email, experience, skills);
        this.language = language;
    }

    @Override
    public void evaluate() {
        System.out.println(name + " is a Tech Applicant skilled in " + language);
    }
}
