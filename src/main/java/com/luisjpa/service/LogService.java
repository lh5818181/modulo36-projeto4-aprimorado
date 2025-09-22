package com.luisjpa.service;

import com.luisjpa.domain.LogDeAcesso;
import com.luisjpa.repository.mongo.LogDeAcessoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class LogService {

    @Autowired
    private LogDeAcessoRepository logRepository;

    public LogDeAcesso registrarAcesso(String usuario, String acao, String detalhes) {
        LogDeAcesso log = new LogDeAcesso();
        log.setUsuario(usuario);
        log.setDataHora(Instant.now());
        log.setAcao(acao);
        log.setDetalhes(detalhes);
        return logRepository.save(log);
    }
}