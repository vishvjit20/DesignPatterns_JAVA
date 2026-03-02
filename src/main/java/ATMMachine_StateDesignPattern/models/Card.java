package ATMMachine_StateDesignPattern.models;

import ATMMachine_StateDesignPattern.enums.CardType;

public class Card {

    private final long cardNumber;

    private final int pin;

    private final String name;

    private final CardType cardType;

    private final String bankName;

    public Card(long cardNumber, int pin, String name, CardType cardType, String bankName) {
        this.cardNumber = cardNumber;
        this.pin = pin;
        this.name = name;
        this.cardType = cardType;
        this.bankName = bankName;
    }

    public int getPin() {
        return pin;
    }

    public long getCardNumber() {
        return cardNumber;
    }

    @Override
    public String toString() {
        return "Card{" +
                "cardNumber=" + cardNumber +
                ", pin=" + pin +
                ", name='" + name + '\'' +
                ", cardType='" + cardType + '\'' +
                ", bankName='" + bankName + '\'' +
                '}';
    }

    public String getName() {
        return name;
    }

    public CardType getCardType() {
        return cardType;
    }

    public String getBankName() {
        return bankName;
    }


}
