package ATMMachine_StateDesignPattern;

import ATMMachine_StateDesignPattern.enums.CardType;
import ATMMachine_StateDesignPattern.models.ATM;
import ATMMachine_StateDesignPattern.models.Card;
import ATMMachine_StateDesignPattern.models.VisaDebitCard;
import ATMMachine_StateDesignPattern.state.State;

/**
 * Driver class for the ATM Machine State Design Pattern implementation.
 * This class demonstrates how to use the ATM system with different card types
 * and various transaction scenarios.
 */
public class ATMDriver {

    public static void main(String[] args) {
        System.out.println("=== ATM Machine State Design Pattern Demo ===\n");

        // Create an ATM instance
        ATM atm = new ATM("ATM-001");
        
        // Test with different card types and scenarios
        testSuccessfulTransaction(atm);
        System.out.println("\n" + "=".repeat(60) + "\n");
        
        testInvalidPin(atm);
        System.out.println("\n" + "=".repeat(60) + "\n");
        
        testTransactionCancellation(atm);
        System.out.println("\n" + "=".repeat(60) + "\n");
        
        testMultipleTransactions(atm);
    }

    /**
     * Test a successful withdrawal transaction
     */
    private static void testSuccessfulTransaction(ATM atm) {
        System.out.println("Test 1: Successful Transaction");
        System.out.println("-".repeat(30));

        // Create a Visa Debit Card
        Card visaDebitCard = new VisaDebitCard(
            1234567890123456L,  // card number
            1234,               // PIN
            "John Doe",         // cardholder name
            CardType.DEBIT,     // card type
            "State Bank"        // bank name
        );

        System.out.println("Card Details: " + visaDebitCard);
        
        try {
            // Step 1: Initialize transaction
            System.out.println("\n1. Initializing transaction...");
            int transactionId = atm.getState().initTransaction();
            System.out.println("   Transaction ID: " + transactionId);
            
            // Step 2: Read card details and PIN
            System.out.println("\n2. Reading card details and PIN...");
            boolean cardValid = atm.getState().readCardDetailsAndPin(visaDebitCard, "1234");
            System.out.println("   Card validation: " + (cardValid ? "SUCCESS" : "FAILED"));
            
            if (cardValid) {
                // Step 3: Read cash withdrawal details
                System.out.println("\n3. Reading cash withdrawal details...");
                int withdrawalAmount = 500;
                boolean withdrawValid = atm.getState().readCashWithdrawDetails(
                    visaDebitCard, transactionId, withdrawalAmount);
                System.out.println("   Withdrawal validation: " + (withdrawValid ? "SUCCESS" : "FAILED"));
                
                if (withdrawValid) {
                    // Step 4: Dispense cash
                    System.out.println("\n4. Dispensing cash...");
                    int dispensedAmount = atm.getState().dispenseCash(
                        visaDebitCard, withdrawalAmount, transactionId);
                    System.out.println("   Dispensed amount: $" + dispensedAmount);
                    
                    // Step 5: Eject card
                    System.out.println("\n5. Ejecting card...");
                    atm.getState().ejectCard();
                    // Wait a moment for state transition
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    // Check if state has been reset
                    System.out.println("   ATM state after ejection: " + atm.getState().getState());
                    
                    // Manually reset ATM to ready state for next transaction
                    System.out.println("   Manually resetting ATM to ready state...");
                    atm.resetToReadyState();
                    System.out.println("   ATM state after manual reset: " + atm.getState().getState());
                }
            }
            
        } catch (Exception e) {
            System.out.println("   Error: " + e.getMessage());
        }
    }

