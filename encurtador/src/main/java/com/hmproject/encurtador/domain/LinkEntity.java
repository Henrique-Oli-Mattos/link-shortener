package com.hmproject.encurtador.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "link")
public class LinkEntity {

    @Id
    private String id;
    @Field("original_link")
    private String originalLink;
    @Field("shorten_link")
    private String shortenLink;

    public LinkDto toDto() {
        return new LinkDto(this.id, this.originalLink, this.shortenLink);
    }
}
