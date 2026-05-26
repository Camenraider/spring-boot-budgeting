package joao.budgeting.application.input;

import joao.budgeting.domain.Category;

public record PersistTransactionInput(String description, long amount, Category category) {
}
