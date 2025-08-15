package com.perry.macro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.perry.macro")
public class MacroPortalApplication {

    public static void main(String[] args) {
        SpringApplication.run(MacroPortalApplication.class, args);
    }

}
