package com.luisjpa.repository.mongo;

import com.luisjpa.domain.LogDeAcesso;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LogDeAcessoRepository extends MongoRepository<LogDeAcesso, String> {
}