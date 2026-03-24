public class Ship {
    private int length;
    private int hits;
    private String name;

    public Ship(int length, String name) {
        this.length = length;
        this.name = name;
        this.hits = 0;
    }

    public int getLength() {
        return length;
    }

    public void recordHit() { hits++; }
    public boolean isSunk() { return hits >= length; }
    public String getName() { return name; }
}