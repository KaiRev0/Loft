package com.kairev0.loft.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "rentals")
public class Rental {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "box_id")
    private GameBox gameBox;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    private LocalDate rentDate;
    private LocalDate expectedReturnDate;
    private LocalDate actualReturnDate;

    private Double fineAmount = 0.0;
    private Boolean isReturned = false;

    public Rental() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public GameBox getGameBox() { return gameBox; }
    public void setGameBox(GameBox gameBox) { this.gameBox = gameBox; }
    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
    public LocalDate getRentDate() { return rentDate; }
    public void setRentDate(LocalDate rentDate) { this.rentDate = rentDate; }
    public LocalDate getExpectedReturnDate() { return expectedReturnDate; }
    public void setExpectedReturnDate(LocalDate expectedReturnDate) { this.expectedReturnDate = expectedReturnDate; }
    public LocalDate getActualReturnDate() { return actualReturnDate; }
    public void setActualReturnDate(LocalDate actualReturnDate) { this.actualReturnDate = actualReturnDate; }
    public Double getFineAmount() { return fineAmount; }
    public void setFineAmount(Double fineAmount) { this.fineAmount = fineAmount; }
    public Boolean getIsReturned() { return isReturned; }
    public void setIsReturned(Boolean returned) { isReturned = returned; }
}