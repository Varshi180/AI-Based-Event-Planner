package com.eventplanner.eventplanner.service;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RazorpayService {

    @Value("${razorpay.key.id}")
    private String keyId;

    @Value("${razorpay.key.secret}")
    private String keySecret;

    @Value("${razorpay.currency}")
    private String currency;

    public Order createOrder(Double amount, String receiptId) throws RazorpayException {
        RazorpayClient razorpayClient = new RazorpayClient(keyId, keySecret);

        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount", amount * 100); // Amount in paise (multiply by 100)
        orderRequest.put("currency", currency);
        orderRequest.put("receipt", receiptId);

        return razorpayClient.orders.create(orderRequest);
    }

    public String getKeyId() {
        return keyId;
    }
}
