package joao.budgeting.infrastructure.http.request;

import joao.budgeting.application.input.PersistTransactionInput;
import joao.budgeting.domain.Category;

public record TransactionRequest(String description, Category category, long amount) {
    public PersistTransactionInput toInput(){
        return new PersistTransactionInput(description, amount, category);
    }
}
