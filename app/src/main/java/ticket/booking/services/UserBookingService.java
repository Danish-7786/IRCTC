package ticket.booking.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ticket.booking.entities.User;
import ticket.booking.utils.UserServiceUtil;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class UserBookingService
{
    private User user;

    private List<User> userList;
    private static final String USERS_PATH = "../localDB/users.json";

    private ObjectMapper objectMapper = new ObjectMapper();
    public UserBookingService(User user) throws IOException {
        this.user = user;
        File users = new File(USERS_PATH);
        userList = objectMapper.readValue(users, new TypeReference<List<User>>() {});
    }

    public boolean isLogin(){
        // Optional<T> is a container that may or may not contain a non-null value.
        // Its primary purpose is to help developers avoid NullPointerException errors
        // by forcing them to explicitly handle cases where a value might be absent, rather than returning or using null.
        Optional<User> foundUser =
                userList
                .stream()
                .filter(user1 -> user1.getName().equals(user.getName()) && UserServiceUtil.checkPassword(user1.getPassword(), user.getHashedPassoword()))
                .findFirst();

        return foundUser.isPresent();
    }

    public boolean signup(){
        try{
            userList.add(this.user);
            saveUserToFile();
            return Boolean.TRUE;

        }
        catch (IOException err){
               return Boolean.FALSE;
        }
    }

    private void saveUserToFile() throws IOException {
        // fetching the file
        File userFile = new File(USERS_PATH);

        // writing the new updated list after signup to the file
        objectMapper.writeValue(userFile,userList);

        // JSON --> Object(User) --> Deserialize
        // Object(User) --> JSON --> Serialize
    }

    public void fetchBooking(){
        user.printTicket();

    }

    public boolean cancelBooking(String ticketId) {


    }
}
