package fr.orsys.msa.gc.web;

import fr.orsys.msa.gc.web.service.Client;
import fr.orsys.msa.gc.web.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ClientGraphqlController {

    final private ClientService clientService;
    @QueryMapping(name = "clients")
    public List<Client> getAllClients(){
        return clientService.getAllClients();
    }

    
}