    /**
     * Test transaction with invalid PIN
     */
    private static void testInvalidPin(ATM atm) {
        System.out.println("Test 2: Invalid PIN");
        System.out.println("-".repeat(20));

        // Create a Visa Debit Card
        Card visaDebitCard = new VisaDebitCard(
            9876543210987654L,  // different card number
            5678,               // different PIN
            "Jane Smith",       // different name
            CardType.DEBIT,     // card type
            "HDFC Bank"         // different bank
        );

        System.out.println("Card Details: " + visaDebitCard);
        
        try {
            // Step 1: Initialize transaction
            System.out.println("\n1. Initializing transaction...");
            int transactionId = atm.getState().initTransaction();
            System.out.println("   Transaction ID: " + transactionId);
            
            // Step 2: Read card details and PIN (with wrong PIN)
            System.out.println("\n2. Reading card details and PIN (wrong PIN)...");
            boolean cardValid = atm.getState().readCardDetailsAndPin(visaDebitCard, "9999"); // Wrong PIN
            System.out.println("   Card validation: " + (cardValid ? "SUCCESS" : "FAILED"));
            
            if (!cardValid) {
                System.out.println("   Card ejected due to invalid PIN");
            } else {
                System.out.println("   Note: In this implementation, card validation always returns SUCCESS");
                // Eject card manually since validation passed
                atm.getState().ejectCard();
                // Reset ATM state for next test
                atm.resetToReadyState();
            }
            
        } catch (Exception e) {
            System.out.println("   Error: " + e.getMessage());
        }
    }

    /**
     * Test transaction cancellation
     */
    private static void testTransactionCancellation(ATM atm) {
        System.out.println("Test 3: Transaction Cancellation");
        System.out.println("-".repeat(35));

        // Create a Visa Debit Card
        Card visaDebitCard = new VisaDebitCard(
            5556667778889990L,
            4321,
            "Bob Wilson",
            CardType.DEBIT,
            "ICICI Bank"
        );

        System.out.println("Card Details: " + visaDebitCard);
        
        try {
            // Step 1: Initialize transaction
            System.out.println("\n1. Initializing transaction...");
            int transactionId = atm.getState().initTransaction();
            System.out.println("   Transaction ID: " + transactionId);
            
            // Step 2: Read card details and PIN
            System.out.println("\n2. Reading card details and PIN...");
            boolean cardValid = atm.getState().readCardDetailsAndPin(visaDebitCard, "4321");
            System.out.println("   Card validation: " + (cardValid ? "SUCCESS" : "FAILED"));
            
            if (cardValid) {
                // Step 3: Cancel transaction before proceeding
                System.out.println("\n3. Cancelling transaction...");
                boolean cancelled = atm.getState().cancelTransaction(transactionId);
                System.out.println("   Transaction cancelled: " + (cancelled ? "SUCCESS" : "FAILED"));
            }
            
        } catch (Exception e) {
            System.out.println("   Error: " + e.getMessage());
        }
    }

    /**
     * Test multiple transactions in sequence
     */
    private static void testMultipleTransactions(ATM atm) {
        System.out.println("Test 4: Multiple Transactions");
        System.out.println("-".repeat(30));

        // Create multiple cards for testing
        Card[] cards = {
            new VisaDebitCard(1112223334445556L, 1111, "Alice Johnson", CardType.DEBIT, "Axis Bank"),
            new VisaDebitCard(6667778889990001L, 2222, "Charlie Brown", CardType.DEBIT, "Kotak Bank"),
            new VisaDebitCard(3334445556667778L, 3333, "Diana Prince", CardType.DEBIT, "Yes Bank")
        };

        int[] amounts = {200, 1000, 750};

        for (int i = 0; i < cards.length; i++) {
            System.out.println("\nTransaction " + (i + 1) + " with " + cards[i].getName());
            System.out.println("Amount: $" + amounts[i]);
            
            try {
                // Initialize transaction
                int transactionId = atm.getState().initTransaction();
                
                // Validate card
                boolean cardValid = atm.getState().readCardDetailsAndPin(cards[i], 
                    String.valueOf(((VisaDebitCard) cards[i]).getPin()));
                
                if (cardValid) {
                    // Validate withdrawal
                    boolean withdrawValid = atm.getState().readCashWithdrawDetails(
                        cards[i], transactionId, amounts[i]);
                    
                    if (withdrawValid) {
                        // Dispense cash
                        atm.getState().dispenseCash(cards[i], amounts[i], transactionId);
                        
                        // Eject card
                        atm.getState().ejectCard();
                    }
                }
                
            } catch (Exception e) {
                System.out.println("   Error in transaction: " + e.getMessage());
            }
            
            System.out.println("Transaction " + (i + 1) + " completed.\n");
        }
    }
}