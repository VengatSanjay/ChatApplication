package Main;

import dao.MessageDAO;
import dao.UserDAO;
import java.util.Scanner;

public class ChatAppMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserDAO userDAO = new UserDAO();
        MessageDAO messageDAO = new MessageDAO();

        int choice;
        int loggedInUser = -1;

        do {
            System.out.println("\n1. Register\n2. Login\n3. Exit");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Username: ");
                    String u = sc.next();
                    System.out.print("Password: ");
                    String p = sc.next();
                    System.out.println(userDAO.register(u, p) ? "Registered!" : "Failed!");
                    break;

                case 2:
                    System.out.print("Username: ");
                    u = sc.next();
                    System.out.print("Password: ");
                    p = sc.next();
                    loggedInUser = userDAO.login(u, p);

                    if (loggedInUser != -1) {
                        System.out.println("Login Successful!");
                        chatMenu(sc, messageDAO, userDAO, loggedInUser);
                    } else {
                        System.out.println("Invalid Credentials!");
                    }
                    break;
            }

        } while (choice != 3);
    }

    private static void chatMenu(Scanner sc, MessageDAO msgDAO, UserDAO userDAO, int userId) {

        int ch;
        do {
            System.out.println("\n1. Send Message\n2. View Chat\n3. Logout");
            ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Receiver ID: ");
                int r = sc.nextInt();
                sc.nextLine();
                System.out.print("Message: ");
                String m = sc.nextLine();
                msgDAO.sendMessage(userId, r, m);
            }
            else if (ch == 2) {
                System.out.print("Chat with User ID: ");
                int r = sc.nextInt();
                msgDAO.viewChat(userId, r);
            }
            else if (ch == 3) {
                userDAO.updateStatus(userId, "OFFLINE");
            }

        } while (ch != 3);
    }
}

