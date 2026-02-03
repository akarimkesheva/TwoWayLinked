import java.util.Iterator;
import java.util.ListIterator;

public class TwoWayLinkedList<E> implements MyList<E> {

 
  protected static class Node<E> {
    E element;
    Node<E> next;
    Node<E> previous;

    public Node(E e) {
      element = e;
    }
  }


  protected Node<E> head, tail;
  protected int size = 0;

  
  public TwoWayLinkedList() {
  }

  
  public TwoWayLinkedList(E[] objects) {
    for (E e : objects) {
      add(e);
    }
  }

  
  public E getFirst() {
    if (size == 0) return null;
    return head.element;
  }

  
  public E getLast() {
    if (size == 0) return null;
    return tail.element;
  }

  
  public void addFirst(E e) {
    Node<E> newNode = new Node<>(e);
    newNode.next = head;

    if (head != null)
      head.previous = newNode;

    head = newNode;

    if (tail == null)
      tail = head;

    size++;
  }

  
  public void addLast(E e) {
    Node<E> newNode = new Node<>(e);
    newNode.previous = tail;

    if (tail != null)
      tail.next = newNode;

    tail = newNode;

    if (head == null)
      head = tail;

    size++;
  }

  @Override
  public void add(E e) {
    addLast(e);
  }

  
  @Override
  public void add(int index, E e) {
    if (index == 0) {
      addFirst(e);
    }
    else if (index >= size) {
      addLast(e);
    }
    else {
      Node<E> current = head;
      for (int i = 0; i < index; i++)
        current = current.next;

      Node<E> newNode = new Node<>(e);
      newNode.next = current;
      newNode.previous = current.previous;

      current.previous.next = newNode;
      current.previous = newNode;

      size++;
    }
  }

  
  public E removeFirst() {
    if (size == 0) return null;

    E temp = head.element;
    head = head.next;

    if (head != null)
      head.previous = null;
    else
      tail = null;

    size--;
    return temp;
  }

  
  public E removeLast() {
    if (size == 0) return null;

    E temp = tail.element;
    tail = tail.previous;

    if (tail != null)
      tail.next = null;
    else
      head = null;

    size--;
    return temp;
  }

  
  @Override
  public E remove(int index) {
    if (index < 0 || index >= size) return null;

    if (index == 0) return removeFirst();
    if (index == size - 1) return removeLast();

    Node<E> current = head;
    for (int i = 0; i < index; i++)
      current = current.next;

    current.previous.next = current.next;
    current.next.previous = current.previous;

    size--;
    return current.element;
  }

  
  @Override
  public E get(int index) {
    if (index < 0 || index >= size) return null;

    Node<E> current = head;
    for (int i = 0; i < index; i++)
      current = current.next;

    return current.element;
  }

  
  @Override
  public E set(int index, E e) {
    if (index < 0 || index >= size) return null;

    Node<E> current = head;
    for (int i = 0; i < index; i++)
      current = current.next;

    E old = current.element;
    current.element = e;
    return old;
  }


  @Override
  public boolean contains(Object e) {
    return indexOf(e) >= 0;
  }

  @Override
  public int indexOf(Object e) {
    Node<E> current = head;
    int index = 0;

    while (current != null) {
      if (current.element.equals(e))
        return index;
      current = current.next;
      index++;
    }
    return -1;
  }


  @Override
  public int lastIndexOf(E e) {
    Node<E> current = tail;
    int index = size - 1;

    while (current != null) {
      if (current.element.equals(e))
        return index;
      current = current.previous;
      index--;
    }
    return -1;
  }

  
  @Override
  public void clear() {
    head = tail = null;
    size = 0;
  }

  
  @Override
  public int size() {
    return size;
  }

  
  @Override
  public Iterator<E> iterator() {
    return new TwoWayIterator(0);
  }

 
  public ListIterator<E> listIterator() {
    return new TwoWayIterator(0);
  }

  
  public ListIterator<E> listIterator(int index) {
    return new TwoWayIterator(index);
  }

 
  private class TwoWayIterator implements ListIterator<E> {
    private Node<E> current;
    private int cursor;

    public TwoWayIterator(int index) {
      cursor = index;
      current = head;
      for (int i = 0; i < index && current != null; i++)
        current = current.next;
    }

    public boolean hasNext() {
      return cursor < size;
    }

    public E next() {
      E e = current.element;
      current = current.next;
      cursor++;
      return e;
    }

    public boolean hasPrevious() {
      return cursor > 0;
    }

    public E previous() {
      if (current == null)
        current = tail;
      else
        current = current.previous;

      cursor--;
      return current.element;
    }

    public int nextIndex() {
      return cursor;
    }

    public int previousIndex() {
      return cursor - 1;
    }

    public void remove() {
      throw new UnsupportedOperationException();
    }

    public void set(E e) {
      current.element = e;
    }

    public void add(E e) {
      throw new UnsupportedOperationException();
    }
  }
}
