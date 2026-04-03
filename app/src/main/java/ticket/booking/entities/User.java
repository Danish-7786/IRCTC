package ticket.booking.entities;
import java.util.List;
public class User
{
    private String name;
    private String userId;
    private String password;
    private  String hashedPassoword;
    private  List<Ticket> ticketsBooked;

    public String getName() {
        return name;
    }

    public User(String name,String userId, String password, String hashedPassoword, List<Ticket> ticketsBooked) {
        this.name = name;
        this.userId = userId;
        this.password = password;
        this.hashedPassoword = hashedPassoword;
        this.ticketsBooked = ticketsBooked;
    }
    public User(){};
    public void printTicket(){
        for (int i = 0; i < ticketsBooked.size(); i++) {
            System.out.println(ticketsBooked.get(i).getTicketInfo());

        }
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getHashedPassoword() {
        return hashedPassoword;
    }

    public void setHashedPassoword(String hashedPassoword) {
        this.hashedPassoword = hashedPassoword;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public List<Ticket> getTicketsBooked() {
        return ticketsBooked;
    }

    public void setTicketsBooked(List<Ticket> ticketsBooked) {
        this.ticketsBooked = ticketsBooked;
    }

    public void setName(String name) {
        this.name = name;
    }
}
