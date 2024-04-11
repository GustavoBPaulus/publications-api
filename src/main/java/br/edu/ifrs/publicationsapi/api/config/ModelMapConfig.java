package br.edu.ifrs.publicationsapi.api.config;

import br.edu.ifrs.publicationsapi.domain.dtos.PublicationDto;
import br.edu.ifrs.publicationsapi.domain.models.Publication;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapConfig {
    @Bean
    public ModelMapper modelMapper(){
        var modelMapper = new ModelMapper();
        modelMapper.createTypeMap(PublicationDto.class, Publication.class)
                .addMappings(mapper ->{
                    mapper.map(PublicationDto :: getYear, Publication :: setYearAsString);
                    });

                return modelMapper;
    }

}
