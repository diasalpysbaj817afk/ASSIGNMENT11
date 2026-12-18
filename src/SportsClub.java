public class SportsClub {
    private String name;
    private String city;
    private Athlete[] athletes;
    private int athleteCount;

    public SportsClub(String name, String city, int capacity) {
        setName(name);
        setCity(city);
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be at least 1");
        }
        this.athletes = new Athlete[capacity];
        this.athleteCount = 0;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public int getAthleteCount() {
        return athleteCount;
    }

    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Club name cannot be empty");
        }
        this.name = name;
    }

    public void setCity(String city) {
        if (city == null || city.isEmpty()) {
            throw new IllegalArgumentException("City cannot be empty");
        }
        this.city = city;
    }

    public boolean addAthlete(Athlete athlete) {
        if (athleteCount >= athletes.length) {
            return false;
        }
        athletes[athleteCount] = athlete;
        athleteCount++;
        return true;
    }

    public void printAthletes() {
        System.out.println("Club \"" + name + "\" (" + city + "), athletes: " + athleteCount);
        for (int i = 0; i < athleteCount; i++) {
            System.out.println("  " + athletes[i]);
        }
    }

    public double getAverageRating() {
        if (athleteCount == 0) {
            return 0;
        }
        int sum = 0;
        for (int i = 0; i < athleteCount; i++) {
            sum = sum + athletes[i].getRating();
        }
        return (double) sum / athleteCount;
    }

    public Athlete findBestAthlete() {
        if (athleteCount == 0) {
            return null;
        }
        Athlete best = athletes[0];
        for (int i = 1; i < athleteCount; i++) {
            if (athletes[i].isBetterThan(best)) {
                best = athletes[i];
            }
        }
        return best;
    }

    @Override
    public String toString() {
        return "SportsClub{name=" + name + ", city=" + city
                + ", athletes=" + athleteCount + "/" + athletes.length + "}";
    }
}