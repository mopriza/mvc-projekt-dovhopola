package pl.merito.gry.model;

public class Studio {
    private Long id;
    private String name;

    public Studio() { }

    public Studio(String name) {
        this.name = name;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}