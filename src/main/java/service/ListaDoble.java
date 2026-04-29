package service;

public class ListaDoble {

    private Nodo ini;
    private Nodo fin;

    public ListaDoble() {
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
            nuevo.setAnterior( fin );
            fin.setSiguiente( nuevo );
            fin = nuevo;
        }
    }

    public void insertarAlFrente( Object info ) {
        Nodo nuevo = new Nodo( info );

        if( estaVacia() ) {
            ini = nuevo;
            fin = nuevo;
        } else {
            nuevo.setSiguiente( ini );
            ini.setAnterior( nuevo );
            ini = nuevo;
        }
    }

    public void mostrarFrente() {
        Nodo aux = ini;
        while ( aux != null ) {
            System.out.println(aux.getInfo());
            aux = aux.getSiguiente();
        }
        System.out.println( "null" );
    }

    public void mostrarAtras() {
        Nodo aux = ini;
        while ( aux != null ) {
            System.out.println(aux.getInfo());
            aux = aux.getSiguiente();
        }
        System.out.println( "null" );
    }
}
