package org.example.bai01;

import java.util.concurrent.TimeUnit;

public class Main {
        public static void main(String[] args) {
            TokenService tokenService = new TokenService();
            String token = tokenService.generateAccessToken("admin");

            System.out.println("Token:");
            System.out.println(token);

            System.out.println();

            System.out.println("Thời gian hết hạn:");
            System.out.println(
                    tokenService.getExpirationTime() + " ms"
            );

            System.out.println();

            System.out.println("Đổi sang phút:");

            long minutes =
                    TimeUnit.MILLISECONDS.toMinutes(
                            tokenService.getExpirationTime()
                    );

            System.out.println(minutes + " phút");
        }
}
