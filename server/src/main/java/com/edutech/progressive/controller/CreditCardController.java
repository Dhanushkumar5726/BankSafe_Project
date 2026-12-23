package com.edutech.progressive.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.edutech.progressive.entity.CreditCard;
import com.edutech.progressive.service.CreditCardService;

@RestController
@RequestMapping("/credit-cards")
public class CreditCardController {

    @Autowired
    private CreditCardService creditCardService;

    @GetMapping
    public List<CreditCard> getAllCreditCards() {
        return creditCardService.getAllCreditCards();
    }

    @GetMapping("/{id}")
    public CreditCard getCreditCardById(@PathVariable Long id) {

        CreditCard creditCard = creditCardService.getCreditCardById(id);

        if (creditCard == null) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Credit card not found");
        }

        return creditCard;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreditCard createCreditCard(@RequestBody CreditCard creditCard) {

        validateCreditCard(creditCard);

        creditCard.setId(null);

        return creditCardService.createCreditCard(creditCard);
    }

    @PutMapping("/{id}")
    public void updateCreditCard(
            @PathVariable Long id,
             @RequestBody CreditCard creditCard) {
        creditCard.setId(id);

        creditCardService.updateCreditCard(creditCard);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCreditCard(@PathVariable Long id) {

        creditCardService.deleteCreditCard(id);
    }

    private void validateCreditCard(CreditCard creditCard) {

        if (creditCard == null
                || creditCard.getCardNumber() == null
                || creditCard.getCardNumber().trim().isEmpty()
                || creditCard.getCardHolderName() == null
                || creditCard.getCardHolderName().trim().isEmpty()) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Invalid credit card details");
        }
    }
}