package ATMMachine_StateDesignPattern.models;

import ATMMachine_StateDesignPattern.enums.CardType;

public class VisaDebitCard extends Card implements Visa, Debit {

    public VisaDebitCard(long cardNumber, int pin, String name, CardType cardType, String bankName) {
        super(cardNumber, pin, name, cardType, bankName);
    }

    @Override
    public void makePinPayment() {

    }

    @Override
    public void connectToVisa() {
        System.out.println("Connecting to Visa");
    }
}
