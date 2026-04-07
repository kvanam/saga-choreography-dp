package com.kish.events;

public record BookingPaymentEvent(String bookingId, boolean paymentCompleted, long amount) {}
