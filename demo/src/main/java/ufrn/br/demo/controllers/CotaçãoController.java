package ufrn.br.demo.controllers;

import java.io.IOException;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
public class CotaçãoController {
    
    @GetMapping("/cotacao")
    public void cotacaoGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

        String accept = request.getHeader("Accept");

        if(accept == null || !accept.contains("application/json")) {
            response.setStatus(HttpServletResponse.SC_NOT_ACCEPTABLE);
            return;
        } else {
            response.getWriter().write("{\"moeda\": \"BRL\", \"valor\": 5.10}");
        }
        
    }

}
