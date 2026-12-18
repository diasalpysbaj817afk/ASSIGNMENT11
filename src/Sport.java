public class Sport {
    private String name;
    private int teamSize;

    public Sport(String name, int teamSize) {
        setName(name);
        setTeamSize(teamSize);
    }

    public Sport(String name) {
        this(name, 1);
    }

    public String getName() {
        return name;
    }

    public int getTeamSize() {
        return teamSize;
    }

    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Sport name cannot be empty");
        }
        this.name = name;
    }

    public void setTeamSize(int teamSize) {
        if (teamSize < 1) {
            throw new IllegalArgumentException("Team size must be at least 1");
        }
        this.teamSize = teamSize;
    }

    public boolean isTeamSport() {
        return teamSize > 1;
    }

    @Override
    public String toString() {
        return name + " (team size: " + teamSize + ")";
    }
}
