package mygroup.myfirsthibernet.demospringjpatodo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
public class Event
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String organizer;
    private LocalDate date;
    private LocalTime startTime;
    private int durationMinutes;
    private int totalTickets;
    private int availableTickets;
    private double ticketPrice;
    private String location;
    private String description;
}
