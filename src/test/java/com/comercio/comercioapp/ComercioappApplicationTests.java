package com.comercio.comercioapp;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootTest
class ComercioappApplicationTests {

    @Autowired
    PasswordEncoder encoder;

    @Test
    void contextLoads() {
    }

    @Test
    void generarPassword() {
        System.out.println(encoder.encode("12345"));
    }

}
