package com.example.PaymentsImplementationDemo.controller;

import com.example.PaymentsImplementationDemo.dtos.PaymentRequestDto;
import com.example.PaymentsImplementationDemo.service.StripePaymentImpl;
import com.stripe.exception.StripeException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentsController{

    StripePaymentImpl paymentService;

    public PaymentsController(StripePaymentImpl paymentService){
        this.paymentService=paymentService;
    }


    @PostMapping("/payments")
    public ResponseEntity<String> createPaymentLink(@RequestBody PaymentRequestDto paymentRequestDto) throws StripeException {
        String paymentLink = paymentService.makePayment(paymentRequestDto.getOrderId(), paymentRequestDto.getPaymentAmount());
        return new ResponseEntity<>(paymentLink, HttpStatus.OK);
    }

    @GetMapping("/successful")
        public ResponseEntity<String> paymentSuccessful() throws StripeException {
            String success = "Payment was successful. You Order will be delivered soon";
            return new ResponseEntity<>(success, HttpStatus.OK);
    }
}
