package com.luisjpa.service;

import com.luisjpa.Projeto4MongodbApplication;
import com.luisjpa.domain.LogDeAcesso;
import com.luisjpa.repository.mongo.LogDeAcessoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(classes = Projeto4MongodbApplication.class)
public class LogServiceTest {

    @Autowired
    private LogDeAcessoRepository logRepository;

    @Test
    public void testRegistrarLogDeAcesso() {
        LogDeAcesso log = new LogDeAcesso();
        log.setUsuario("teste@user.com");
        log.setAcao("LOGIN");
        log.setDetalhes("Login bem-sucedido");

        LogDeAcesso logSalvo = logRepository.save(log);
        assertNotNull(logSalvo.getId());
    }
}