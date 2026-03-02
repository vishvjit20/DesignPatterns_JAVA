package ATMMachine_StateDesignPattern.models;

import ATMMachine_StateDesignPattern.DTO.UpdateATMStateRequestDTO;
import ATMMachine_StateDesignPattern.apis.BackendAPI;
import ATMMachine_StateDesignPattern.apis.NodeBackendAPI;
import ATMMachine_StateDesignPattern.state.ReadyForTransactionState;
import ATMMachine_StateDesignPattern.state.State;

public class ATM {
    private final String atmId;
    private State state;
    private final BackendAPI backendAPI;

    public ATM(String atmId) {
        this.atmId = atmId;
        this.backendAPI = new NodeBackendAPI();
        this.state = new ReadyForTransactionState(this);
    }

    public String getAtmId() {
        return atmId;
    }

    public State getState() {
        return state;
    }

    public void changeState(State newState) {
        this.state = newState;
        // now call the server to persist state
        this.backendAPI.updateState(new UpdateATMStateRequestDTO(this.atmId, newState.getState()));
    }

    /**
     * Method to reset ATM to ready state after card ejection
     */
    public void resetToReadyState() {
        // Create new ready state and change to it
        ReadyForTransactionState readyState = new ReadyForTransactionState(this);
        this.changeState(readyState);
    }
}
