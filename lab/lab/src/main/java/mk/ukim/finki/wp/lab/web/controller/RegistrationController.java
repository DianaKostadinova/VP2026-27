package mk.ukim.finki.wp.lab.web.controller;

import jakarta.servlet.http.HttpServletRequest;
import mk.ukim.finki.wp.lab.model.Registration;
import mk.ukim.finki.wp.lab.model.exceptions.GroupFullException;
import mk.ukim.finki.wp.lab.service.RegistrationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Controller
@RequestMapping("/registration")
public class RegistrationController {

    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping
    public String register(@RequestParam String workshopTitle,
                           @RequestParam Long groupId,
                           @RequestParam String participantName,
                           @RequestParam String participantEmail,
                           @RequestParam int numSeats,
                           @RequestHeader("User-Agent") String browser,
                           HttpServletRequest request,
                           Model model) {
        Registration registration;
        try {
            registration = registrationService.register(workshopTitle, groupId, participantName, participantEmail, numSeats);
        } catch (IllegalArgumentException | GroupFullException e) {
            return "redirect:/workshops?errorMessage=" + URLEncoder.encode(e.getMessage(), StandardCharsets.UTF_8);
        }

        model.addAttribute("registration", registration);
        model.addAttribute("ipAddress", request.getRemoteAddr());
        model.addAttribute("browser", browser);
        return "registrationConfirmation";
    }
}