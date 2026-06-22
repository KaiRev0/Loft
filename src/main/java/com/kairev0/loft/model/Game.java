package com.kairev0.loft.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "games")
public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String author;
    private String complexity;
    private Integer averagePlayTime;

    @OneToMany(mappedBy = "game", cascade = CascadeType.ALL)
    private List<GameBox> boxes;

    public Game() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getComplexity() { return complexity; }
    public void setComplexity(String complexity) { this.complexity = complexity; }
    public Integer getAveragePlayTime() { return averagePlayTime; }
    public void setAveragePlayTime(Integer averagePlayTime) { this.averagePlayTime = averagePlayTime; }
    public List<GameBox> getBoxes() { return boxes; }
    public void setBoxes(List<GameBox> boxes) { this.boxes = boxes; }
}