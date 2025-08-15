package com.perry.macro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.perry.macro.search")
public class MacroSearchApplication {

    public static void main(String[] args) {
        SpringApplication.run(MacroSearchApplication.class, args);
    }

}
