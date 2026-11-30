package br.edu.calc.plus;

import java.util.Date;
import java.util.Random;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/** Starts the Calculator Plus Spring Boot application. */
@SpringBootApplication
public class CalculatorPlusApplication {

  /**
   * Launches the Spring application.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    SpringApplication.run(CalculatorPlusApplication.class, args);
  }

  @Bean
  public Random aleatorio() {
    return new Random(new Date().getTime());
  }
}
