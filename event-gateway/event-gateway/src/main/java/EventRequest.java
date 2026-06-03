import lombok.Data;

@Data
public class EventRequest {
    private String eventId;
    private String accountId;
    private String type;
    private double amount;
    private String currency;
    private String eventTimestamp;
}