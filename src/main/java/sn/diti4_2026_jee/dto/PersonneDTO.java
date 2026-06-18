package sn.diti4_2026_jee.dto;

import lombok.*;

import javax.persistence.*;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class PersonneDTO {
    private int id;
    private String lastName;
    private String firstName;
    private int age;

}
