package service;

public class listaEnlazadaSimple {

    private Nodo ini;
    private Nodo fin;

    public listaEnlazadaSimple() {
        this.ini = null;
        this.fin = null;
    }

    public boolean estaVacia() { return ini == null; }

    public void insertarAlFinal( Object inf ) {
        Nodo nuevo = new Nodo( inf );

        if( estaVacia() ) {
            ini = nuevo;
            fin = nuevo;
        } else {
            fin.setSiguiente( nuevo );
            fin = nuevo;
        }
    }

    public void insertarAlFrente( Object inf ) {
        Nodo nuevo = new Nodo( inf );

        if( estaVacia() ) {
            ini = nuevo;
            fin = nuevo;
        } else {
            nuevo.setSiguiente( ini );
            ini = nuevo;
        }
    }

    public void mostrar() {
        Nodo aux = ini;
        while ( aux != null ) {
            System.out.println(aux.getInfo());
            aux = aux.getSiguiente();
        }
        System.out.println( "null" );
    }

}
