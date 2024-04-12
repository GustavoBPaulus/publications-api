package br.edu.ifrs.publicationsapi.api.assemblers;

import br.edu.ifrs.publicationsapi.domain.dtos.PublicationDto;
import br.edu.ifrs.publicationsapi.domain.models.Publication;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.modelmapper.ModelMapper;

import java.util.List;

@AllArgsConstructor
@Component
public class PublicationAssembler {
    private final ModelMapper modelMapper;

    public Publication toEntity(PublicationDto publicationDto){
        return modelMapper.map(publicationDto, Publication.class);
    }

    public PublicationDto toDto(Publication publication){
        return modelMapper.map(publication, PublicationDto.class);
    }

    public List<Publication> toCollectionEntity(List<PublicationDto> publicationDtos){
        return publicationDtos
                .stream()
                .map(this :: toEntity)
                .toList();
    }

    public List<PublicationDto> toCollectionDto(List<Publication> publications){
        return publications
                .stream()
                .map(this :: toDto)
                .toList();
    }


}
