import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    @PostMapping
    public EventEntity create(@RequestBody EventRequest request,
                              @RequestHeader(value = "X-Trace-Id", required = false) String traceId) {
        return service.process(request, traceId);
    }

    @GetMapping
    public List<EventEntity> getByAccount(@RequestParam String accountId) {
        return service.getEvents(accountId);
    }
}