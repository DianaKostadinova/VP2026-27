package mk.ukim.finki.wp.lab.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "registrations")
@NoArgsConstructor
public class Registration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Workshop workshop;

    @ManyToOne
    private Group group;

    private String participantName;
    private String participantEmail;
    private int numberOfSeats;

    public Registration(Workshop workshop, Group group, String participantName, String participantEmail, int numberOfSeats) {
        this.workshop = workshop;
        this.group = group;
        this.participantName = participantName;
        this.participantEmail = participantEmail;
        this.numberOfSeats = numberOfSeats;
    }
}
