package mygroup.myfirsthibernet.demospringjpatodo.config;

import mygroup.myfirsthibernet.demospringjpatodo.model.Event;
import mygroup.myfirsthibernet.demospringjpatodo.repository.IEventRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Configuration
public class EventConfig {

    @Bean
    CommandLineRunner commandLineRunner(IEventRepository eventRepository) {
        return args -> {
            var eventList = List.of(
                    new Event(null,
                            "Java Conference",
                            "Tech Community",
                            LocalDate.of(2024, 5, 20),
                            LocalTime.of(10, 0),
                            180,
                            500,
                            350,
                            200.0,
                            "Киев Экспо Центр",
                            "Ежегодная конференция для Java‑разработчиков."
                    ),
                    new Event(null,
                            "Spring Boot Workshop",
                            "CodeHouse",
                            LocalDate.of(2024, 6, 15),
                            LocalTime.of(14, 0),
                            120,
                            200,
                            150,
                            150.0,
                            "Львов IT Hub",
                            "Практический воркшоп по Spring Boot."
                    )
            );

            eventRepository.saveAll(eventList);
        };
    }
}

