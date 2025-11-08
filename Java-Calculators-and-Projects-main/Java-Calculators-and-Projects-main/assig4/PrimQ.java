// The overall logic of the PrimQ<T> interface is the following:
//		Data is logically "added" in the same order that it is "removed".

public interface PrimQ<T>
{

    public boolean addItem(T item);


    public T removeItem();

    // Return true if the PrimQ is full, and false otherwise.  [In your
    // implementation, this method should always return false]
    public boolean full();

    // Return true if the PrimQ is empty, and false otherwise
    public boolean empty();

    public int size();

    // Reset the PrimQ to empty status by reinitializing the variables
    // appropriately
    public void clear();
}