package sn.diti4_2026_jee.mapper;

import sn.diti4_2026_jee.dto.PersonneDTO;
import sn.diti4_2026_jee.entity.Personne;

public class PersonneMapper {
    public static Personne toEntity(PersonneDTO dto){
        Personne p = new Personne();
        p.setAge(dto.getAge());
        p.setNom(dto.getLastName());
        p.setPrenom(dto.getFirstName());
        return p;
    }

    public static PersonneDTO toDto(Personne p){
        PersonneDTO dto = new PersonneDTO();
        dto.setId(p.getId());
        dto.setAge(p.getAge());
        dto.setFirstName(p.getPrenom());
        dto.setLastName(p.getNom());
        return dto;
    }
}
