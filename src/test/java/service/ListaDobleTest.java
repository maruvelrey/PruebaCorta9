package service;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class ListaDobleTest {

    private ListaDoble lista;

    @Before
    public void setUp() {
        lista = new ListaDoble();
    }

    @Test
    public void testEstaVacia() {
        assertTrue(lista.estaVacia());

        lista.insertarAlFinal(10);

        assertFalse(lista.estaVacia());
    }

    @Test
    public void testInsertarAlFinalNoFalla() {
        lista.insertarAlFinal(10);
        lista.insertarAlFinal(20);

        assertFalse(lista.estaVacia());
    }

    @Test
    public void testInsertarAlFrenteNoFalla() {
        lista.insertarAlFrente(10);
        lista.insertarAlFrente(20);

        assertFalse(lista.estaVacia());
    }

    @Test
    public void testMostrarFrenteNoFalla() {
        lista.insertarAlFinal(10);
        lista.insertarAlFinal(20);

        lista.mostrarFrente();

        assertTrue(true);
    }

    @Test
    public void testMostrarAtrasNoFalla() {
        lista.insertarAlFinal(10);
        lista.insertarAlFinal(20);

        lista.mostrarAtras();

        assertTrue(true);
    }
}