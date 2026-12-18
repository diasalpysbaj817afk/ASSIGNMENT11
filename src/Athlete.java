public class Athlete {
    private static int count = 0;
    private final int id;
    private String name;
    private int age;
    private int rating;
    private Sport sport;

    public Athlete(String name, int age, int rating, Sport sport) {
        count++;
        this.id = count;
        setName(name);
        setAge(age);
        setRating(rating);
        setSport(sport);
    }

    public Athlete(String name, int age, Sport sport) {
        this(name, age, 50, sport);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getRating() {
        return rating;
    }

    public Sport getSport() {
        return sport;
    }

    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    public void setAge(int age) {
        if (age < 5 || age > 100) {
            throw new IllegalArgumentException("Age must be between 5 and 100");
        }
        this.age = age;
    }

    public void setRating(int rating) {
        if (rating < 0 || rating > 100) {
            throw new IllegalArgumentException("Rating must be between 0 and 100");
        }
        this.rating = rating;
    }

    public void setSport(Sport sport) {
        if (sport == null) {
            throw new IllegalArgumentException("Athlete must have a sport");
        }
        this.sport = sport;
    }

    public void train(int points) {
        rating = rating + points;
        if (rating > 100) {
            rating = 100;
        }
    }

    public boolean isBetterThan(Athlete other) {
        return this.rating > other.rating;
    }

    public boolean isOlderThan(Athlete other) {
        return this.age > other.age;
    }

    public boolean hasSameSport(Athlete other) {
        return this.sport.getName().equals(other.sport.getName());
    }

    public static int getTotalAthletes() {
        return count;
    }

    @Override
    public String toString() {
        return "Athlete{id=" + id + ", name=" + name + ", age=" + age
                + ", rating=" + rating + ", sport=" + sport.getName() + "}";
    }
}