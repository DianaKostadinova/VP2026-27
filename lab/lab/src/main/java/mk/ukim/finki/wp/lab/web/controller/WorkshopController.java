package mk.ukim.finki.wp.lab.web.controller;

import mk.ukim.finki.wp.lab.service.GroupService;
import mk.ukim.finki.wp.lab.service.InstructorService;
import mk.ukim.finki.wp.lab.service.WorkshopService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Controller
public class WorkshopController {

    private final WorkshopService workshopService;
    private final InstructorService instructorService;
    private final GroupService groupService;

    public WorkshopController(WorkshopService workshopService, InstructorService instructorService,
                              GroupService groupService) {
        this.workshopService = workshopService;
        this.instructorService = instructorService;
        this.groupService = groupService;
    }

    @GetMapping("/")
    public String redirectToWorkshops() {
        return "redirect:/workshops";
    }

    @GetMapping("/workshops")
    public String getWorkshopsPage(@RequestParam(required = false) String text,
                                   @RequestParam(required = false) Double maxPrice,
                                   @RequestParam(required = false) String errorMessage,
                                   @RequestParam(required = false) Long instructorId,
                                   Model model) {
        if (text != null && text.isBlank()) {
            text = null;
        }

        if (instructorId != null) {
            model.addAttribute("workshops", workshopService.findAllByInstructor(instructorId));
        } else if (text != null || maxPrice != null) {
            model.addAttribute("workshops", workshopService.search(text, maxPrice));
        } else {
            model.addAttribute("workshops", workshopService.listAll());
        }
        model.addAttribute("instructors", instructorService.findAll());
        model.addAttribute("selectedInstructorId", instructorId);
        model.addAttribute("groups", groupService.findAll());

        if (errorMessage != null && !errorMessage.isBlank()) {
            model.addAttribute("errorMessage", errorMessage);
        }

        return "listWorkshops";
    }

    @GetMapping("/workshops/workshop-form/{id}")
    public String getEditWorkshopForm(@PathVariable Long id, Model model) {
        if (workshopService.findById(id).isEmpty()) {
            return "redirect:/workshops?errorMessage=WorkshopNotFound";
        }
        model.addAttribute("workshop", workshopService.findById(id).get());
        model.addAttribute("instructors", instructorService.findAll());
        return "workshop-form";
    }

    @GetMapping("/workshops/workshop-form")
    public String getAddWorkshopPage(Model model) {
        model.addAttribute("instructors", instructorService.findAll());
        return "workshop-form";
    }

    @PostMapping("/workshops/add")
    public String saveWorkshop(@RequestParam String title,
                               @RequestParam String category,
                               @RequestParam Double price,
                               @RequestParam Integer capacity,
                               @RequestParam Long instructorId) {
        try {
            workshopService.create(title, category, price, capacity, instructorId);
            return "redirect:/workshops";
        } catch (IllegalArgumentException e) {
            return "redirect:/workshops?errorMessage=" + encode(e.getMessage());
        }
    }


    @PostMapping("/workshops/edit/{workshopId}")
    public String editWorkshop(@PathVariable Long workshopId,
                               @RequestParam String title,
                               @RequestParam String category,
                               @RequestParam Double price,
                               @RequestParam Integer capacity,
                               @RequestParam Long instructorId) {
        try {
            workshopService.update(workshopId, title, category, price, capacity, instructorId);
            return "redirect:/workshops";
        } catch (IllegalArgumentException e) {
            return "redirect:/workshops?errorMessage=" + encode(e.getMessage());
        }
    }

    @PostMapping("/workshops/delete/{id}")
    public String deleteWorkshop(@PathVariable Long id) {
        try {
            workshopService.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            return "redirect:/workshops?errorMessage="
                    + encode("This workshop has registrations and cannot be deleted");
        }
        return "redirect:/workshops";
    }

    private String encode(String message) {
        return URLEncoder.encode(message, StandardCharsets.UTF_8);
    }
}