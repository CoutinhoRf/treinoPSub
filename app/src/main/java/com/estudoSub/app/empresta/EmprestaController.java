package com.estudoSub.app.empresta;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/emprestas")
public class EmprestaController {

    @Autowired
    private EmprestaService emprestaService;

    @GetMapping
    public List<Empresta> listarTodas() {
        return emprestaService.listarTodas();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Empresta criar(@RequestBody EmprestasDto empresta,
                        @AuthenticationPrincipal Jwt jwt) {
        System.out.println(jwt.getClaimAsStringList("https://social-insper.com/roles"));
        return emprestaService.criar(empresta);
    }

    @GetMapping("/{id}")
    public Empresta buscarPorId(@PathVariable Integer id) {
        return emprestaService.buscarPorId(id);
    }
}
