public class StartupRule implements CreditRule {
    @Override
    // Implements a credit rule using the Strategy pattern.
    public String execute(Business business) {
        if (business.getNumberOfOverdueInvoices() > 60) {
            return "Business has more than 60 overdue invoices";
        } else if (business.getYearsInBusiness() < 1) {
            return "Business is less than 1 year old";
        } else {
            return "Approved amount: " + business.getRequestingAmount();
        }
    }
}
