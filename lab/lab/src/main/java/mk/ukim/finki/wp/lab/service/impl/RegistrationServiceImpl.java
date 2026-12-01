package mk.ukim.finki.wp.lab.service.impl;

import mk.ukim.finki.wp.lab.model.Group;
import mk.ukim.finki.wp.lab.model.Registration;
import mk.ukim.finki.wp.lab.model.Workshop;
import mk.ukim.finki.wp.lab.model.exceptions.GroupFullException;
import mk.ukim.finki.wp.lab.repository.GroupRepository;
import mk.ukim.finki.wp.lab.repository.RegistrationRepository;
import mk.ukim.finki.wp.lab.repository.WorkshopRepository;
import mk.ukim.finki.wp.lab.service.RegistrationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistrationServiceImpl implements RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final WorkshopRepository workshopRepository;
    private final GroupRepository groupRepository;

    public RegistrationServiceImpl(RegistrationRepository registrationRepository,
                                   WorkshopRepository workshopRepository,
                                   GroupRepository groupRepository) {
        this.registrationRepository = registrationRepository;
        this.workshopRepository = workshopRepository;
        this.groupRepository = groupRepository;
    }

    @Override
    @Transactional
    public Registration register(String workshopTitle, Long groupId, String participantName,
                                 String participantEmail, int numberOfSeats) {
        if (workshopTitle == null || groupId == null || participantName == null
                || participantEmail == null || numberOfSeats <= 0) {
            throw new IllegalArgumentException("Invalid registration data");
        }

        Workshop workshop = workshopRepository.findByTitle(workshopTitle)
                .orElseThrow(() -> new IllegalArgumentException("Workshop not found"));

        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new IllegalArgumentException("Group not found"));

        // The group keeps its registrations; it cannot have more than maxMembers
        if (group.isFull()) {
            throw new GroupFullException(group.getName(), group.getMaxMembers());
        }

        if (numberOfSeats > workshop.getCapacity()) {
            throw new IllegalArgumentException("Not enough seats available");
        }

        workshop.setCapacity(workshop.getCapacity() - numberOfSeats);
        workshopRepository.save(workshop);

        Registration registration = new Registration(workshop, group, participantName, participantEmail, numberOfSeats);
        group.getRegistrations().add(registration);
        return registrationRepository.save(registration);
    }
}
