package com.example.reservation;

import java.time.LocalDate;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import feign.FeignException;

@Service
public class ReservationService {

    private final StudentClient studentClient;
    private final ReservationRepository reservationRepository;

    public ReservationService(StudentClient studentClient, ReservationRepository reservationRepository) {
        this.studentClient = studentClient;
        this.reservationRepository = reservationRepository;
    }

    public Reservation createReservation(Long studentId, String yearUniv,
                                         LocalDate startDate, LocalDate endDate) {
        try {
            // Vérifie l'existence de l'étudiant via OpenFeign
            studentClient.getStudentById(studentId);
        } catch (FeignException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Étudiant introuvable : " + studentId);
        }

        Reservation res = new Reservation();
        res.setStudentId(studentId);
        res.setYearUniv(yearUniv);
        res.setStartDate(startDate);
        res.setEndDate(endDate);
        res.setEstValide(true);
        return reservationRepository.save(res);
    }
}
