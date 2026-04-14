package ufrn.br.demo.controllers;

import java.io.IOException;

import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class FinanceiraController {
    
    public void financeira(HttpServletRequest request, HttpServletResponse response) throws IOEXception {


        HttpServletRequest = this.email;

        

    }

    @PostMapping("/saldo")
    public String financeiroPost(@RequestBody String entity) {
        if(sessao){
        }
        
        return entity;
    }
    




}
