package umg.edu.gt.data_structure.queue.manual;

public class QueueLinked<T> {
    private Node<T> head; // Puntero al primero que saldrá
    private Node<T> tail; // Puntero al último que entró (Clave para el O(1))
    private int size;     // Contador de elementos

    public QueueLinked() {
        this.head = null; // Empieza vacío
        this.tail = null; // Empieza vacío
        this.size = 0;    // Conteo en cero
    }

    public void enqueue(T item) { // MÉTODO O(1): No recorre la lista, va directo al tail
        Node<T> newNode = new Node<>(item); // Fabrico el vagón con el dato T
        
        if (isEmpty()) {
            head = tail = newNode; // Si no hay nadie, el nuevo es el inicio y el fin
        } else {
            tail.setNext(newNode); // El último actual agarra al nuevo (O(1))
            tail = newNode;        // El nuevo pasa a ser el último oficial
        }
        size++; // Sumo al contador
    }

    public T dequeue() { // MÉTODO O(1): Solo mueve el head un paso adelante
        if (isEmpty()) throw new IllegalStateException("Cola vacía"); // Seguridad
        
        T value = head.getData(); // Saco el dato del primero antes de moverlo
        head = head.getNext();    // El head salta al siguiente (O(1))
        
        if (head == null) { 
            tail = null; // Si se vació la fila, limpio el tail
        }
        
        size--; // Resto al contador
        return value; // Devuelvo el dato que saqué
    }

    public T peek() {
        if (isEmpty()) throw new IllegalStateException("Cola vacía"); // Seguridad
        return head.getData(); // Solo miro el dato del head sin mover nada
    }

    public boolean isEmpty() { 
        return size == 0; // Si el tamaño es 0, está vacía
    }

    public int size() { 
        return size; // Devuelve cuántos hay
    }
}