package ATMMachine_StateDesignPattern.state;

import ATMMachine_StateDesignPattern.enums.ATMState;
import ATMMachine_StateDesignPattern.factories.CardManagerFactory;
import ATMMachine_StateDesignPattern.models.ATM;
import ATMMachine_StateDesignPattern.models.Card;
import ATMMachine_StateDesignPattern.services.CardManagerService;

public class ReadingCashWithdrawlDetailsState implements State {

    private final ATM atm;

    public ReadingCashWithdrawlDetailsState(ATM atm) {
        this.atm = atm;
    }

    @Override
    public int initTransaction() {
        throw new IllegalStateException("Cannot inititalize transaction without reading card details and pin");
    }

    @Override
    public boolean readCardDetailsAndPin(Card card, String pin) {
        throw new IllegalStateException("Cannot read card details and pin without inserting card");
    }

    @Override
    public int dispenseCash(Card card, int amount, int transactionId) {
        throw new IllegalStateException("Cannot dispense cash without reading card details and pin");
    }

    @Override
    public void ejectCard() {
        throw new IllegalStateException("Cannot eject card without reading card details and pin");
    }

    @Override
    public boolean readCashWithdrawDetails(Card card, int transactionId, int amount) {
        CardManagerService manager = CardManagerFactory.getCardManager(card.getCardType());
        boolean isWithdrawValid = manager.validateWithdrawl(transactionId, amount);
        if (isWithdrawValid) {
            this.atm.changeState(new DispensingCashState(this.atm));
        } else {
            this.atm.changeState(new EjectingCardState(this.atm));
        }
        return isWithdrawValid;
    }

    @Override
    public boolean cancelTransaction(int transactonId) {
        this.atm.changeState(new ReadyForTransactionState(this.atm));
        return true;
    }

    @Override
    public ATMState getState() {
        return ATMState.READING_CASH_WITHDRAW_DETAILS;
    }
}
