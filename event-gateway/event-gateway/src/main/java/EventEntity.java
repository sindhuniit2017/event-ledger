@Entity
@Data
public class EventEntity {

    @Id
    private String eventId;

    private String accountId;
    private String type;
    private double amount;
    private String currency;
    private String eventTimestamp;
}