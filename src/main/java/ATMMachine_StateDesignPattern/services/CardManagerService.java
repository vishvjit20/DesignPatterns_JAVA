package ATMMachine_StateDesignPattern.services;

import ATMMachine_StateDesignPattern.models.Card;

public interface CardManagerService {

    boolean validateCard(Card card, String pin);

    boolean validateWithdrawl(int transactionId, double amount);

    boolean doTransaction(Card card, int amount, int transactionId);
}
