public class ZumbaSession extends Session {  //zumba is a subclass of session as it implements many features within the session class
    private String DanceStyle;
    private int EnergyLevel;


    //a constructor for the zumbaSessions class which adds the danceStyle and energyLevel to the extended sessions class
    public ZumbaSession(String sessionName, String RequiredFitnessLevel, String Day, String StartTime, int Duration, int SpacesLeft,String DanceStyle, int EnergyLevel) {
        super(sessionName, RequiredFitnessLevel, Day, StartTime, Duration, SpacesLeft);// Calls the constructor of the superclass to set shared attributes
        // Sets the specific attributes of the ZumbaSession class
        this.DanceStyle = DanceStyle;
        this.EnergyLevel = EnergyLevel;
    }


    @Override //used override to change the messages which are shown to the user when they book or cancel their session
    public void book(int SessionID, String participantName) {
        if (getSpacesLeft()>0){ //checks if there are spaces in the session
            addUsername(participantName); //adds username to the list of usernames who booked sessions
            updateSpaces(-1); //if it is the case then it removes 1 space from the session and then gives the user a message
            System.out.println("you have successfully booked the zumba session");
        }else{
            System.out.println("unfortunately, the yoga session is full, apologies for the inconvenience"); //error message for when the yoga session is full
        }
    }

    @Override
    public void cancel(int SessionID, String participantName) { //method to cancel a session
        removeUsername(participantName); //removes the username from the list of usernames who booked the session
        updateSpaces(1); //adds one to the available spaces
        System.out.println("you have successfully cancelled the zumba session"); //output message for when they cancel their session

    }

    @Override
    public void showDetails(){ //showDetails method is overridden so that it can include the dance style and energy level
        super.showDetails();
        System.out.printf("  | Dance style: %s, Energy Level: %d cal\n", DanceStyle, EnergyLevel);
    }
}
