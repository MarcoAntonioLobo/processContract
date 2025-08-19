
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;
import java.util.Scanner;
import model.entities.Contract;
import model.entities.Installment;
import model.services.ContractService;
import model.services.OnlinePaymentService;
import model.services.PaypalService;

public class Main {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        try {
            System.out.println("Enter contract data:");

            System.out.print("Contract number:");
            int number = sc.nextInt();
            sc.nextLine();

            System.out.print("Date (dd/MM/yyyy): ");
            String dateStr = sc.nextLine();
            LocalDate date = LocalDate.parse(dateStr, fmt);

            System.out.print("Contract value:");
            double totalValue = sc.nextDouble();

            System.out.print("Enter the number of installments:");
            int months = sc.nextInt();

            Contract contract = new Contract(number, date, totalValue);

            OnlinePaymentService paypal = new PaypalService();
            ContractService contractService = new ContractService(paypal);

            contractService.processContract(contract, months);

            System.out.println("Installments:");
            for (Installment inst : contract.getInstallments()) {
                System.out.println(inst.getDueDate().format(fmt) + " - " + String.format("%.2f", inst.getAmount()));
            }

        } catch (DateTimeParseException e) {
            System.out.println("Error: invalid date format. Use dd/MM/yyyy.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: invalid value. " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
