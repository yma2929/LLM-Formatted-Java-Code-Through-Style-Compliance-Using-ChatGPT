import java.util.ArrayList;

public class Stack<T> {
  private ArrayList<T> items = new ArrayList<T>();

  public void push(T item) {
    items.add(item);
  }

  public T pop() {
    if (items.isEmpty()) {
      throw new IllegalStateException("empty");
    }
    return items.remove(items.size() - 1);
  }

  public boolean isEmpty() {
    return items.isEmpty();
  }

  public int size() {
    return items.size();
  }
}