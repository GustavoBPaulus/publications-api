package br.edu.ifrs.publicationsapi.api.controllers;

import br.edu.ifrs.publicationsapi.domain.models.PublicationModel;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/publications")
public class PublicationController {
    @PostMapping("/send-csv")
    @ResponseStatus(HttpStatus.CREATED)
    public void submeterCsv(@RequestBody List<PublicationModel> linhasDoCsv){
        linhasDoCsv.forEach(p ->{
            System.out.println(p.getTitle());
        });

    }

}
