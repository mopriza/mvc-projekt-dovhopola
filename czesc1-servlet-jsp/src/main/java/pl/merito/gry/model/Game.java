package pl.merito.gry.model;

public class Game {
    private Long id;
    private String title;
    private Studio studio;
    private int year;
    private boolean available = true;

    public Game() { }

    public Game(String title, Studio studio, int year) {
        this.title = title;
        this.studio = studio;
        this.year = year;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Studio getStudio() { return studio; }
    public void setStudio(Studio studio) { this.studio = studio; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}