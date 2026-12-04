import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Project {
    public String name;
    public LocalDate start;
    public LocalDate end;
    public List<Participation> participants = new ArrayList<>();

    public Project(String name, LocalDate start, LocalDate end) {
        this.name = name;
        this.start = start;
        this.end = end;
    }

    public Participation addParticipant(ResearchAssociate researcher, int hours) {
        for (Participation participation : participants) {
            if (participation.researcher == researcher) return participation;
        }
        Participation participation = new Participation(researcher, this, hours);
        participants.add(participation);
        return participation;
    }
}
