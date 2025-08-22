package com.hmproject.encurtador.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class HealthResponse {
    private String status;
    private String message;
    private String version;

    public HealthResponse(String status, String message, String version) {
        this.status = status;
        this.message = message;
        this.version = version;
    }
}
