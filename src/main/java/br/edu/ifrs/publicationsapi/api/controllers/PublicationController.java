package br.edu.ifrs.publicationsapi.api.controllers;

import br.edu.ifrs.publicationsapi.api.assemblers.PublicationAssembler;
import br.edu.ifrs.publicationsapi.domain.dtos.PublicationDto;
import br.edu.ifrs.publicationsapi.domain.models.Publication;
import br.edu.ifrs.publicationsapi.domain.services.PublicationService;
import lombok.AllArgsConstructor;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/publications")
public class PublicationController {
    private final PublicationService publicationService;
    private final PublicationAssembler publicationAssembler;


    @PostMapping("/send-csv")
    @ResponseStatus(HttpStatus.CREATED)
    public void postCsv(@RequestParam("arquivo") MultipartFile arquivo){
        List<PublicationDto> publicationDtoList = publicationService.convertCsvToPublicationInputList(arquivo);
        List<Publication> publications = publicationAssembler.toCollectionEntity(publicationDtoList);
        publicationService.saveAll(publications);
    }

    @GetMapping
    public ResponseEntity<PublicationDto> returnByDoi(@RequestParam("doi") String doi){
        return publicationService.returnPublicationDtoByDoi(doi)
                .map(publicationAssembler :: toDto)
                .map(ResponseEntity :: ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/by-year/{year}")
    public List<PublicationDto> returnByYear(@PathVariable("year") int year){
        return publicationAssembler
                .toCollectionDto(publicationService.returnAllByYear(year));
    }
    @GetMapping("/export-xlsx")
    @ResponseBody
    public File returnXlsxOfPublicationsDto(){
        List<PublicationDto> publicationDtoList = publicationAssembler
                .toCollectionDto(publicationService.returnAllPublications());

        File file =  publicationService.returnXlsxFromPublictaions(publicationDtoList);

        return file;
    }

}
