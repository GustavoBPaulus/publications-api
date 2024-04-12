package br.edu.ifrs.publicationsapi.domain.services;

import br.edu.ifrs.publicationsapi.domain.dtos.PublicationDto;
import br.edu.ifrs.publicationsapi.domain.models.Publication;
import br.edu.ifrs.publicationsapi.domain.repositories.PublicationRepository;
import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.databind.SequenceWriter;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;
import com.github.sett4.dataformat.xlsx.XlsxMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class PublicationService {
    private final PublicationRepository publicationRepository;

    @Transactional
    public void saveAll(List<Publication> publications){
        publicationRepository.saveAll(publications);
    }

    public Optional<Publication> returnPublicationDtoByDoi(String doi){
        return publicationRepository.findByDoi(doi);
    }

    public List<Publication> returnAllByYear(int year){
        return publicationRepository.findByYear(year);
    }

    public List<Publication> returnAllPublications(){
        return publicationRepository.findAll();
    }


    public List<PublicationDto> convertCsvToPublicationInputList(MultipartFile arquivo){
        List<PublicationDto> publicationsInputs = new ArrayList<PublicationDto>();
        CsvMapper mapper = new CsvMapper();
        CsvSchema schema = getPublicationsDtoCsvSchema();
        try {
            MappingIterator<PublicationDto> it = mapper
                    .readerFor(PublicationDto.class)
                    .with(schema)
                    .readValues(arquivo.getInputStream());
             publicationsInputs = it.readAll();



        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return publicationsInputs;
    }

    private static CsvSchema getPublicationsDtoCsvSchema() {
        CsvSchema schema = CsvSchema.builder()
                .addColumn("title")
                .addColumn("authors")
                .addColumn("journal")
                .addColumn("year")
                .addColumn("published")
                .addColumn("E-published")
                .addColumn("volume")
                .addColumn("issue")
                .addColumn("pages")
                .addColumn("doi")
                .addColumn("pmid")
                .addColumn("labels")
                .addColumn("qualifiers")
                .addColumn("iuid")
                .addColumn("url")
                .addColumn("DOI URL")
                .addColumn("PubMed URL")
                .build()
                .withHeader();
        return schema;
    }

    public File returnXlsxFromPublictaions(List<PublicationDto> publicationDtoList){
        File file = null;
        try {
             file = File.createTempFile("publicationsExported", ".xlsx");
             XlsxMapper mapper = new XlsxMapper();
             CsvSchema schema = getPublicationsDtoCsvSchema();
             SequenceWriter writer = mapper.writer(schema).writeValues(file);
             publicationDtoList.forEach(pDto ->{
                 try {
                     writer.write(pDto);
                 } catch (IOException e) {
                     throw new RuntimeException(e);
                 }
             });
             writer.close();


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return  file;
    }

}
