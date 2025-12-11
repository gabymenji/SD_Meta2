package com.googol.web.controllers;

import com.googol.model.SearchQuery;
import com.googol.web.services.RMIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@Controller
public class SearchController {

    @Autowired
    private RMIService rmi;

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @GetMapping("/search")
    public String search(
            @RequestParam String q,
            @RequestParam(name = "page", defaultValue = "1") int page,
            Model model
    ) throws Exception {

        SearchQuery query = new SearchQuery(q, page);
        var results = rmi.search(query);

        model.addAttribute("result", results);
        model.addAttribute("query", q);
        model.addAttribute("page", page);

        return "results";
    }

}
