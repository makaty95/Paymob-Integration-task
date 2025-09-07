package com.example.paymobDemo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class PaymobService {

    @Value("${paymob.api.url}")
    private String paymobApiUrl;

    @Value("${paymob.secret.key}")
    private String secretKey;

    @Value("${paymob.public.key}")
    private String publicKey;

    @Value("${paymob.integration.id}")
    private int integrationId;

    @Value("${paymob.redirection.url}")
    private String redirectionUrl;

    @Value("${paymob.notification.url}")
    private String notificationUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public String createPaymentIntent(Integer amount, BillingData billingData) {
        String url = paymobApiUrl;

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("amount", amount);
        requestBody.put("currency", "EGP");
        requestBody.put("payment_methods", new Integer[]{integrationId});
        requestBody.put("billing_data", billingData);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + secretKey);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Map> response = restTemplate.exchange(url, HttpMethod.POST, entity, Map.class);

        if (response.getBody() != null) {
            String clientSecret = (String) response.getBody().get("client_secret");

            // Build checkout URL
            return "https://accept.paymob.com/unifiedcheckout/?publicKey=" + publicKey + "&clientSecret=" + clientSecret;
        } else {


            throw new RuntimeException("Failed to create payment intent");
        }
    }

}
