package br.edu.ifrs.publicationsapi.api.controllers;

import br.edu.ifrs.publicationsapi.api.assemblers.PublicationAssembler;
import br.edu.ifrs.publicationsapi.api.dtos.PublicationDto;
import br.edu.ifrs.publicationsapi.domain.models.Publication;
import br.edu.ifrs.publicationsapi.domain.services.PublicationService;
import lombok.AllArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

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
    public ResponseEntity<Resource> returnXlsxOfPublicationsDto(){
        List<PublicationDto> publicationDtoList = publicationAssembler
                .toCollectionDto(publicationService.returnAllPublications());
        InputStreamResource resource = publicationService.returnXlsxFromPublictaions(publicationDtoList);

        HttpHeaders headers = new HttpHeaders();
        headers.add("Cache-Control", "no-cache, no-store, must-revalidate");
        headers.add("Pragma", "no-cache");
        headers.add("Expires", "0");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(resource);
    }

}
