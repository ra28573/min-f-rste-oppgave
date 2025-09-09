public class AirportSystemV2 {
    public static void main(String[] args) {
        TicketV2 ticket1 = new TicketV2("Trym", "24019112345", "Svalbard");
        ticket1.printTicketInfo();

        ticket1.setPassengerInfo("Kristian", "01019412345");
        ticket1.printTicketInfo();

        String destination = ticket1.getDestiantion();


    }


}

