import java.util.ArrayList;  //imported arraylists to present the arrays
import java.util.Scanner; //imported scanner to allow user inputs

public class FitAll {
    static String red_text = "\u001B[31m"; //created variables to change the color for when the user does something which causes an error
    static String white_text = "\u001B[0m"; //this variable changes the color back to white 

    static FitAll f = new FitAll(); //arrayList to store sessions in an array
    static ArrayList<Session> sessions = new ArrayList<Session>(); //creating the new arraylist for sessions
    static ArrayList<Session> userBookedSession = new ArrayList<Session>(); //a separate arraylist to save the sessions the user has booked
    static ArrayList<Session> classSessions = new ArrayList<Session>();
    //scanner to give user many options within the program
    static Scanner sc = new Scanner(System.in);


    public static void bookSession(){ //method to book a session
        System.out.print("Enter the participants name: "); //user books a session by inputting their name and the session ID of the session they would like to book
        String username = sc.nextLine();
        if (username.isEmpty()) {
            System.out.println(red_text + "Error: Participant name cannot be empty\n" + white_text); //use of error handling for when the user does not enter a name
            return;
        }
        
        System.out.print("Enter the session ID: "); //prompt to ask user to enter the session ID
        int sessionIDBooked = -1;
        try {
            sessionIDBooked = Integer.parseInt(sc.nextLine()); //try and catch method to ensure sessionID is valid

        } catch (NumberFormatException e) { //displays error message for when session ID is not valid
            System.err.println(red_text + "Error: Invalid session ID, \n" + white_text);
            return;
        }

        boolean sessionFoundBooked = false;
        boolean spacesAvailable = false;
        for (Session session : sessions) { //loops through the session to see if the session exists
            if (session.getSessionID() == sessionIDBooked) {
                sessionFoundBooked = true;
                if (session.getSpacesLeft() > 0) {//checks to see if there are spaces left in the session
                    userBookedSession.add(session);
                    session.addUsername(username); // Update username for the session
                    session.book(sessionIDBooked, username); //calls the book method
                    System.out.println("Please ensure that you turn up to your session 15 minutes before the start time."); //a message which reminds the user to get to the session on time which is told alongside the override messages
                } else {
                    System.out.println(red_text + "Error: There are no spaces left in the session." + white_text); //error message for when there is no spaces left
                }
                break;
            }

        }

        if (!sessionFoundBooked) { //if the session is not found this message will be displayed
            System.out.println(red_text + "Error: session not found \n" + white_text);
        }
    }

    public static void cancelSession(){ //method to cancel a session
        System.out.print("Enter the participants name: "); //prompt for the user to enter their name
        String username = sc.nextLine();
        if (username.isEmpty()) {
            System.out.println(red_text + "Error: Participant name cannot be empty\n" + white_text); //use of error handling for when the user does not enter a name
            return;
        }

        boolean foundUser = false; //a boolean which is defaulted to false and will only become true if the session is not empty
        for (Session session : userBookedSession) {
            if (session != null) {
                foundUser = true;
                break;
            }
        }

        if (!foundUser) { //error handling validation to ensure that the user who booked a session exists so that they can cancel their session
            System.out.println(red_text + "Error: the user " + username + " not found \n" + white_text);
            return;
        }

        System.out.print("Enter the session ID to cancel: "); //prompt to get the user to enter the session ID they want to cancel
        int sessionIDCancel = -1;

        try { //a try and catch to ensure that the session ID for the cancel case is valid
            sessionIDCancel = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            System.out.println(red_text + "Error: Invalid session ID, please enter a ID from one in the list \n" + white_text); //error message for when the session ID is not one from the table
        }

        boolean sessionFoundCancel = false;
        for (Session session : userBookedSession) { //a for loop which checks if the sessionID is one that has been booked and then if it is it removes it from the array of booked sessions
            if (session.getSessionID() == sessionIDCancel) {
                userBookedSession.remove(session);
                session.cancel(sessionIDCancel, username);
                sessionFoundCancel = true;
                System.out.println("you will receive an conformation email in your inbox \n");
                break; //when the user cancels they would get a prompt which says they will receive a conformation email (this is only for demonstration purposes and wont actually send the email)

            }
        }

        if (!sessionFoundCancel) { //error message for if session is not found
            System.out.println(red_text + "Error: Session not found. Please try again. \n" + white_text);
        }
    }

