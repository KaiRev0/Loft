package com.kairev0.loft.services;

import com.kairev0.loft.model.*;
import com.kairev0.loft.repository.*;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class RentalService {

    private final GameRepository gameRepository;
    private final GameBoxRepository gameBoxRepository;
    private final ClientRepository clientRepository;
    private final RentalRepository rentalRepository;

    public RentalService(GameRepository gameRepository, GameBoxRepository gameBoxRepository,
                         ClientRepository clientRepository, RentalRepository rentalRepository) {
        this.gameRepository = gameRepository;
        this.gameBoxRepository = gameBoxRepository;
        this.clientRepository = clientRepository;
        this.rentalRepository = rentalRepository;
    }

    public List<Game> getAllGames() { return gameRepository.findAll(); }
    public List<Client> getAllClients() { return clientRepository.findAll(); }

    public List<GameBox> getAllBoxes() { return gameBoxRepository.findAll(); }

    public List<GameBox> getAvailableBoxes() { return gameBoxRepository.findByIsRentedFalse(); }
    public List<Rental> getActiveRentals() { return rentalRepository.findByIsReturnedFalse(); }

    @Transactional
    public void saveClient(Client client) { clientRepository.save(client); }

    @Transactional
    public void updateClient(Long clientId, Client client) {
        Client updatedClient = clientRepository.findById(clientId).orElseThrow();
        updatedClient.setFullName(client.getFullName());
        updatedClient.setPassportNumber(client.getPassportNumber());
        updatedClient.setPhoneNumber(client.getPhoneNumber());
        clientRepository.save(updatedClient);
    }

    @Transactional
    public void deleteClient(Long clientId) {
        if (!clientRepository.existsById(clientId)) {
            throw new EntityNotFoundException("Client not found: " + clientId);
        }
        clientRepository.deleteById(clientId);
    }

    @Transactional
    public void saveGame(Game game) { gameRepository.save(game); }

    @Transactional
    public void updateGame(Long gameId, Game game) {
        Game updatedGame = gameRepository.findById(gameId).orElseThrow();
        updatedGame.setTitle(game.getTitle());
        updatedGame.setAuthor(game.getAuthor());
        updatedGame.setComplexity(game.getComplexity());
        updatedGame.setAveragePlayTime(game.getAveragePlayTime());
        gameRepository.save(updatedGame);
    }

    @Transactional
    public void deleteGame(Long gameId) {
        if (!gameRepository.existsById(gameId)) {
            throw new EntityNotFoundException("Game not found: " + gameId);
        }
        gameRepository.deleteById(gameId);
    }

    @Transactional
    public void saveBox(GameBox box, Long gameId) {
        Game game = gameRepository.findById(gameId).orElseThrow();
        box.setGame(game);
        box.setIsRented(false);
        gameBoxRepository.save(box);
    }

    @Transactional
    public void updateBox(Long boxId, GameBox box) {
        GameBox updatedBox = gameBoxRepository.findById(boxId).orElseThrow();
        updatedBox.setInventoryNumber(box.getInventoryNumber());
        updatedBox.setConditionStatus(box.getConditionStatus());
        updatedBox.setPledgeValue(box.getPledgeValue());
        gameBoxRepository.save(updatedBox);
    }

    @Transactional
    public void deleteBox(Long boxId) {
        if (!gameBoxRepository.existsById(boxId)) {
            throw new EntityNotFoundException("Box not found: " + boxId);
        }
        gameBoxRepository.deleteById(boxId);
    }

    @Transactional
    public void startRental(Long boxId, Long clientId, int days) {
        GameBox box = gameBoxRepository.findById(boxId).orElseThrow();

        if (Boolean.TRUE.equals(box.getIsRented())) {
            throw new IllegalStateException("Эта коробка уже находится в аренде!");
        }

        Client client = clientRepository.findById(clientId).orElseThrow();

        box.setIsRented(true);
        gameBoxRepository.save(box);

        Rental rental = new Rental();
        rental.setGameBox(box);
        rental.setClient(client);
        rental.setRentDate(LocalDate.now());
        rental.setExpectedReturnDate(LocalDate.now().plusDays(days));
        rental.setIsReturned(false);

        rentalRepository.save(rental);
    }

    @Transactional
    public void processReturn(Long rentalId, String endCondition) {
        Rental rental = rentalRepository.findById(rentalId).orElseThrow();
        GameBox box = rental.getGameBox();

        double fine = 0.0;
        if (box.getConditionStatus().equals("Новая") && endCondition.equals("Потертая")) {
            fine = box.getPledgeValue() * 0.2;
        } else if (!box.getConditionStatus().equals("Не хватает компонентов") && endCondition.equals("Не хватает компонентов")) {
            fine = box.getPledgeValue() * 0.5;
        } else if (endCondition.equals("Уничтожена/Утеряна")) {
            fine = box.getPledgeValue();
        }

        box.setConditionStatus(endCondition);
        box.setIsRented(false);
        gameBoxRepository.save(box);

        rental.setActualReturnDate(LocalDate.now());
        rental.setFineAmount(fine);
        rental.setIsReturned(true);
        rentalRepository.save(rental);
    }
}