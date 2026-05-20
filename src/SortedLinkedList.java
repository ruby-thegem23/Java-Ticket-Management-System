import java.util.LinkedList;
    /**
     * A generic sorted linked list that maintains elements in ascending lexicographic order.
     * Tickets are sorted in the ascending (lexicographic) order of names of Tickets.
     * Members are sorted in the ascending (lexicographic) order of their surnames.
     */
public class SortedLinkedList<E extends Comparable<E>> extends LinkedList<E> {
    /**
     * Adds a new element to the linked list in the correct order.
     * If the list is empty, the element is added at the start.
     * Otherwise,if the new element is greater than every existing element in the list, it is added to the end.
     *
     * @param e the element to add
     * @return true if the element was added successfully
     */
    @Override
    public boolean add(E e) {
        if (isEmpty()) {
            return super.add(e);
        }
        for(int i=0 ; i<this.size() ; i++){
            //compare
            E current = this.get(i);
            if(e.compareTo(current) <= 0){
                super.add(i,e);
                return true;
            }
        }
        return super.add(e);
    }
    }
