public class AirportSystemV1 {
    public static void main(String[]args){
        TicketV1 ticket1 = new TicketV1("Trym", "24019112345",  "Svalbard");
        ticket1.printTicketInfo();

        TicketV1 ticket2 = new TicketV1( "Per",  "01017412345", "Tromsø");
        ticket2.printTicketInfo();

        TicketV1 ticket3 = new TicketV1(  " Faid",  "20030412345", "Marokko");
        ticket3.printTicketInfo();

    }
}
