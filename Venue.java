public class Venue {
    private String name;
    private int size;
    private String location;

    public Venue(String name, int size, String location) {
        this.name = name;
        this.size = size;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public int getSize() {
        return size;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public String toString() {
        return name + " in " + location + " (Capacity: " + size + ")";
    }
}
