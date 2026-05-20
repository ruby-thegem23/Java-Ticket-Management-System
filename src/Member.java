import java.util.HashMap;
import java.util.Collections;
import java.util.Map;

    /**
    * Represent a member with a first name, a last name, and a record of the member’s purchased tickets.
     * Members are comparable by lastName in ascending lexicographic order and then by firstName.
    */
    public class Member implements Comparable<Member> {
    private String firstName;
    private String lastName;
    private Map<String, Integer> having = new HashMap<>();

        /**
         * Create a new Member.
         * @param FirstName the first name of the member
         * @param LastName the last name of the member
         */
    public Member(String FirstName, String LastName) {
        this.firstName = FirstName;
        this.lastName = LastName;
    }

        /**
         * Get the FirstName of the member.
         * @return the FirstName
         */
    public String getFirstName() {
        return firstName;
    }

        /**
         * Get the LastName of the member.
         * @return the LastName
         */
    public String getLastName() {
        return lastName;
    }

        /**
         * Return a read-only view of the holdings tickets map.
         * The map key is the ticket name, and quantity.
         * @return an unmodifiable map of ticketName to quantity
         */
    public Map<String, Integer> getHaving(){
        return Collections.unmodifiableMap(new HashMap<>(having));

    }

        /**
         * Get the total quantity held for a given ticket name.
         * If the ticket does not exist, return zero.
         * @param ticketName the ticket name
         * @return the held quantity for  given ticket, or return zero.
         */
    public int getTotalqty(String ticketName){
        return having.getOrDefault(ticketName, 0);
    }

        /**
         * Get the number of different type of tickets currently held.
         * @return the count of distinct ticket names
         */
    public int getTypesCount(){
        return having.size();
    }

        /**
         * Add the given quantity to the held amount for the ticket name.
         * If qty is negative, this method does nothing and return to menu.
         * @param ticketName the ticket name
         * @param qty the quantity to add
         */
    public void addTicket(String ticketName, int qty) {
        if(qty<=0){
            return;
        }
        int currentQty = having.getOrDefault(ticketName, 0);
        having.put(ticketName, currentQty + qty);
    }

        /**
         * Remove the given quantity from the held amount for the ticket name.
         * If qty is  negative, or more than currently held, return false and back to menu.
         * If the remaining quantity turned to zero, the ticket is removed.
         * @param ticketName the ticket name
         * @param qty the quantity to remove
         * @return return true if the removal succeeded, otherwise return false and back to menu.
         */
    public  boolean removeTicket(String ticketName, int qty) {
        if(ticketName==null || ticketName.isBlank() || qty<=0)
            return false;
        int currentQty = having.getOrDefault(ticketName, 0);
        if(currentQty < qty)
            return false;
        if(currentQty == qty){
            having.remove(ticketName);
        } else{
            having.put(ticketName, currentQty - qty);
        }   return true;

    }

        /**
         * Return a string that describes the member name(firstname and lastname).
         * * @return a string description of the member name
         */
    @Override
    public String toString() {
        return firstName + " " + lastName;
    }

        /**
         * Compare this member to another by last name, then by first name.
         * @param o the other member to compare
         * @return negative, zero, or positive depending on name order
         */
    @Override
    public int compareTo(Member o) {
        int order = lastName.compareTo(o.lastName);
        if (order != 0) {
            return order;
        }
        return firstName.compareTo(o.firstName);
    }
}


