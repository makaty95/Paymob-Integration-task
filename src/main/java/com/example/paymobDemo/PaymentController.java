package com.example.paymobDemo;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class PaymentController {

    private final PaymobService paymobService;

    public PaymentController(PaymobService paymobService) {
        this.paymobService = paymobService;
    }

    @PostMapping("/api/payment/create")
    public ResponseEntity<?> createPayment(@RequestBody PaymentRequest paymentRequest) {
        String checkoutUrl = paymobService.createPaymentIntent(
                paymentRequest.getAmount(),
                paymentRequest.getBillingData()
        );
        return ResponseEntity.ok().body("{\"checkoutUrl\":\"" + checkoutUrl + "\"}");
    }

    @PostMapping("/paymob-webhook")
    public ResponseEntity<String> handleWebhook(@RequestBody Map<String, Object> payload) {
        System.out.println("Received webhook: " + payload);

        // process transaction updates here
        return ResponseEntity.ok("Webhook received");
    }

}
