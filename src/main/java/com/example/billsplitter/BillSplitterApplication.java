package com.example.billsplitter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Bill Splitter application.
 *
 * @SpringBootApplication is a shortcut annotation that enables:
 *   - @Configuration       : marks this class as a source of Spring bean definitions
 *   - @EnableAutoConfiguration : tells Spring Boot to auto-configure beans based on dependencies
 *   - @ComponentScan       : scans this package (and sub-packages) for @Component, @Service, etc.
 *
 * You do NOT need to change this file. Just run it and the server starts on port 8080.
 */
@SpringBootApplication
public class BillSplitterApplication {

    public static void main(String[] args) {
        SpringApplication.run(BillSplitterApplication.class, args);
    }
}
