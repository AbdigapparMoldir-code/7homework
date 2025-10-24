import java.util.ArrayList;
import java.util.List;


interface Mediator {
    void showMessage(User user, String message);
    void addUser(User user);
}


class ChatRoom implements Mediator {
    private List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
        System.out.println(user.getName() + " присоединился к чату");
    }

    public void showMessage(User sender, String message) {
        if (!users.contains(sender)) {
            System.out.println(sender.getName() + " не является участником чата!");
            return;
        }
        for (User u : users) {
            if (u != sender) {
                System.out.println(sender.getName() + " -> " + u.getName() + ": " + message);
            }
        }
    }
}


class User {
    private String name;
    private Mediator mediator;

    public User(String name, Mediator mediator) {
        this.name = name;
        this.mediator = mediator;
    }

    public String getName() {
        return name;
    }

    public void send(String message) {
        mediator.showMessage(this, message);
    }
}


public class MediatorPattern{
    public static void main(String[] args) {
        ChatRoom chat = new ChatRoom();

        User u1 = new User("Ереке", chat);
        User u2 = new User("Айгерим", chat);
        User u3 = new User("Нуржан", chat);

        chat.addUser(u1);
        chat.addUser(u2);
        chat.addUser(u3);

        System.out.println("\n Сообщения ");
        u1.send("Сәлем, бәріңізге!");
        u2.send("Сәлем, Ереке!");
        u3.send("Қалың қалай?");
    }
}