    public static void checkBookedSessions() { //method to allow the user to check the sessiosn they have booked
        System.out.print("Enter the participants name: ");
        String username = sc.nextLine();
        if (username.isEmpty()) { //checks to see if the user has entered their name
            System.out.println(red_text + "Error: Participant name cannot be empty\n" + white_text); //use of error handling for when the user does not enter a name
            return;
        }

        // an if statement to check if the booked sessions is empty and a message will return if this is the case
        if (userBookedSession.isEmpty()) {
            System.out.println(red_text + "Error: No booked sessions found for any participants.\n" + white_text);
            return; // Exit the option if there are no booked sessions
        }

        // compares the username for the booked sessions compared to the user inputted one
        boolean hasSessions = false;
        for (Session session : userBookedSession) {
            if (session.hasUsername(username)) { // checks to see if the username matches to the booked session username
                hasSessions = true;
                break;
            }
        }

        // prints out the table and then uses error handling if the user has no booked sessions
        
        if (hasSessions) {
            System.out.println("The booked sessions for " + username + " are:");
            Session.showUserBookedSessions(username); // Pass the username to the method
        } else {
            System.out.println(red_text + "Error: No booked sessions found for " + username + ".\n" + white_text);
        }

        }
    



    public static void closeProgram(){
        System.out.print("Exiting fitAll program, goodbye... "); //a message is sent before the program closes
        sc.close(); //scanner closes
        System.exit(0); //program exits after 0 seconds

    }
    public static void main(String[] args) {  //main class which will ask user for options as well as store sessions in an array as well as giving the user options to show all sessions and book or cancel their sessions




        //hardcoded sessions
        sessions.add(new YogaSession("yoga", "low", "monday", "11:00", 50, 10, "hatha", 10));
        sessions.add(new ZumbaSession("zumba", "low", "friday", "12:00", 90, 20, "salsa", 10));
        sessions.add(new YogaSession("yoga", "medium", "tuesday", "13:00", 50, 30, "mat", 20));
        sessions.add(new ZumbaSession("zumba", "medium", "monday", "12:00", 90, 20, "salsa", 10));
        sessions.add(new YogaSession("yoga", "high", "friday", "11:00", 50, 10, "hatha", 20));
        sessions.add(new PilatesSession("pilates", "high", "thursday", "13:00", 50, 0, "mat", "advanced")); //added session with 0 spaces to allow for software testing of booking validation

        System.out.println("welcome to fitAll"); //header to make the application more user friendly
        System.out.print("\nChoose an option: \n1. Show all current sessions \n2. Book a session \n3. Cancel a session \n4. View booked sessions \n5. Close programs \n"); //options for the user

        while (true) { //a while loop which works by looping the program while it is running
           System.out.println("Chose an option from the menu of options by typing the coresponding number: ");
            int option = -1; //initializes the variable option to -1
            try {
                option = Integer.parseInt(sc.nextLine()); //reads the input from sc.nextLine and will then store the user choice
            } catch (Exception e) {
                System.out.println(red_text+"Error: please chose a valid option "+white_text); // use of error handling for when the user leaves the option blank
                System.out.println("Please try again.");
                continue;
            }
            if (option <1 || option > 5) {
                System.out.println(red_text+"Error: Invalid option, please enter a number from 1 to 5"+white_text); //use of error handling for when the user enters an option outside 1-5
                System.out.println("Please try again.");
                continue;
            }
            switch (option) { //the switch to show the option that the user selects
                case 1: //this is the option to print out the group table
                    System.out.println("Group class timetable: ");
                    Session.showDet(sessions); //gets the array from the sessions
                    break;


                case 2: //option to book a session
                    bookSession();
                    break;
                case 3: //option to canceling session
                    cancelSession();
                    break;

                case 4: //option to check booked sessions
                    checkBookedSessions();
                    break;

                case 5: //closes program
                    closeProgram();
                    return;

                default:
                    System.out.println(red_text + "Error: Invalid option. \n" + white_text); //default error message for when user makes an invalid input
                    break;
            }
        }
    }
}