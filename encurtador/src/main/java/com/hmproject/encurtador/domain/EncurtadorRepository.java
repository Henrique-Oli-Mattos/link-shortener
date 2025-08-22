package com.hmproject.encurtador.domain;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface EncurtadorRepository extends MongoRepository<LinkEntity, String> {
    LinkEntity findByShortenLink(String shortenLink);
}
