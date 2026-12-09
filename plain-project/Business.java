import java.math.BigDecimal;

public class Business {
    private final String name;
    private final int yearsInBusiness;
    private final String segmentType;
    private final int numberOfOverdueInvoices;
    private final int maxDaysOverdue;
    private final BigDecimal requestingAmount;
    private final int paymentTerm;

    public Business(
            String name,
            int yearsInBusiness,
            String segmentType,
            int numOfOverDueInvoices,
            int maxDaysOverdue,
            BigDecimal requestingAmount,
            int paymentTerm) {
        this.name = name;
        this.yearsInBusiness = yearsInBusiness;
        this.segmentType = segmentType;
        this.numberOfOverdueInvoices = numOfOverDueInvoices;
        this.maxDaysOverdue = maxDaysOverdue;
        this.requestingAmount = requestingAmount;
        this.paymentTerm = paymentTerm;
    }

    public Business(Builder builder) {
        this.name = builder.businessName;
        this.yearsInBusiness = builder.yearsInBusiness;
        this.segmentType = builder.segmentType;
        this.numberOfOverdueInvoices = builder.numberOfOverdueInvoices;
        this.maxDaysOverdue = builder.maxDaysOverdue;
        this.requestingAmount = builder.requestingAmount;
        this.paymentTerm = builder.paymentTerm;
    }

    public String getName() {
        return name;
    }

    public int getYearsInBusiness() {
        return yearsInBusiness;
    }

    public String getSegment() {
        return segmentType;
    }

    public int getNumberOfOverdueInvoices() {
        return this.numberOfOverdueInvoices;
    }

    public int getMaxDaysOverdue() {
        return this.maxDaysOverdue;
    }

    public BigDecimal getRequestingAmount() {
        return this.requestingAmount;
    }

    public static class Builder {
        private String businessName;
        private int yearsInBusiness;
        private String segmentType;
        private int numberOfOverdueInvoices;
        private int maxDaysOverdue;
        private BigDecimal requestingAmount;
        private int paymentTerm;

        public Builder businessName(String businessName) {
            this.businessName = businessName;
            return this;
        }

        public Builder yearsInBusiness(int yearsInBusiness) {
            this.yearsInBusiness = yearsInBusiness;
            return this;
        }

        public Builder segmentType(String segmentType) {
            this.segmentType = segmentType;
            return this;
        }

        public Builder overDueInvoiceCount(int overDueInvoiceCount) {
            this.numberOfOverdueInvoices = overDueInvoiceCount;
            return this;
        }

        public Builder maxOverDueDateCount(int maxOverDueDateCount) {
            this.maxDaysOverdue = maxOverDueDateCount;
            return this;
        }

        public Builder requestingAmount(BigDecimal requestingAmount) {
            this.requestingAmount = requestingAmount;
            return this;
        }

        public Builder paymentTerm(int paymentTerm) {
            this.paymentTerm = paymentTerm;
            return this;
        }

        public Business build() {
            return new Business(this);
        }
    }
}
