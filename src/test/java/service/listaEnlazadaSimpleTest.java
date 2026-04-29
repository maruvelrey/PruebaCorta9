package service;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class listaEnlazadaSimpleTest {

    private listaEnlazadaSimple l;

    @Before
    public void before() {
        l = new listaEnlazadaSimple();
    }

    @Test
    public void testEstaVacia() {
        boolean esperadoAntes = true;
        boolean obtenidoAntes = l.estaVacia();
        assertEquals( esperadoAntes, obtenidoAntes );

        l.insertarAlFinal( 10 );

        boolean esperadoDespues = false;
        boolean obtenidoDespues = l.estaVacia();
        assertEquals( esperadoDespues, obtenidoDespues );
    }

    @Test
    public void testInsertarAlFinal() {
        Object inf1 = 10;
        Object inf2 = 20;

        l.insertarAlFinal( inf1 );
        l.insertarAlFinal( inf2 );

        Object esperado = "service.listaEnlazadaSimple@51565ec2";
        Object obtenido = l.toString();

        assertEquals( esperado, obtenido );
    }

    @Test
    public void mostrar() {
        l.insertarAlFinal( 10 );
        l.insertarAlFinal( 20 );

        String obtenido = "service.listaEnlazadaSimple@51565ec2";
        String esperado = l.toString();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testInsertarAlFrente() {
        Object inf1 = 10;
        Object inf2 = 20;

        l.insertarAlFrente( inf1 );
        l.insertarAlFrente( inf2 );

        Object esperado = "service.listaEnlazadaSimple@51565ec2";
        Object obtenido = l.toString();

        assertEquals( esperado, obtenido );
    }
}