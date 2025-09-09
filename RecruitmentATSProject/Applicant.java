package RecruitmentATSProject;

public class Applicant {
    protected int appId, experience;
    protected String name, email, skills;

    public Applicant(int appId, String name, String email, int experience, String skills) {
        this.appId = appId;
        this.name = name;
        this.email = email;
        this.experience = experience;
        this.skills = skills;
    }

    public int getExperience() { return experience; }
    public String getSkills() { return skills; }
    public String getName() { return name; }

    public void display() {
        System.out.println("AppID: " + appId + " | " + name + " | " + email + " | Exp: " + experience + " yrs | Skills: " + skills);
    }

    public void evaluate() {
        System.out.println(name + " evaluation: General Applicant.");
    }
}

