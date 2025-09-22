package com.luisjpa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.luisjpa.repository.jpa")
@EnableMongoRepositories(basePackages = "com.luisjpa.repository.mongo")
public class Projeto4MongodbApplication {
    public static void main(String[] args) {
        SpringApplication.run(Projeto4MongodbApplication.class, args);
    }
}