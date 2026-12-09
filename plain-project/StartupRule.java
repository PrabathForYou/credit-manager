public class StartupRule implements CreditRule {
    @Override
    // Used separate class for rules .strategy behavior pattern because there were multiple rules
    public String execute(Business businessObj) {
        if (businessObj.getNumberOfOverdueInvoices() > 60) {
            return "Overdued more that 60 days";
        } else if (businessObj.getYearsInBusiness() < 1) {
            return "Business is younger than 1 year";
        } else {
            return "Approved of amount : " + businessObj.getRequestingAmount();
        }
    }
}
