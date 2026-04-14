package ufrn.br.demo.controllers;

import java.io.IOException;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping
public class FormularioController {

    @RequestMapping("/lead")
    public void lead (HttpServletRequest request, HttpServletResponse response) throws IOException {
        if("POST".equalsIgnoreCase((request.getMethod()))){
            String email = request.getParameter("email");
            System.out.println(email);
        } else {
            response.getWriter().write("<!DOCTYPE html>\r\n" + //
                                "            <html lang=\"en\">\r\n" + //
                                "            <head>\r\n" + //
                                "                <meta charset=\"UTF-8\">\r\n" + //
                                "                <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\r\n" + //
                                "                <title>Document</title>\r\n" + //
                                "            </head>\r\n" + //
                                "            <body>\r\n" + //
                                "                <forms > \r\n" + //
                                "                    <label> Digite seu email:</label>\r\n" + //
                                "                    <button onclick=></button>></button>\r\n" + //
                                "                </forms>\r\n" + //
                                "            </body>\r\n" + //
                                "            </html>");

        }
    }
}
