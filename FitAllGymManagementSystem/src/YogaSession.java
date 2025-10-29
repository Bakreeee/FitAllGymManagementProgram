public class YogaSession extends Session { //a subclass of session which implements many features of the sessions class and created 2 instance variables
    private String YogaStyle;
    private int MeditationTime;

    public YogaSession(String sessionName, String RequiredFitnessLevel, String Day, String StartTime, int Duration, int SpacesLeft, String YogaStyle, int MeditationTime) { //setters for the yoga session class
        super(sessionName, RequiredFitnessLevel, Day, StartTime, Duration, SpacesLeft);   // Calls the constructor of the superclass to set shared attributes
        // Sets the specific attributes of the YogaSession class
        this.YogaStyle=YogaStyle;
        this.MeditationTime=MeditationTime;

    }

//getter's for the instance variables
    public String getYogaStyle(){
        return YogaStyle;
    }
    public int getMeditationTime(){
        return MeditationTime;
    }


    @Override //overridden the book method to display a unique message for yoga bookings
    public void book(int SessionID, String participantName) {
        if (getSpacesLeft()>0){
            addUsername(participantName); //adds username to the list of usernames who booked sessions
            updateSpaces(-1);
            System.out.println("you have successfully booked the yoga session");
        }else{
            System.out.println("unfortunatly, the yoga session is full, apologies for the inconvenience");
        }
    }

    @Override //overridden to add unique message
    public void cancel(int SessionID, String participantName) { //overridden the cancel method in order to add a unique message for the yoga booking cancellations
        removeUsername(participantName); //removes the username from the list of usernames who booked the session
        updateSpaces(1);
        System.out.println("you have successfully cancelled the yoga session");

    }

    @Override
    public void showDetails(){ //overridden the showDetails method in order to add the yoga styles and the meditation time to the table
        super.showDetails();
        System.out.printf("  | yoga style: %s, Meditation Time %d Mins\n", YogaStyle, MeditationTime);
    }
}
