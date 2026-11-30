package com.backend.tickets.domain;

import lombok.*;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UpdateTicketTypeRequest {
    private UUID id;
    private String name;
    private Double price;
    private Integer totalAvailable;
    private String description;
}
