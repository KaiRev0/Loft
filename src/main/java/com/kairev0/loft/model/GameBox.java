package com.kairev0.loft.model;

import jakarta.persistence.*;

@Entity
@Table(name = "game_boxes")
public class GameBox {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String inventoryNumber;

    private String conditionStatus;
    private Double pledgeValue;
    private Boolean isRented = false;

    @ManyToOne
    @JoinColumn(name = "game_id")
    private Game game;

    public GameBox() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getInventoryNumber() { return inventoryNumber; }
    public void setInventoryNumber(String inventoryNumber) { this.inventoryNumber = inventoryNumber; }
    public String getConditionStatus() { return conditionStatus; }
    public void setConditionStatus(String conditionStatus) { this.conditionStatus = conditionStatus; }
    public Double getPledgeValue() { return pledgeValue; }
    public void setPledgeValue(Double pledgeValue) { this.pledgeValue = pledgeValue; }
    public Boolean getIsRented() { return isRented; }
    public void setIsRented(Boolean rented) { isRented = rented; }
    public Game getGame() { return game; }
    public void setGame(Game game) { this.game = game; }
}