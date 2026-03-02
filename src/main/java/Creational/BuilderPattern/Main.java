package Creational.BuilderPattern;

import static Creational.BuilderPattern.User.Builder.*;

public class Main {

    public static void main(String[] args) {
        User user = User.builder()
                .name("Vishwajeet")
                .address("Gwalior")
                .email("vj@gmail.com")
                .phone("99999999999")
                .build();

        System.out.println(user);
    }
}
