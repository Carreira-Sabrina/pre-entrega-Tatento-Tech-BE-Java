package src.service;

import java.util.Scanner;

//Esta clase se encarga de proveer una instancia de Scanner y de establecer un contrato
//con los métodos básicos que sus clases hijas deben implementar (CREATE, READ, UPDATE, DELETE)
public abstract  class ServicioCRUD<T> {

    //La instancia de Scanner, porque era horrible pasarla como parámetro de un lado a otro desde el Main
    public final Scanner entradaUsuario = new Scanner(System.in);


    //Métodos para leer diferentes tipos de datos por consola

    protected String obtenerTextoPorConsola(String prompt){

        System.out.println(prompt);
        return entradaUsuario.nextLine().trim();

    }

    protected int obtenerEnteroPorConsola(String prompt){
        //No me gusta la idea de tomar un String y castearlo, pero por ahora fingimos demencia y seguimos
        while (true) {
            try {
                System.out.println(prompt);
                String inputUsuario = entradaUsuario.nextLine();
                return Integer.parseInt(inputUsuario);
                
            } catch (NumberFormatException e) {
                System.out.println("❌ Atención: el valor ingresado debe ser un número entero");
            } 
            
        }
    }

    protected double  obtenerDecimalPorConsola(String prompt){
        //No me gusta la idea de tomar un String y castearlo, pero por ahora fingimos demencia y seguimos
        while (true) {
            try {
                System.out.println(prompt);
                String inputUsuario = entradaUsuario.nextLine();
                return Double.parseDouble(inputUsuario);
                
            } catch (NumberFormatException e) {
                System.out.println("❌ Atención: el valor ingresado debe ser un número decimal");
            } 
            
        }
    }

    //Metodo auxiliar para descartar nombres vacios
    protected String obtenerNombreValido(String prompt){

        String nombreActual;

        do { 
                nombreActual = obtenerTextoPorConsola(prompt);
                            
                if (nombreActual.isEmpty()){
                    System.out.println("❌ ¡ El nombre  no puede estar vacío !");
                }
                

            } while (nombreActual.isEmpty());
        
            return nombreActual;
    }


    //Métodos CRUD -Abstractos-
    public abstract void crear();
    public abstract void listar();
    public abstract void actualizar();
    public abstract void eliminar();
    

}
