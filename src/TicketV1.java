public class TicketV1 {
    String name;
    String personNr;
    String destination;

    public TicketV1 (String name, String personNr, String destination) {
        this.name= name;
        this.personNr= personNr;
        this.destination= destination;
    }


    public void printTicketInfo() {
        System.out.println("\nBillett informasjon ");
        System.out.println("Name: " + this.name);
        System.out.println("PersonNr: " + this.personNr);
        System.out.println("Destination: " + this.destination);
    }



}
