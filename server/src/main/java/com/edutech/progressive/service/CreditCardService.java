package com.edutech.progressive.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.edutech.progressive.entity.CreditCard;
import com.edutech.progressive.repository.CreditCardRepository;

@Service
public class CreditCardService {

    @Autowired
    private CreditCardRepository creditCardRepository;

    public List<CreditCard> getAllCreditCards() {
        return creditCardRepository.findAll();
    }

    public CreditCard getCreditCardById(Long id) {
        return creditCardRepository.findById(id).orElse(null);
    }

    public CreditCard createCreditCard(CreditCard creditCard) {
        return creditCardRepository.save(creditCard);
    }
    public void updateCreditCard(CreditCard creditCard) {

    CreditCard existing = creditCardRepository
            .findById(creditCard.getId())
            .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Credit card not found"));

    if (creditCard.getCardNumber() != null) {
        existing.setCardNumber(creditCard.getCardNumber());
    }

    if (creditCard.getCardHolderName() != null) {
        existing.setCardHolderName(creditCard.getCardHolderName());
    }

    creditCardRepository.save(existing);
}
    public void deleteCreditCard(Long id) {

        if (!creditCardRepository.existsById(id)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Credit card not found");
        }

        creditCardRepository.deleteById(id);
    }
}