package com.example.event.dto.Image;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class imageRequest {
    private String imageurl;
    private Long id_event;
}
