package org.manage.recipe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication(scanBasePackages = {"controllers", "forms"})
@ConfigurationPropertiesScan
public class EducativeRecipeManagement {

    public static void main(String[] args) {
        SpringApplication.run(EducativeRecipeManagement.class, args);
    }

}