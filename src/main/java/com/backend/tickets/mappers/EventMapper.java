package com.backend.tickets.mappers;

import com.backend.tickets.domain.CreateEventRequest;
import com.backend.tickets.domain.CreateTicketTypeRequest;
import com.backend.tickets.domain.dtos.CreateEventRequestDto;
import com.backend.tickets.domain.dtos.CreateEventResponseDto;
import com.backend.tickets.domain.dtos.CreateTicketTypeRequestDto;
import com.backend.tickets.domain.entities.Event;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EventMapper {
    CreateTicketTypeRequest fromDto(CreateTicketTypeRequestDto dto);

    CreateEventRequest fromDto(CreateEventRequestDto dto);

    CreateEventResponseDto toDto(Event event);
}
