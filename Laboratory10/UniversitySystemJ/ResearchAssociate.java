public class ResearchAssociate extends Employee {
    public String fieldOfStudy;

    public ResearchAssociate(int id, String name, String email, String fieldOfStudy) {
        super(id, name, email);
        this.fieldOfStudy = fieldOfStudy;
    }

    public Participation joinProject(Project project, int hours) {
        return project.addParticipant(this, hours);
    }
}
