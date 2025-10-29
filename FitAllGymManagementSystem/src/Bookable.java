//an interface for the booking methods

public interface Bookable{
    public void book(int SessionID, String participantName); //user booking method
    public void  cancel(int SessionID, String participantName); //user canceling method
}