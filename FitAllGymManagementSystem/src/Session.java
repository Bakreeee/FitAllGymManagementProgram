import java.util.ArrayList; //imported array lists to create an arraylist to show the details of the classes
import java.util.List;

public abstract class Session implements Bookable { //created an abstract class which implements the methods book and cancel from the bookable interface
    //access modifiers
    private static int idCounter = 1; // Static counter to increment IDs, starts at 1 then increments by one
    private List<String> usernames = new ArrayList<>(); // Use a dynamic list for usernames
    private String username; //username variable to store the name of the user
    private int SessionID;
    private String SessionName;
    private String RequiredFitnessLevel;
    private String Day;
    private String StartTime;
    private int Duration;
    private int SpacesLeft;
    


    //constructor's
    public Session(String sessionName, String RequiredFitnessLevel, String Day, String StartTime, int Duration, int SpacesLeft) {
        this.SessionID = idCounter++;
        this.SessionName = sessionName;
        this.RequiredFitnessLevel = RequiredFitnessLevel;
        this.Day = Day;
        this.StartTime = StartTime;
        this.Duration = Duration;
        this.SpacesLeft = SpacesLeft;
    }
    public void setUsername(String username) {
        this.username = username;
    }  //set userame object outside of the sessions constructor as it is not something that directly links

    //getters

    public int getSessionID() {
        return SessionID;
    }

    public String getSessionName() {
        return SessionName;
    }

    public String getRequiredFitnessLevel() {
        return RequiredFitnessLevel;
    }

    public String getDay() {
        return Day;
    }

    public String getStartTime() {
        return StartTime;
    }

    public int getDuration() {
        return Duration;
    }

    public int getSpacesLeft() {
        return SpacesLeft;
    }
    public List<String> getUsernames() {
        return usernames;
    }
    public boolean addUsername(String username) {  //a boolean to check and add the username to the list of booked users
        if (!usernames.contains(username)) {
            usernames.add(username);
            return true; // User successfully added to the session
        }
        return false; // if it cant be done
    }

    public void removeUsername(String username) { //a method to remove the username from the list of user booked sessions
        if (usernames.remove(username)) { // Remove username if it exists
            System.out.println("User removed successfully.");
        } else {
            System.out.println("User not found in this session.");
        }
    }

    public boolean hasUsername(String username) {
        return usernames.contains(username); // Check if the user is booked
    }

   
     
    


    public void updateSpaces(int change) {  //update spaces method which updates the number of available spaces when a user books
        SpacesLeft +=change;
    } //method to update the avalaible spaces on the array of sessions



    public void showDetails() {  //this method prints out the data for the table
        //printing the table
        System.out.printf("%-10d | %-12s | %-13s | %-10s | %-10s | %-15d | %-15d", SessionID, SessionName, RequiredFitnessLevel, Day, StartTime, Duration, SpacesLeft);
    }

    public static void showDet(ArrayList<Session> sessions) { //method to show the static headers and overall design within the table
        System.out.printf("%-10s | %-10s | %-10s | %-10s | %-10s | %-15s | %-15s | %s%n", "Session ID", "Session Name", "fitness Level", "Day", "Start Time", "Duration (mins)", "Available Spaces", "Additional information");
        System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------");

        for (Session session : sessions) { //a for loop which prints out each of the session  if the array of sessions is not empty
            if (session != null) {
                session.showDetails();
            }
        }

    }

    public static void showUserBookedSessions(String username) { //method to present a diffrent array for when the user wants to see their lists of sessions they have booked
        boolean found = false;

        //the headders for the table which would print out the users booked sesions

        System.out.printf("%-10s | %-15s | %-15s | %-10s | %-10s%n","Session ID", "Session Name", "Fitness Level", "Day", "Start Time");
                System.out.println("--------------------------------------------------------------------------------");
            for (Session session : FitAll.userBookedSession) {
                if (session.hasUsername(username)) { // Only show sessions where the user is booked
                    found = true;
                    System.out.printf("%-10d | %-15s | %-15s | %-10s | %-10s%n",
                        session.getSessionID(), session.getSessionName(), session.getRequiredFitnessLevel(),
                        session.getDay(), session.getStartTime());

                        break;
                }
            }
                    
                }
            }