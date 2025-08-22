package com.hmproject.encurtador.api;

import com.hmproject.encurtador.domain.HealthResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/statuscheck")
public class HealthcheckController {

    @GetMapping()
    public HealthResponse statuscheck(){
        HealthResponse hr = new HealthResponse("OK", "Application Running", "0.0.1");
        return hr;
    }
}
