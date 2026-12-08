package com.example.reservation;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService reservationService;
    private final ReservationRepository reservationRepository;
    private final StudentClient studentClient;

    public ReservationController(ReservationService reservationService,
                                 ReservationRepository reservationRepository,
                                 StudentClient studentClient) {
        this.reservationService = reservationService;
        this.reservationRepository = reservationRepository;
        this.studentClient = studentClient;
    }

    @PostMapping
    public Reservation create(@RequestParam Long studentId,
                              @RequestParam String yearUniv,
                              @RequestParam String startDate,
                              @RequestParam String endDate) {
        return reservationService.createReservation(studentId, yearUniv,
                LocalDate.parse(startDate), LocalDate.parse(endDate));
    }

    @GetMapping
    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    // Appelé plusieurs fois : le port alterne entre les instances Student (round robin)
    @GetMapping("/instance-test")
    public Map<String, String> instanceTest() {
        return studentClient.getInstance();
    }
}
