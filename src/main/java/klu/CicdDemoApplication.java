package klu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan({"klu", "controller"})
public class CicdDemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(CicdDemoApplication.class, args);
    }
}
