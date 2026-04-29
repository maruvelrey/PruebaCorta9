package service;

@lombok.ToString
public class Nodo {
    private Object info;
    private Nodo siguiente;
    private Nodo anterior;

    public Nodo( Object info ) {
        this.info = info;
        this.siguiente = null;
        this.anterior = null;
    }

    //info
    public Object getInfo() { return info; }
    public void setInfo( Object info ) { this.info = info; }

    //Siguiente
    public Nodo getSiguiente() { return siguiente;}
    public void setSiguiente( Nodo siguiente ) { this.siguiente = siguiente; }

    //anterior
    public Nodo getAnterior() { return anterior; }
    public void setAnterior( Nodo anterior ) { this.anterior = anterior; }


}
