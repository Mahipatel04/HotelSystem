package ca.senecacollege.application.model;

public class PaymentInfo {
    private double totalPayment;
    private double discountAmount;

    public PaymentInfo(double totalPayment, double discountAmount) {
        this.totalPayment = totalPayment;
        this.discountAmount = discountAmount;
    }

    public double getTotalPayment() {
        return totalPayment;
    }

    public void setTotalPayment(double totalPayment) {
        this.totalPayment = totalPayment;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(double discountAmount) {
        this.discountAmount = discountAmount;
    }
}