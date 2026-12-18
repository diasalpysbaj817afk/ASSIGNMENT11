public class Main {
    public static void main(String[] args) {
        Sport football = new Sport("Football", 11);
        Sport tennis = new Sport("Tennis");

        Athlete a1 = new Athlete("Aigerim", 20, 78, tennis);
        Athlete a2 = new Athlete("Timur", 22, 85, football);
        Athlete a3 = new Athlete("Dana", 19, tennis);

        SportsClub club = new SportsClub("Astana Sports Club", "Astana", 5);
        club.addAthlete(a1);
        club.addAthlete(a2);
        club.addAthlete(a3);

        System.out.println("=== Sports ===");
        System.out.println(football);
        System.out.println(tennis);
        System.out.println("Is football a team sport? " + football.isTeamSport());
        System.out.println("Is tennis a team sport? " + tennis.isTeamSport());

        System.out.println();
        System.out.println("=== Club ===");
        System.out.println(club);
        club.printAthletes();

        System.out.println();
        System.out.println("=== Training and setters ===");
        a3.train(30);
        System.out.println(a3.getName() + " trained, rating is now " + a3.getRating());
        a3.setAge(18);
        System.out.println("Age changed with setter: " + a3.getAge());

        System.out.println();
        System.out.println("=== Comparison ===");
        System.out.println("Is Timur better than Aigerim? " + a2.isBetterThan(a1));
        System.out.println("Is Aigerim older than Dana? " + a1.isOlderThan(a3));
        System.out.println("Do Aigerim and Dana play the same sport? " + a1.hasSameSport(a3));
        System.out.println("Do Aigerim and Timur play the same sport? " + a1.hasSameSport(a2));

        Athlete same = a1;
        Athlete copy = new Athlete("Aigerim", 20, 78, tennis);
        System.out.println("a1 == same (one object)? " + (a1 == same));
        System.out.println("a1 == copy (two objects)? " + (a1 == copy));

        System.out.println();
        System.out.println("=== Summary ===");
        System.out.println("Average club rating: " + club.getAverageRating());
        System.out.println("Best athlete: " + club.findBestAthlete());
        System.out.println("Total athletes created: " + Athlete.getTotalAthletes());

        System.out.println();
        System.out.println("=== Protection from bad data ===");
        try {
            a1.setRating(150);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
