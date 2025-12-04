package com.efcon.passenger_service;

import com.efcon.api_gateway.dto.PassengerDto;
import com.efcon.api_gateway.dto.request.CreatePassengerRequest;
import com.efcon.passenger_service.controller.PassengerController;
import com.efcon.passenger_service.kafka.dto.requests.AddFeedBackRequest;
import com.efcon.passenger_service.kafka.publisher.PassengerFeedbackPublisher;
import com.efcon.passenger_service.service.PassengerService;
import lombok.RequiredArgsConstructor;
import org.example.PassengerFeedbackEvent;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PassengerController.class)
class PassengerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PassengerService passengerService;
    @MockitoBean
    private PassengerFeedbackPublisher passengerFeedbackPublisher;

    @Test
    void testFindAllPassengers() throws Exception {
        PassengerDto dto = PassengerDto.builder()
                .uuid(UUID.randomUUID().toString())
                .name("Test User")
                .email("test@gmail.com")
                .phone("+375987654321")
                .status("ACTIVE")
                .build();

        Mockito.when(passengerService.getAllPassengers(PageRequest.of(0, 10)))
                .thenReturn(new PageImpl<>(List.of(dto)));

        mockMvc.perform(get("/api/passengers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].name").value("Test User"))
                .andExpect(jsonPath("$.content[0].email").value("test@gmail.com"));
    }

    @Test
    void testCreatePassenger() throws Exception {
        PassengerDto dto = PassengerDto.builder()
                .uuid(UUID.randomUUID().toString())
                .name("New User")
                .email("new@gmail.com")
                .phone("+375987654321")
                .status("ACTIVE")
                .build();

        Mockito.when(passengerService.createPassenger(any(CreatePassengerRequest.class))).thenReturn(dto);

        mockMvc.perform(post("/api/passengers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"New User\",\"email\":\"new@gmail.com\",\"phone\":\"+375987654321\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("New User"))
                .andExpect(jsonPath("$.email").value("new@gmail.com"));
    }

    @Test
    void testDeletePassenger() throws Exception {
        UUID uuid = UUID.randomUUID();

        mockMvc.perform(delete("/api/passengers/" + uuid))
                .andExpect(status().isOk());

        Mockito.verify(passengerService).deletePassenger(eq(uuid));
    }

    @Test
    void testUpdatePassenger() throws Exception {
        UUID uuid = UUID.randomUUID();
        PassengerDto dto = PassengerDto.builder()
                .uuid(uuid.toString())
                .name("Updated User")
                .email("updated@gmail.com")
                .phone("+375987654321")
                .status("ACTIVE")
                .build();

        Mockito.when(passengerService.updatePassenger(eq(uuid), any(CreatePassengerRequest.class))).thenReturn(dto);

        mockMvc.perform(patch("/api/passengers/" + uuid)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"Updated User\",\"email\":\"updated@gmail.com\",\"phone\":\"+375987654321\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated User"))
                .andExpect(jsonPath("$.email").value("updated@gmail.com"));
    }

    @Test
    void testGetPassengerByUuid() throws Exception {
        UUID uuid = UUID.randomUUID();
        PassengerDto dto = PassengerDto.builder()
                .uuid(uuid.toString())
                .name("Test User")
                .email("test@gmail.com")
                .phone("+375987654321")
                .status("ACTIVE")
                .build();

        Mockito.when(passengerService.getPassengerByUuid(eq(uuid))).thenReturn(dto);

        mockMvc.perform(get("/api/passengers/" + uuid))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Test User"))
                .andExpect(jsonPath("$.email").value("test@gmail.com"));
    }

    @Test
    void testSubmitFeedback() throws Exception {
        UUID tripId = UUID.randomUUID();

        mockMvc.perform(post("/api/passengers/trip/" + tripId + "/feedback")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"description\":\"Great trip\",\"rate\":5}"))
                .andExpect(status().isOk());

        ArgumentCaptor<PassengerFeedbackEvent> captor = ArgumentCaptor.forClass(PassengerFeedbackEvent.class);
        Mockito.verify(passengerFeedbackPublisher).sendFeedback(captor.capture());

        PassengerFeedbackEvent event = captor.getValue();
        assertEquals("Great trip", event.getDescription());
        assertEquals(5, event.getRate());
        assertEquals(tripId, event.getTripId());
    }
}
