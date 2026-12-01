package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Group;
import mk.ukim.finki.wp.lab.model.Instructor;
import mk.ukim.finki.wp.lab.model.Workshop;
import mk.ukim.finki.wp.lab.repository.GroupRepository;
import mk.ukim.finki.wp.lab.repository.InstructorRepository;
import mk.ukim.finki.wp.lab.repository.WorkshopRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataHolder {

    private final InstructorRepository instructorRepository;
    private final WorkshopRepository workshopRepository;
    private final GroupRepository groupRepository;

    public DataHolder(InstructorRepository instructorRepository, WorkshopRepository workshopRepository,
                      GroupRepository groupRepository) {
        this.instructorRepository = instructorRepository;
        this.workshopRepository = workshopRepository;
        this.groupRepository = groupRepository;
    }

    @PostConstruct
    public void init() {
        if (groupRepository.count() == 0) {
            groupRepository.saveAll(List.of(
                    new Group("Утринска група", 15),
                    new Group("Попладневна група", 20),
                    new Group("Вечерна група", 10)
            ));
        }

        // Instructors are saved first, because workshops reference them
        if (instructorRepository.count() == 0) {
            instructorRepository.saveAll(List.of(
                    new Instructor("Petko", "Petkov", "petko.petkov@finki.ukim.mk", "Programming"),
                    new Instructor("Ana", "Anovska", "ana.anovska@finki.ukim.mk", "Design & Art"),
                    new Instructor("Marko", "Markovski", "marko.markovski@finki.ukim.mk", "Business & Communication")
            ));
        }

        if (workshopRepository.count() == 0) {
            List<Instructor> instructors = instructorRepository.findAll(Sort.by("id"));
            Instructor petko = instructors.get(0);
            Instructor ana = instructors.get(1);
            Instructor marko = instructors.get(2);

            workshopRepository.saveAll(List.of(
                    new Workshop("Intro to Java", "Programming", 1200.0, 20, petko),
                    new Workshop("Spring Boot Basics", "Programming", 1800.0, 15, petko),
                    new Workshop("UI/UX Design", "Design", 1500.0, 10, ana),
                    new Workshop("Photography 101", "Art", 900.0, 0, ana),
                    new Workshop("Public Speaking", "Soft Skills", 700.0, 25, marko),
                    new Workshop("Data Science with Python", "Data", 2000.0, 12, petko),
                    new Workshop("Digital Marketing", "Marketing", 1100.0, 18, marko),
                    new Workshop("Watercolor Painting", "Art", 800.0, 8, ana),
                    new Workshop("Docker & DevOps", "Programming", 1900.0, 0, petko),
                    new Workshop("Creative Writing", "Literature", 600.0, 30, marko)
            ));
        }
    }
}
