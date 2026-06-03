@Service
public class AccountServiceClient {

    @Value("${account.service.url}")
    private String baseUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public void applyTransaction(EventRequest request, String traceId) {

        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Trace-Id", traceId);

        HttpEntity<EventRequest> entity =
                new HttpEntity<>(request, headers);

        restTemplate.postForEntity(
                baseUrl + "/accounts/" + request.getAccountId() + "/transactions",
                entity,
                String.class
        );
    }
}