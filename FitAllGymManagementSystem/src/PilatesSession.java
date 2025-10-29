public class PilatesSession extends Session { //subclass of Sessions class
    private String EquipmentNeeded; //added 2 instance variables
    private String CoreFocusLevel;

    public PilatesSession(String sessionName, String RequiredFitnessLevel, String Day, String StartTime, int Duration, int SpacesLeft, String EquipmentNeeded, String CoreFocusLevel) {
        super(sessionName, RequiredFitnessLevel, Day, StartTime, Duration, SpacesLeft);        // Calls the constructor of the superclass to set shared attributes
        // Sets the specific attributes of the ZumbaSession class

        this.EquipmentNeeded = EquipmentNeeded;
        this.CoreFocusLevel = CoreFocusLevel;
    }

    //the getters for equipment needed and core focus level
    public String getEquipmentNeeded() {
        return EquipmentNeeded;
    }
    public String getCoreFocusLevel() {
        return CoreFocusLevel;
    }


    @Override //overridden the book method to include a unique message for people who book the pilates session
    public void book(int SessionID, String participantName) {
        if (getSpacesLeft()>0){
            addUsername(participantName); //adds username to the list of usernames which booked sessions
            updateSpaces(-1);
            System.out.println("you have successfully booked the pilates session");
        }else{
            System.out.println("unfortunately, the yoga session is full, apologies for the inconvenience");
        }
    }

    @Override //overridden the cancel method to include a unique message for people who cancel the pilates session
    public void cancel(int SessionID, String participantName) {
        removeUsername(participantName); //removes the username from the list of usernames who booked the session
        updateSpaces(-1);
        System.out.println("you have successfully cancelled the pilates session");

    }

    @Override //overridden the showDetails method in order to Embed the equipment needed and the core focus level onto the table
    public void showDetails(){
        super.showDetails();
        System.out.printf("  | Equipment needed: %s, Core Focus Level: %s%n \n",EquipmentNeeded,CoreFocusLevel);
    }
}