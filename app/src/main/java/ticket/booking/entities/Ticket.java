package ticket.booking.entities;
import java.util.Date;
public class Ticket {
    private String tickedId;
    private String userId;
    private String source;
    private String destination;
    private String dateofTravel;
    private Train train;

    public Ticket(String tickedId, String userId, String source, String destination, String dateofTravel, Train train) {
        this.tickedId = tickedId;
        this.userId = userId;
        this.source = source;
        this.destination = destination;
        this.dateofTravel = dateofTravel;
        this.train = train;
    }
public Ticket(){};

    public  String getTicketInfo(){
        return String.format("This ticket belongs to %s with TicketId %s, journey starts from: %s to : %s ",userId,tickedId,source,destination );
    }
    public String getTickedId() {
        return tickedId;
    }

    public void setTickedId(String tickedId) {
        this.tickedId = tickedId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDateofTravel() {
        return dateofTravel;
    }

    public void setDateofTravel(String dateofTravel) {
        this.dateofTravel = dateofTravel;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }
}
