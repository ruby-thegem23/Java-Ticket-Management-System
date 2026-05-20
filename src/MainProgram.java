import java.io.*;
import java.util.*;

/**
 * Control program for managing members and tickets.
 * Data is read from input_data.txt.
 * User can list tickets and members.
 * List of the members can buy tickets(the tickets must be in the list) or cancel tickets.
 */
public class MainProgram {
    /**
     * Program starts here.
     * Expects an input file named "input_data.txt" in the working directory.
     * The file format:
     * Number of members(FirstName LastName).
     * Number of ticket types.
     * Available count.
     * Each ticket price.
     * User can type f,t,m,b,c to meet their requirements.
     */
    public static void main(String[] args) {
        List<Member> members = new SortedLinkedList<>();
        List<Ticket> tickets = new SortedLinkedList<>();
        Scanner sc = new Scanner(System.in);
        try {
            File myfile = new File("input_data.txt");
            Scanner scanner = new Scanner(myfile);

            int numMembers = Integer.parseInt(scanner.nextLine());
            for (int i = 0; i < numMembers; i++) {
                String line = scanner.nextLine();
                String[] parts = line.split(" ");

                if (parts.length == 2) {
                    String firstName = parts[0];
                    String lastName = parts[1];
                    members.add(new Member(firstName, lastName));
                }
            }
            int numTickets = Integer.parseInt(scanner.nextLine());
            for (int i = 0; i < numTickets; i++) {
                String ticketName = scanner.nextLine();
                int availableTickets = Integer.parseInt(scanner.nextLine());
                double ticketPrice = Double.parseDouble(scanner.nextLine());
                tickets.add(new Ticket(ticketName, availableTickets, ticketPrice));
            }
            scanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("Oh no! File not found!");
        }
        boolean done = false;
        while (!done) {
            System.out.print("Please enter LOWERCASE :(f)-Finish, (t)-Tickets, (m)-Members, (b)-Buy, (c)-Cancel: ");
            String option = sc.nextLine();
            switch (option) {
                case "f":
                    System.out.println("Program Finished!");
                    done = true;
                    break;
                case "t":
                    for (Ticket t : tickets) System.out.println(t);
                    break;
                case "m":
                    memberDetails(members, tickets);
                    break;
                case "b":
                     purchase(members, tickets, sc);
                    break;
                case "c":
                     cancel(members, tickets, sc);
                     break;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }

    /**
     * Determine a member by first name and last name.
     * @param members the member list
     * @param firstName the first name to match
     * @param lastName the last name to match
     * @return the matching Member(both FN and LN), or null if not found
     */
    private static Member namecheck(List<Member> members, String firstName, String lastName) {
        for (Member m : members) {
            if (m.getFirstName().equals(firstName) && m.getLastName().equals(lastName)) {
                return m;
            }
        }
        return null;
    }

    /**
     * Input t can show the ticket name, including available tickets and each ticket price.
     * Determine a ticket by name.
     * @param tickets the ticket list
     * @param ticketName the ticket name to match
     * @return the matching Ticket, or null if not found
     */
    private static Ticket ticketscheck(List<Ticket> tickets, String ticketName) {
        for (Ticket t : tickets) {
            if (t.getTicketName().equals(ticketName)) {
                return t;
            }
        }
        return null;
    }

    /**
     * Input m can print each member's details and their ticket holdings with costs(include total cost).
     * If the member doesn't buy any ticket, it will print out: No tickets purchased! inside that member row.
     * @param members the member list
     * @param tickets the ticket list
     */
    private static void memberDetails(List<Member> members, List<Ticket> tickets) {
        for (Member m : members) {
            System.out.println("Member: " + m.getFirstName() + " " + m.getLastName());
            Map<String, Integer> having = m.getHaving();
            double membertotalcost = 0.0;
            if (having.isEmpty()) {
                System.out.println("No tickets purchased!");
            } else {

                for (Map.Entry<String, Integer> entry : having.entrySet()) {
                    String ticketName = entry.getKey();
                    int qty = entry.getValue();
                    double price = 0.0;
                    for (Ticket t : tickets) {
                        if (t.getTicketName().equals(ticketName)) {
                            price = t.getTicketPrice();
                        }
                    }
                    double totaltype = qty * price;
                    membertotalcost = membertotalcost + totaltype;
                    System.out.printf("  %s: %d @ £%.2f each, ticket price spend total:  £%.2f%n", ticketName, qty, price, totaltype);
                }
            }
            System.out.printf("Total: £%.2f%n", membertotalcost);
        }
    }

    /**
     * Handle a purchase request.
     * Validate member, ticket, and quantity. Update holdings and stock.
     * If member type the wrong name and ticket name, will back to menu.
     * If there is not enough ticket to sell, writes a letter to letter.txt.
     * @param members the member list
     * @param tickets the ticket list
     * @param sc the scanner used for console input
     * @return true if the program should finish after purchase, or return false and not update any.
     */
    private static boolean purchase(List<Member> members, List<Ticket> tickets, Scanner sc) {

        System.out.print("Please enter your First name and Last name  : ");
        String Name = sc.nextLine();
        String[] parts = Name.split(" ");

        if (parts.length != 2) {
            System.out.println("Member not found!Please try it again! ");
            System.out.println();
            return false;
        }
        Member m = namecheck(members, parts[0], parts[1]);
        if (m == null) {
            System.out.println("Member not found!Please try it again! ");
            return false;
        }


        System.out.println("Which ticket would you like to purchase?");
        String type = sc.nextLine();
        Ticket t = ticketscheck(tickets, type);
        if (t == null) {
            System.out.println("Ticket not found!Please try it again.");
            return false;
        }
        System.out.println("How many tickets would you like?");
        String num = sc.nextLine();
        int qty;
        try {
            qty = Integer.parseInt(num);
            if (qty <= 0) {
                System.out.println("Please enter a positive integer!(qty need to >0)");
                return false;
            }
        }
        catch (NumberFormatException e){
                System.out.println("Please enter a positive integer!(qty need to >0)");
                return false;
        }
        int differentType = m.getTypesCount();
        int currentQty = m.getTotalqty(t.getTicketName());
        if(differentType >=3 && currentQty ==0) {
            System.out.println("Sorry you can not hold more than 3 types of tickets^^ ");
            return false;
        }
        boolean canbuy = t.sellcheck(qty);
        if(canbuy) {
            m.addTicket(t.getTicketName(), qty);
            System.out.println("Ticket purchased!");
        }else{
            sendLetter(m);
            System.out.println("We have sent you a letter, please have a look");
            return false;
        }
        return false;
    }

    /**
     * Handle a cancel request.
     * Validates member, ticket, and quantity. Updates holdings and stock.
     * If member type the wrong name, ticket name and the qty of tickets that current holdings , will back to menu.
     * @param members the member list
     * @param tickets the ticket list
     * @param sc the scanner used for console input
     * @return false always; the menu loop continues until member press f to finished
     */
    private static boolean cancel(List<Member> members, List<Ticket> tickets, Scanner sc) {
        System.out.print("Please enter your First name and Last name: ");
        String Name = sc.nextLine();
        String[] parts = Name.split(" ");

        if (parts.length != 2) {
            System.out.println("Member not found!Please try it again!");
            System.out.println();
            return false;
        }
        Member m = namecheck(members, parts[0], parts[1]);
        if (m == null) {
            System.out.println("Member not found!Please try it again! ");
            return false;
        }
        System.out.println("Which ticket would you like to cancel?");
        String type = sc.nextLine();
        Ticket t = ticketscheck(tickets, type);
        if (t == null) {
            System.out.println("Ticket not found!Please try it again.");
            return false;
        }
        System.out.println("How many tickets would you return?");
        String numOftik = sc.nextLine();
        int qty;
        try {
            qty = Integer.parseInt(numOftik);
            if (qty <= 0) {
                System.out.println("Please enter a positive integer!(qty need to >0)");
                return false;
            }
        }
            catch (NumberFormatException e){
                System.out.println("Please enter a Number!");
                return false;
            }
        int holdings = m.getTotalqty(t.getTicketName());
            if(holdings <=0) {
                System.out.println("Bro you don't have this ticket! ");
                return false;
            }
            if(holdings < qty) {
                System.out.println("Sorry return unsuccessful, you only have: " + holdings + " " + t.getTicketName());
                return false;
            }
        m.removeTicket(t.getTicketName(), qty);
        t.returncheck(qty);
        System.out.println("Ticket cancelled successfully!");
                return false;
    }


    /**
     * Appends a letter to letter.txt indicating that we don't have enough ticket to sell.
     * @param m the member who tried to buy tickets
     */
    private static void sendLetter(Member m){
        try(PrintWriter out = new PrintWriter(new FileWriter("letters.txt",true))){
            out.println("Dear "+ m.getFirstName() + " "+ m.getLastName());
            out.println("Sorry, we don’t have enough tickets available at the moment.");
            out.println("Please try another ticket.");
            out.println("Thank you for your understanding:)");
        }
        catch (IOException e){
            System.out.println("Boom error writing letter.txt " + e.getMessage());
        }
    }
}