package sn.diti4_2026_jee.service;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import sn.diti4_2026_jee.dao.PersonneRepository;
import sn.diti4_2026_jee.dto.PersonneDTO;
import sn.diti4_2026_jee.mapper.PersonneMapper;
import sn.diti4_2026_jee.entity.Personne;

import java.util.List;

@RequestScoped
@Transactional
public class PersonneService implements IPersonne {
    @Inject
    private PersonneRepository personneRepository;
    //private static final PersonneRepository personneRepository = new PersonneRepository();

    @Override
    public void save(HttpServletRequest request) {
        PersonneDTO personneDTO = new PersonneDTO();
        personneDTO.setAge(Integer.parseInt(request.getParameter("age")));
        personneDTO.setFirstName(request.getParameter("prenom"));
        personneDTO.setLastName(request.getParameter("nom"));
        Personne personne = PersonneMapper.toEntity(personneDTO);
        if (personne.getNom().length() < 3){
            throw new RuntimeException("Nom invalide trop court");
        }
        personneRepository.add(personne);
    }

    @Override
    public void update(HttpServletRequest request) {
        int id = Integer.parseInt(request.getParameter("id"));
        Personne personne = personneRepository.getById(id);
        personne.setAge(Integer.parseInt(request.getParameter("age")));
        personne.setPrenom(request.getParameter("prenom"));
        personne.setNom(request.getParameter("nom"));
        personneRepository.update(personne);
        request.setAttribute("personne", personne);
    }

    @Override
    public void delete(int id) {
        personneRepository.delete(id);
    }

    @Override
    public PersonneDTO findById(int id) {
        Personne personne = personneRepository.getById(id);
        return PersonneMapper.toDto(personne);
    }

    @Override
    public List<PersonneDTO> findAll() {
        return personneRepository.getAll().stream().map(PersonneMapper::toDto).toList();
    }
}
