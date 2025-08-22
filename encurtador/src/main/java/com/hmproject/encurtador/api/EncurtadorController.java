package com.hmproject.encurtador.api;

import com.hmproject.encurtador.domain.EncurtadorService;
import com.hmproject.encurtador.domain.LinkDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/v1/encurtador")
public class EncurtadorController {

    @Autowired
    EncurtadorService encurtadorService;

    @GetMapping("/{id}")
    public RedirectView redirect(@PathVariable String id){
        String url = encurtadorService.getOriginalUrl(id);
        return new RedirectView(url);
    }

    @PostMapping("/create")
    public LinkDto create(@RequestBody LinkDto link){
        return encurtadorService.create(link);
    }

}
