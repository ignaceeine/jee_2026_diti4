package sn.diti4_2026_jee.service;

import jakarta.servlet.http.HttpServletRequest;
import sn.diti4_2026_jee.dto.PersonneDTO;

import java.util.List;

public interface IPersonne {
    void save(HttpServletRequest request);
    void update(HttpServletRequest request);
    void delete(int id);
    PersonneDTO findById(int id);
    List<PersonneDTO> findAll();
}
