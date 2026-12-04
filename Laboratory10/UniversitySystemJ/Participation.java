public class Participation {
    public ResearchAssociate researcher;
    public Project project;
    public int hours;

    public Participation(ResearchAssociate researcher, Project project, int hours) {
        this.researcher = researcher;
        this.project = project;
        changeHours(hours);
    }

    public void changeHours(int hours) {
        if (hours <= 0) throw new IllegalArgumentException("Часы должны быть положительными");
        this.hours = hours;
    }
}
