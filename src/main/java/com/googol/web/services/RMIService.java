package com.googol.web.services;

import com.googol.barrels.Barrel;
import com.googol.gateway.Gateway;
import com.googol.util.RmiUtils;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

@Service
public class RMIService {

    private Gateway gateway;
    private Barrel barrel1;
    private Barrel barrel2;

    @PostConstruct
    public void init() throws Exception {
        System.out.println("[RMI] Ligando ao Gateway...");
        gateway = RmiUtils.lookup("127.0.0.1", 1099, "Gateway", Gateway.class);

        System.out.println("[RMI] Ligando aos Barrels...");
        barrel1 = RmiUtils.lookup("127.0.0.1", 1099, "Barrel1", Barrel.class);
        barrel2 = RmiUtils.lookup("127.0.0.1", 1100, "Barrel2", Barrel.class);
    }


    public void indexUrl(String url) throws Exception {
        gateway.indexUrl(url);
    }

    public Object search(com.googol.model.SearchQuery q) throws Exception {
        return gateway.search(q);
    }

    public int inlinks(String url) throws Exception {
        return gateway.inlinks(url);
    }

    public Object stats() throws Exception {
        return gateway.stats();
    }

    public java.util.List<String> backlinks(String url) throws Exception {
        return gateway.backlinks(url);
    }

    public Object getBarrel1Stats() throws Exception {
        return barrel1.stats();
    }

    public Object getBarrel2Stats() throws Exception {
        return barrel2.stats();
    }
}
