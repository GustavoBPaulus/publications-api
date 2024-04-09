package br.edu.ifrs.publicationsapi.domain.models;

import jakarta.annotation.Nullable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.Year;
import java.util.Date;

@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Data
@Entity
@Table(name = "publication")
public class PublicationModel {

    @EqualsAndHashCode.Include
    @Id
    private String title;
    @Nullable
    private String doi;
    private String authors;
    @Nullable
    private String journal;
    @Column(name="publication_year")
    private Year year;
    private Date published;
    private Date ePublished;
    @Nullable
    private int volume;
    @Nullable
    private int issue;
    @Nullable
    private String pages;
    @Nullable
    private int pmid;
    @Nullable
    private int labels;
    private String qualifiers;
    private String iuid;
    private String url;
    @Nullable
    private String doiUrl;
    @Nullable
    private String pubMedUrl;






}
