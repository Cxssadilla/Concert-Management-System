public class Artist {
    private String name;
    private String genre;
    private String performanceTime;

    public Artist(String name, String genre, String performanceTime) {
        this.name = name;
        this.genre = genre;
        this.performanceTime = performanceTime;
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public String getPerformanceTime() {
        return performanceTime;
    }

    @Override
    public String toString() {
        return name + " (" + genre + ") - Performs at: " + performanceTime;
    }
}
