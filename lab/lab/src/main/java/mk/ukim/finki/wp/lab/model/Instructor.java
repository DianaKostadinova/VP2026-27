package mk.ukim.finki.wp.lab.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "instructors")
@NoArgsConstructor
public class Instructor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String surname;
    private String email;
    private String experience;

    @OneToMany(mappedBy = "instructor")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Workshop> workshops = new ArrayList<>();

    public Instructor(String name, String surname, String email, String experience) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.experience = experience;
    }
}
