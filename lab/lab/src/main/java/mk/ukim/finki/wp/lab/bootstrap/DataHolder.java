package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Instructor;
import mk.ukim.finki.wp.lab.model.Registration;
import mk.ukim.finki.wp.lab.model.Workshop;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataHolder {
    public static List<Instructor> instructors = null;
    public static List<Workshop> workshops = null;
    public static List<Registration> registrations = null;

    @PostConstruct
    public void init() {
        instructors = new ArrayList<>();
        Instructor petko = new Instructor(1L, "Petko", "Petkov", "petko.petkov@finki.ukim.mk", "Programming");
        Instructor ana = new Instructor(2L, "Ana", "Anovska", "ana.anovska@finki.ukim.mk", "Design & Art");
        Instructor marko = new Instructor(3L, "Marko", "Markovski", "marko.markovski@finki.ukim.mk", "Business & Communication");
        instructors.add(petko);
        instructors.add(ana);
        instructors.add(marko);

        workshops = new ArrayList<>();
        workshops.add(new Workshop("Intro to Java", "Programming", 1200.0, 20, petko));
        workshops.add(new Workshop("Spring Boot Basics", "Programming", 1800.0, 15, petko));
        workshops.add(new Workshop("UI/UX Design", "Design", 1500.0, 10, ana));
        workshops.add(new Workshop("Photography 101", "Art", 900.0, 0, ana));
        workshops.add(new Workshop("Public Speaking", "Soft Skills", 700.0, 25, marko));
        workshops.add(new Workshop("Data Science with Python", "Data", 2000.0, 12, petko));
        workshops.add(new Workshop("Digital Marketing", "Marketing", 1100.0, 18, marko));
        workshops.add(new Workshop("Watercolor Painting", "Art", 800.0, 8, ana));
        workshops.add(new Workshop("Docker & DevOps", "Programming", 1900.0, 0, petko));
        workshops.add(new Workshop("Creative Writing", "Literature", 600.0, 30, marko));

        registrations = new ArrayList<>();
    }
}