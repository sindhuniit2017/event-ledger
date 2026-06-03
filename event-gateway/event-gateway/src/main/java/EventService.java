@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository repository;
    private final AccountServiceClient client;

    public EventEntity process(EventRequest request, String traceId) {

        if (repository.existsById(request.getEventId())) {
            return repository.findById(request.getEventId()).get();
        }

        EventEntity entity = new EventEntity();
        entity.setEventId(request.getEventId());
        entity.setAccountId(request.getAccountId());
        entity.setAmount(request.getAmount());
        entity.setCurrency(request.getCurrency());
        entity.setType(request.getType());
        entity.setEventTimestamp(request.getEventTimestamp());

        repository.save(entity);

        client.applyTransaction(request, traceId);

        return entity;
    }

    public List<EventEntity> getEvents(String accountId) {
        return repository.findByAccountId(accountId);
    }
}