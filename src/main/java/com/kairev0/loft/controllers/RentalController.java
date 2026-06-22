package com.kairev0.loft.controllers;

import com.kairev0.loft.model.Client;
import com.kairev0.loft.model.Game;
import com.kairev0.loft.model.GameBox;
import com.kairev0.loft.services.RentalService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class RentalController {

    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("games", rentalService.getAllGames());
        model.addAttribute("clients", rentalService.getAllClients());
        model.addAttribute("boxes", rentalService.getAllBoxes());
        model.addAttribute("availableBoxes", rentalService.getAvailableBoxes());
        model.addAttribute("activeRentals", rentalService.getActiveRentals());

        model.addAttribute("Client", new Client());
        model.addAttribute("Game", new Game());
        model.addAttribute("GameBox", new GameBox());
        return "index";
    }

    @PostMapping("/clients/add")
    public String addClient(@ModelAttribute Client client) {
        rentalService.saveClient(client);
        return "redirect:/";
    }

    @PostMapping("/clients/update")
    public String updateClient(@RequestParam Long clientId, @ModelAttribute Client client) {
        rentalService.updateClient(clientId, client);
        return "redirect:/";
    }

    @PostMapping("/clients/delete")
    public String deleteClient(@RequestParam Long clientId) {
        rentalService.deleteClient(clientId);
        return "redirect:/";
    }

    @PostMapping("/games/add")
    public String addGame(@ModelAttribute Game game) {
        rentalService.saveGame(game);
        return "redirect:/";
    }

    @PostMapping("/games/update")
    public String updateGame(@RequestParam Long gameId, @ModelAttribute Game game) {
        rentalService.updateGame(gameId, game);
        return "redirect:/";
    }

    @PostMapping("/games/delete")
    public String deleteGame(@RequestParam Long gameId) {
        rentalService.deleteGame(gameId);
        return "redirect:/";
    }

    @PostMapping("/boxes/add")
    public String addBox(@ModelAttribute GameBox box, @RequestParam Long gameId) {
        rentalService.saveBox(box, gameId);
        return "redirect:/";
    }

    @PostMapping("/boxes/update")
    public String updateBox(@RequestParam Long boxId, @ModelAttribute GameBox box) {
        rentalService.updateBox(boxId, box);
        return "redirect:/";
    }

    @PostMapping("/boxes/delete")
    public String deleteBox(@RequestParam Long boxId) {
        rentalService.deleteBox(boxId);
        return "redirect:/";
    }

    @PostMapping("/rent")
    public String rentGame(@RequestParam Long boxId, @RequestParam Long clientId, @RequestParam int days) {
        rentalService.startRental(boxId, clientId, days);
        return "redirect:/";
    }

    @PostMapping("/return")
    public String returnGame(@RequestParam Long rentalId, @RequestParam String condition) {
        rentalService.processReturn(rentalId, condition);
        return "redirect:/";
    }
}