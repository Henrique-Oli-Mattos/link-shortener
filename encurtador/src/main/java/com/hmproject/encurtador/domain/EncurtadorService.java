package com.hmproject.encurtador.domain;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
public class EncurtadorService {

    @Autowired
    private EncurtadorRepository repository;

    public String getOriginalUrl(String shortenLink) {
        LinkEntity link;
        try {
            link = repository.findByShortenLink(shortenLink);
            return link.getOriginalLink();
        }catch (Exception ex){
            log.error(ex.getMessage());
            return null;
        }

    }

    public LinkDto create(LinkDto link) {
        boolean aux = false;
        String shortenLink;

        do {
            shortenLink = UUID.randomUUID().toString().substring(0, 8);
            if (getOriginalUrl(shortenLink) == null) {
                aux = true;
            }
        }while (aux = false);
        LinkEntity linkEntity = new LinkEntity(null, link.originalLink(), shortenLink);
        return repository.save(linkEntity).toDto();
    }
}
