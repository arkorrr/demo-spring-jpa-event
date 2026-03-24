package mygroup.myfirsthibernet.demospringjpatodo.repository;

import mygroup.myfirsthibernet.demospringjpatodo.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface IEventRepository extends JpaRepository<Event, Long>
{
    @Query("Select e from Event e where e.date = :date and e.availableTickets > 0")
    List<Event> findAvailableEventsByDate(@Param("date") LocalDate date);

    @Query("Select e from Event e where e.organizer = :organizer")
    List<Event> findEventsByOrganizer(@Param("organizer") String organizer);

    @Query("Select e from Event e where e.location = :location")
    List<Event> findEventsByLocation(@Param("location") String location);

    @Query("SELECT e from Event e WHERE e.availableTickets <= (e.totalTickets * 0.1)")
    List<Event> findAlmostSoldOutEvents();

    @Query("Select e from Event e Where e.availableTickets < 0 order by (e.ticketPrice * e.totalTickets) desc")
    List<Event> findSoldOutEventsOrderByProfit();
}
