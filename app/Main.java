// Didn't use any kind of AI tool for this project .
// I wanted to make micro level decisions .
// Didn't use any package managers or third party stuff .
// Mainly focused on the happy path

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Please enter the business name : ");
        String businessName =  input.nextLine();

        System.out.println("Please enter the Years in business : ");
        int yearsInBusiness = input.nextInt();
        input.nextLine();

        System.out.println("Please enter the segment type (Examples : Small, Medium, Large) ");
        String segmentType = input.nextLine();

        System.out.println("Requesting amount : ");
        BigDecimal amountRequesting = input.nextBigDecimal();

        System.out.println("Please enter the payment term (30 - 60) : ");
        int paymentTerm = input.nextInt();

        while (paymentTerm < 30 || paymentTerm > 60) {
            System.out.println("Invalid input! Payment term must be between 30 and 60.");
            System.out.println("Please enter the payment term (30 - 60) : ");
            paymentTerm = input.nextInt();
        }

        System.out.println("Enter number of overdue invoices : ");
        int overDueInvoiceCount = input.nextInt();

        System.out.println("Please insert maximum overdue dates count : ");
        int maxOverDueDateCount = input.nextInt();

        // Used a builder to construct instead of normal construction
        Business business = new Business.Builder()
                .businessName(businessName)
                .yearsInBusiness(yearsInBusiness)
                .segmentType(segmentType)
                .overDueInvoiceCount(overDueInvoiceCount)
                .maxOverDueDateCount(maxOverDueDateCount)
                .requestingAmount(amountRequesting)
                .paymentTerm(paymentTerm)
                .build();

        CreditRule rule = new StartupRule();
        System.out.println(rule.execute(business));
    }
}
