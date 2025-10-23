package com.example.event.utils;

import com.example.event.dto.Event.EventResponse;
import com.example.event.model.Event;
import org.springframework.stereotype.Component;

@Component
public class UtilEvent {
    public static EventResponse convertToEventResponse(Event event){
        return new EventResponse(
                event.getTitle(),
                event.getDescription(),
                event.getPlaces(),
                event.getLieu(),
                event.getDebut(),
                event.getFin(),
                event.getOrganizer().getName(),
                event.getStatut(),
                event.getProfil_url()
        );
    }
}
