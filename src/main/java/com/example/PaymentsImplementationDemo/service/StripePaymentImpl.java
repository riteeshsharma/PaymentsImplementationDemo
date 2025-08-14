package com.example.PaymentsImplementationDemo.service;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentLink;
import com.stripe.model.Price;
import com.stripe.param.PaymentLinkCreateParams;
import com.stripe.param.PriceCreateParams;
import org.springframework.stereotype.Service;

@Service
public class StripePaymentImpl implements PaymentService {

    @Override
    public String makePayment(String orderId, Long amount) throws StripeException {
        Stripe.apiKey = "sk_test_51RtIUvBDZftYhJpHUSdz5lrVF8zC6QeKfcWhtcDOG4m8Qpl2yoTTGJckXYAmqvGJ1CWh7V70BXHzKHQgb4YSDg0P00aDl2rRwB";
        PriceCreateParams params =
                PriceCreateParams.builder()
                        .setCurrency("inr")
                        .setUnitAmount(amount)
                        .setProductData(
                                PriceCreateParams.ProductData.builder().setName(orderId).build()
                        )
                        .build();

        Price price = Price.create(params);


        PaymentLinkCreateParams paymentLinkCreateParamsParams =
                PaymentLinkCreateParams.builder()
                        .addLineItem(
                                PaymentLinkCreateParams.LineItem.builder()
                                        .setPrice(price.getId())
                                        .setQuantity(1L)
                                        .build()
                        )
                        .setAfterCompletion
                                (
                                        PaymentLinkCreateParams.AfterCompletion.builder()
                                                .setType
                                                        (PaymentLinkCreateParams.AfterCompletion.Type.REDIRECT)
                                                .setRedirect
                                                        (
                                                                PaymentLinkCreateParams.AfterCompletion.Redirect.builder()
                                                                        .setUrl
                                                                                ("http://localhost:8080/successful")
                                                                        .build()
                                                        )
                                                .build()
                                )
                        .build();

        PaymentLink paymentLink = PaymentLink.create(paymentLinkCreateParamsParams);

        return paymentLink.getUrl();

    }
}

