package model.services;

import java.time.LocalDate;
import model.entities.Contract;
import model.entities.Installment;

public class ContractService {

    private final OnlinePaymentService paymentService;

    public ContractService(OnlinePaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void processContract(Contract contract, Integer months) {
        if (months <= 0) {
            throw new IllegalArgumentException("Número de parcelas deve ser maior que zero");
        }

        double totalValue = contract.getTotalValue();
        double baseAmount = totalValue / months;
        LocalDate dueDate = contract.getDate().plusMonths(1);

        for (int i = 0; i < months; i++) {
            double updatedAmount = baseAmount + paymentService.interest(baseAmount, i + 1);
            updatedAmount += paymentService.paymentFee(updatedAmount);

            contract.addInstallment(new Installment(dueDate.plusMonths(i), updatedAmount));
        }
    }
}
