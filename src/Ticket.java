    /**
    * Represent a type of ticket, number of available tickets, and price.
    * Each ticket can be sold or returned.
    * Tickets are compared by their names.
    */
public class Ticket implements Comparable<Ticket> {
    private String ticketName;
    private int availableTickets;
    private double ticketPrice;

    /**
     * Create a new Ticket Object.
     * @param ticketName the name of the ticket(String)
     * @param availableTickets the number of tickets available(Integer)
     * @param ticketPrice the price of one ticket(Double)
     */
public Ticket(String ticketName, int availableTickets, double ticketPrice){
    this.ticketName = ticketName;
    this.availableTickets = availableTickets;
    this.ticketPrice = ticketPrice;
}
        /**
         * Get the name of the ticket.
         * @return the ticket name
         */
public String getTicketName(){
    return ticketName;
}

        /**
         * Get the number of tickets currently available.
         * @return the number of available tickets
         */
public int getAvailableTickets(){
    return availableTickets;
}

        /**
         * Get the price of the ticket.
         * @return the ticket of price
         */
public double getTicketPrice(){
    return ticketPrice;
}

        /**
         * Check if the ticket can be sold with the given quantity.
         * If the quantity is valid and available, it reduces the stock.
         * @param qty the number of tickets to sell
         * @return true if the sale is successful; false is failed
         */
public boolean sellcheck(int qty){
    if(qty<= 0)
    return false;
    if(qty> availableTickets)
    return false;
    availableTickets = availableTickets - qty;
    return true;
    }

        /**
         * Return tickets to the available stock.
         * @param qty the number of tickets to return
         */
public void returncheck(int qty){
    if(qty>0){
        this.availableTickets = this.availableTickets + qty;
    }
}

        /**
         * Return a string that describes the ticket(name,available quantity, and price).
         * @return a string description of the ticket
         */
@Override
public String toString(){
    return ticketName + ": " + availableTickets + " tickets available @ £" + ticketPrice;
}

        /**
         * Compares two Ticket objects by their names in lexicographic order.
         * @param o other Ticket to compare
         * @return negative, zero, or positive depending on name order
         */
@Override
public int compareTo(Ticket o){
    return this.ticketName.compareTo(o.ticketName);
}

}
