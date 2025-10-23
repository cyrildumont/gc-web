package fr.orsys.msa.gc.web;

import fr.orsys.msa.gc.web.service.Client;
import fr.orsys.msa.gc.web.service.ClientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

@Controller
@RequiredArgsConstructor
@Slf4j
public class HomeController {

    final private ClientService clientService;

    final private DiscoveryClient discoveryClient;

    @Value("${app.front.state}")
    private String color;

    @GetMapping("/")
    public String home(Model model){
        try {
            String hostName = InetAddress.getLocalHost().getHostName();
            model.addAttribute("hostName", hostName);
        } catch (UnknownHostException e) {
            log.error(e.getMessage(), e);
        }
        List<Client> allClients = null;
        try {
            allClients = clientService.getAllClients();
        } catch (Exception e) {
            model.addAttribute("clients", allClients);
            log.error("Impossible de récupérer les clients", e);
        }
        model.addAttribute("clients", allClients);
        model.addAttribute("color", color);
        return "listeClients";
    }
}
