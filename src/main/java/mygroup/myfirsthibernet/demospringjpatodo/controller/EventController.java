package mygroup.myfirsthibernet.demospringjpatodo.controller;

import mygroup.myfirsthibernet.demospringjpatodo.model.Event;
import mygroup.myfirsthibernet.demospringjpatodo.service.EventService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class EventController
{
    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping
    public List<Event> getEvents()
    {
        return eventService.getAllEvent();
    }

    @PostMapping
    public Event addEvent(@RequestBody Event event)
    {
        return eventService.addEvent(event);
    }

    @DeleteMapping("/{id}")
    public void deleteEvent(@PathVariable Long id)
    {
        eventService.deleteEvent(id);
    }

    @PutMapping("/{id}")
    public Event updateBook(@PathVariable Long id, @RequestBody Event event)
    {
        return eventService.updateEvent(id, event);
    }
}
