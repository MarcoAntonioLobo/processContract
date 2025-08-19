package model.entities;

import java.time.LocalDate;

public class Installment {
    private LocalDate dueDate;
    private Double amount;

    public Installment(LocalDate dueDate, Double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("O valor da parcela não pode ser negativo");
        }
        this.dueDate = dueDate;
        this.amount = amount;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("O valor da parcela não pode ser negativo");
        }
        this.amount = amount;
    }

    @Override
    public String toString() {
        return dueDate + " - " + String.format("%.2f", amount);
    }
}
