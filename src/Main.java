package src;

import java.util.ArrayList;
import src.model.Categoria;
import src.model.Producto;
import src.service.ServicioCRUDCategoria;
import src.service.ServicioCRUDProducto;

public class Main {
    
    public static void main(String[] args) {
        
        //Se crean las listas de categorías y productos

        final ArrayList<Categoria> listaCategorias = new ArrayList<>();
        final ArrayList<Producto> listaProductos = new ArrayList<>();

        //Se agregan algunas categorías

        listaCategorias.add(new Categoria("Alimentos"));
        listaCategorias.add(new Categoria("Limpieza"));
        listaCategorias.add(new Categoria("Electro"));

        //Se instancian las clases de Servicio y se usan como inyección de dependencias

        final ServicioCRUDCategoria servicioCRUDCategoria = new ServicioCRUDCategoria(listaCategorias);
        final ServicioCRUDProducto servicioCRUDProducto = new ServicioCRUDProducto(listaCategorias, listaProductos);


        //Se crea la variable que guardará el input donde se eligen opciones menú
        int opcionMenu;

        //Loop del menú
        do { 
            //Dibujar el menú
            dibujarMenuPrincipal();
            //Recibir input usuario
            String ingreso = servicioCRUDCategoria.entradaUsuario.nextLine();

            //Try-catch para validar que lo que se reciba sea un numero

            try {
                opcionMenu = Integer.parseInt(ingreso);
                //Y LA VALIDACION DE VACIO ETC 🤯🤯🤯🤯❓❓❓❓
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingresa un número entero");
                opcionMenu = -1;
            }

            //Switch opciones
            switch (opcionMenu) {
                case 1:
                    //ACCEDER AL SUBMENU CATEGORIAS
                    //GESTION DEL SUBMENÚ
                    servicioCRUDCategoria.gestionarCategorias();
                    break;

                case 2:
                    //ACCEDER AL SUBMENU PRODUCTOS
                    //GESTION DEL SUBMENÚ
                    servicioCRUDProducto.gestionarProductos();
                    break;

                case 0:
                    //SALIR
                    System.out.println("¡ Hasta pronto !");
                    break;

                default:
                    System.out.println("Opción no válida.");
                    break;
            }


            
        }while (opcionMenu != 0);        
    }


    public static void dibujarMenuPrincipal(){
        System.out.println("\n");
        System.out.println("========== BIENVENIDO AL SISTEMA DE GESTIÓN TALENTO TECH ==========");
        System.out.println("===================================================================");
        System.out.println("Por favor, elija una opción: ");
        System.out.println("Pulse 1 para gestionar CATEGORIAS");
        System.out.println("Pulse 2 para gestionar PRODUCTOS");
        //System.out.println("Pulse 3 para gestionar USUARIOS");
        //System.out.println("Pulse 2 para gestionar PEDIDOS");
        System.out.println("Pulse 0 para SALIR DEL PROGRAMA");
        System.out.println("\n");
    }


}
