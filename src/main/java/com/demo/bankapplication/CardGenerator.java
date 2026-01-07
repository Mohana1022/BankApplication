package com.demo.bankapplication;

import java.security.SecureRandom;

public class CardGenerator {

    private static final SecureRandom random = new SecureRandom();

    public static Long generateCardNumber() {
        long card = 0;
        for (int i = 0; i < 16; i++) {
            card = card * 10 + random.nextInt(10);
        }
        return card;
    }

    public static int generatePin() {
        return 1000 + random.nextInt(9000);
    }
}

