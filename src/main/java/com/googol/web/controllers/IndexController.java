package com.googol.web.controllers;

import com.googol.web.services.RMIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class IndexController {

    @Autowired
    private RMIService rmi;

    @PostMapping("/index")
    public String indexUrl(@RequestParam("url") String url, Model model) {
        try {
            rmi.indexUrl(url);    // chama o Downloader via RMI
            model.addAttribute("msg", "URL enviada para indexação: " + url);
        } catch (Exception e) {
            model.addAttribute("msg", "Erro ao indexar URL: " + e.getMessage());
        }

        // volta para a página inicial (home.html)
        return "home";
    }
}
