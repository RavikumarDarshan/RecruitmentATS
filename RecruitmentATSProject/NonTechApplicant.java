package RecruitmentATSProject;

public class NonTechApplicant extends Applicant {
    private String domain;

    public NonTechApplicant(int appId, String name, String email, int experience, String skills, String domain) {
        super(appId, name, email, experience, skills);
        this.domain = domain;
    }

    @Override
    public void evaluate() {
        System.out.println(name + " is a Non-Tech Applicant with expertise in " + domain);
    }
}
