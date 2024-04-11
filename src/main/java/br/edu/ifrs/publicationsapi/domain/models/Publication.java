package br.edu.ifrs.publicationsapi.domain.models;

import jakarta.annotation.Nullable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;


@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Data
@Entity
@Table(name = "publication")
public class Publication {

    @EqualsAndHashCode.Include
    @Id
    @Column(length = 100000)
    private String title;
    @Column(length = 100000)
    private String authors;
    @Nullable
    @Column(length = 100000)
    private String journal;

    @Column(name="publication_year")
    private int year;
    private String published;
    private String ePublished;
    @Nullable
    private String volume;
    @Nullable
    private String issue;
    @Nullable
    private String pages;
    @Nullable
    private String doi;

    @Nullable
    private String pmid;
    @Nullable
    @Column(length = 100000)
    private String labels;
    @Column(length = 100000)
    private String qualifiers;
    @Column(length = 100000)
    private String iuid;
    @Column(length = 100000)
    private String url;
    @Nullable
    @Column(length = 100000)
    private String doiUrl;
    @Nullable
    private String pubMedUrl;

    public void setYearAsString(String year){
        if(isNumeric(year))
            this.year = Integer.parseInt(year);
    }




    private static boolean isNumeric(String str){
        return str != null && str.matches("[0-9.]+");
    }


}
