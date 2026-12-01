package mk.ukim.finki.wp.lab.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

/**
 * A group (Утринска, Попладневна, Вечерна) that a registration belongs to.
 * The group keeps its registrations and allows at most maxMembers of them.
 */
@Data
@Entity
@Table(name = "registration_groups") // "group" is a reserved word in SQL
@NoArgsConstructor
public class Group {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int maxMembers;

    @OneToMany(mappedBy = "group", fetch = FetchType.EAGER)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Registration> registrations = new ArrayList<>();

    public Group(String name, int maxMembers) {
        this.name = name;
        this.maxMembers = maxMembers;
    }

    public boolean isFull() {
        return registrations.size() >= maxMembers;
    }
}
