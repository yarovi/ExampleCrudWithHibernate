package org.yasmani.io;

import org.yasmani.io.servicio.ProductoServicio;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );

        ProductoServicio productoServicio = new ProductoServicio();
        productoServicio.iniciarServicio();
    }
}
