package com.example.paymobDemo;

import java.util.List;


public class PaymentRequest {

    private Integer amount;
//    private String merchantOrderId;
//    private List<String> paymentMethods;
    private BillingData billingData;

    public BillingData getBillingData() {
        return billingData;
    }

    public void setBillingData(BillingData billingData) {
        this.billingData = billingData;
    }

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

//    public String getMerchantOrderId() {
//        return merchantOrderId;
//    }
//
//    public void setMerchantOrderId(String merchantOrderId) {
//        this.merchantOrderId = merchantOrderId;
//    }
//
//    public List<String> getPaymentMethods() {
//        return paymentMethods;
//    }
//
//    public void setPaymentMethods(List<String> paymentMethods) {
//        this.paymentMethods = paymentMethods;
//    }

}
