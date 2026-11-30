public class LinkedListNode<T> {
  T value;
  LinkedListNode<T> next;

  LinkedListNode(T value) {
    this.value = value;
  }

  public void append(T v) {
    LinkedListNode<T> n = new LinkedListNode<T>(v);
    LinkedListNode<T> cur = this;

    while (cur.next != null) {
      cur = cur.next;
    }

    cur.next = n;
  }

  public int length() {
    int c = 0;
    LinkedListNode<T> cur = this;

    while (cur != null) {
      c++;
      cur = cur.next;
    }

    return c;
  }
}
