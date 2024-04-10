package br.edu.ifrs.publicationsapi.api.controllers;

import br.edu.ifrs.publicationsapi.domain.models.PublicationModel;
import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/publications")
public class PublicationController {

    @PostMapping("/send-csv")
    @ResponseStatus(HttpStatus.CREATED)
    public void submeterCsv(@RequestParam("arquivo") MultipartFile arquivo){
        CsvMapper mapper = new CsvMapper();
        CsvSchema schema = CsvSchema.emptySchema().withHeader();
        try {
            MappingIterator<PublicationModel> it = mapper
                    .readerFor(PublicationModel.class)
                    .with(schema)
                    .readValues(arquivo.getInputStream());
            List<PublicationModel>  publications = it.readAll();

            publications.forEach(p ->{
                System.out.println(p.getTitle());
            });

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}
