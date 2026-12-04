import java.util.ArrayList;
import java.util.List;

public class Institute {
    public String name;
    public String address;
    public List<ResearchAssociate> staff = new ArrayList<>();

    public Institute(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public void addResearcher(ResearchAssociate researcher) {
        if (!staff.contains(researcher)) staff.add(researcher);
    }
}
