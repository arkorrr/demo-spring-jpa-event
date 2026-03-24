package mygroup.myfirsthibernet.demospringjpatodo.service;

import mygroup.myfirsthibernet.demospringjpatodo.model.Event;
import mygroup.myfirsthibernet.demospringjpatodo.repository.IEventRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService
{
    private final IEventRepository eventRepository;

    public EventService(IEventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public List<Event> getAllEvent()
    {
        return eventRepository.findAll();
    }

    public Event addEvent(Event event)
    {
        return eventRepository.save(event);
    }

    public void deleteEvent(Long id)
    {
        eventRepository.deleteById(id);
    }

    public Event updateEvent(Long id, Event eventDetails)
    {
        Event event = eventRepository.findById(id).orElseThrow();
        event.setTitle(eventDetails.getTitle());
        event.setOrganizer(eventDetails.getOrganizer());
        event.setDate(eventDetails.getDate());
        event.setStartTime(eventDetails.getStartTime());
        event.setDurationMinutes(eventDetails.getDurationMinutes());
        event.setTotalTickets(eventDetails.getTotalTickets());
        event.setAvailableTickets(eventDetails.getAvailableTickets());
        event.setTicketPrice(eventDetails.getTicketPrice());
        event.setLocation(eventDetails.getLocation());
        event.setDescription(eventDetails.getDescription());

        return eventRepository.save(event);
    }


}
