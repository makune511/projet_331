package com.example.event.dto.Event;

import com.example.event.model.Role;
import com.example.event.model.Statut_Event;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class EventResponse {
    private String title;
    private String description;
    private int places;
    private String lieu;
    private LocalDate debut;
    private LocalDate fin;
    private String organizer_name;
    @Enumerated(EnumType.STRING)
    private Statut_Event statutEvent;
    private String profil_url;
}
