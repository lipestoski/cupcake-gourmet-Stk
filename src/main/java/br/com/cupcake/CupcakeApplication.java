package br.com.cupcake;

import br.com.cupcake.model.Produto;
import br.com.cupcake.repository.ProdutoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;

@SpringBootApplication
public class CupcakeApplication {
    public static void main(String[] args) { SpringApplication.run(CupcakeApplication.class, args); }

    @Bean
    CommandLineRunner seedProducts(ProdutoRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Produto("Cupcake de Chocolate", "Massa de chocolate com cobertura cremosa.", new BigDecimal("9.90"), "Chocolate", true));
                repository.save(new Produto("Cupcake Red Velvet", "Massa red velvet com cream cheese.", new BigDecimal("12.50"), "Red Velvet", true));
                repository.save(new Produto("Cupcake de Baunilha", "Massa leve de baunilha com confeitos.", new BigDecimal("8.50"), "Baunilha", true));
                repository.save(new Produto("Cupcake de Morango", "Recheio de morango e cobertura artesanal.", new BigDecimal("11.00"), "Morango", true));
            }
        };
    }
}
