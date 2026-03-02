package ATMMachine_StateDesignPattern.apis;

import ATMMachine_StateDesignPattern.DTO.CreateTransactionRequestDTO;
import ATMMachine_StateDesignPattern.DTO.GetATMAmountRequestDTO;
import ATMMachine_StateDesignPattern.DTO.UpdateATMStateRequestDTO;

public class NodeBackendAPI implements BackendAPI {
    // Should be only responsible for connecting to the backend & returning the response

    @Override
    public int createTransaction(CreateTransactionRequestDTO createTransactionDTO) {

        // 1. Validation
        if (createTransactionDTO.getAtmId() == null || createTransactionDTO.getAtmId().isEmpty()) {
            throw new IllegalArgumentException("ATM ID cannot be null or empty");
        }

        // 2. Connect to the backend
        // To mimic the backend call, let's return a new transaction ID
        int txnId =  (int) (Math.random() * 10000);

        // 3. Return response

        return txnId;
    }

    @Override
    public boolean updateState(UpdateATMStateRequestDTO updateATMStateDTO) {
        // Assume that there is an implementation that calls the backend to update the state of atm
        return true;
    }

    @Override
    public int getATMAmount(GetATMAmountRequestDTO getATMAmountRequestDTO) {
        return 10000;
    }
}
