package br.edu.ifrs.publicationsapi.domain.dtos;




import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class PublicationDto {
    private String title;

    private String authors;

    private String journal;


    private String year;
    @JsonProperty("published")
    private String published;
    @JsonProperty("E-published")
    private String ePublished;

    private String volume;

    private String issue;

    private String pages;

    private String doi;


    private String pmid;

    private String labels;
    private String qualifiers;
    private String iuid;
    private String url;
    @JsonProperty("DOI URL")
    private String doiUrl;
    @JsonProperty("PubMed URL")
    private String pubMedUrl;



}
