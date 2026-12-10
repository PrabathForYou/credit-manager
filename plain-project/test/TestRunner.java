import java.math.BigDecimal;

public class TestRunner {
    public static void main(String[] args) {
        approvesEligibleBusiness();
        rejectsTooManyOverdueInvoices();
        rejectsBusinessYoungerThanOneYear();
        approvesAtThresholds();
        checksOverdueInvoicesBeforeBusinessAge();
        System.out.println("All 5 tests passed.");
    }

    private static void approvesEligibleBusiness() {
        assertDecision("Eligible business", 5, 0, "Approved amount: 1000.00");
    }

    private static void rejectsTooManyOverdueInvoices() {
        assertDecision("Too many overdue invoices", 5, 61, "Business has more than 60 overdue invoices");
    }

    private static void rejectsBusinessYoungerThanOneYear() {
        assertDecision("Young business", 0, 0, "Business is less than 1 year old");
    }

    private static void approvesAtThresholds() {
        assertDecision("Threshold values", 1, 60, "Approved amount: 1000.00");
    }

    private static void checksOverdueInvoicesBeforeBusinessAge() {
        assertDecision("Rejection priority", 0, 61, "Business has more than 60 overdue invoices");
    }

    private static void assertDecision(String testName, int yearsInBusiness,
                                       int overdueInvoices, String expected) {
        Business business = new Business.Builder()
                .businessName("Test Business")
                .yearsInBusiness(yearsInBusiness)
                .segmentType("Small")
                .overDueInvoiceCount(overdueInvoices)
                .maxOverDueDateCount(0)
                .requestingAmount(new BigDecimal("1000.00"))
                .paymentTerm(30)
                .build();

        String actual = new StartupRule().execute(business);
        if (!expected.equals(actual)) {
            throw new AssertionError(testName + ": expected <" + expected
                    + "> but was <" + actual + ">");
        }
    }
}
