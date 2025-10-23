package com.example.event.dto.Event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class EventRequest {
    private String title;
    private String description;
    private int places;
    private String lieu;
    private LocalDate debut;
    private LocalDate fin;
    private Long id_organizer;
    private String profil_url;
}
