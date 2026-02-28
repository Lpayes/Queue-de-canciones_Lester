package umg.edu.gt.data_structure.queue.manual;

public class Node<T> {
    private T data;        // La carga: aquí se guarda el objeto real (ej. una Song)
    private Node<T> next;  // El enlace: es el puntero que apunta al siguiente nodo

    public Node(T data) { // Constructor: se activa al hacer "new Node"
        this.data = data;  // Guardo el dato que me mandaron en mi variable privada
        this.next = null;  // Al nacer, el nodo no conoce a nadie que vaya después
    }

    public T getData() {   // Getter: sirve para que la Cola pueda leer la información
    	return data;       // Entrego el contenido del nodo (la canción o el dato)
    	}
        
    public Node<T> getNext() { // Getter: sirve para saber quién es el siguiente en la fila
    	return next;           // Entrego la dirección del siguiente nodo
    	}

    public void setNext(Node<T> next) { // Setter: es el "brazo" para conectar la fila
    	this.next = next;               // Engancho este nodo con el que viene atrás
    	}
}