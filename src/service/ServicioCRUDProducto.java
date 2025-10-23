package src.service;

import java.util.ArrayList;
import src.excepciones.IdNoEncontradoException;
import src.model.Categoria;
import src.model.Producto;

public class ServicioCRUDProducto extends ServicioCRUD<Producto> {

    private final ArrayList<Categoria> listaCategorias;
    private final ArrayList<Producto> listaProductos;

    //Constructor
    public ServicioCRUDProducto(ArrayList<Categoria> listaCategorias, ArrayList<Producto> listaProductos) {
        this.listaCategorias = listaCategorias;
        this.listaProductos = listaProductos;
    }

    // =================== MÉTODOS A IMPLEMENTAR DE LA SUPERCLASE ===========================

    @Override
    public void actualizar() {
        //No se puede actualizar una lista vacia
        if(listaProductos.isEmpty()){
            System.out.println("No existen productos para actualizar");
            return;
        }
        //Por cortesía, listar los productos
        listar();
        int idAActualizar;
        Producto productoAActualizar = null;

        //Hay que garantizar que el id exista !
        do {
            idAActualizar = obtenerEnteroPorConsola("Por favor ingrese el id del producto a actualizar");
            productoAActualizar = obtenerProductoPorId(idAActualizar);

            if(productoAActualizar == null){
                System.out.println("No se ha encontrado un producto con el id " + idAActualizar);
            }

        } while (productoAActualizar == null);
        
        //Ahora hay un objeto válido para actualizar, hay que capturar los nuevos datos
        String nuevoNombre;
        double nuevoPrecio;
        Categoria nuevaCategoria = null;

        //Preguntar que se quiere actualizar 
        String decision = obtenerTextoPorConsola("¿Desea actualizar el nombre del producto? Pulse SI o NO");
        switch (decision.trim().toUpperCase()) {
            case "SI":
                //Hay que actualizar el nombre
                nuevoNombre = obtenerNombreValido("Ingrese un nuevo nombre para el producto");
                productoAActualizar.setNombre(nuevoNombre);
                break;
            case "NO":
                //No hay que cambiar nada
                System.out.println("El producto continuará con el nombre " + productoAActualizar.getNombre());
                break;
            default:
                System.out.println("Opción no válida");
                break;
        }

        //Resetar decision
        decision = obtenerTextoPorConsola("¿Desea actualizar el precio del producto? Pulse SI o NO");
        switch (decision.trim().toUpperCase()) {
            case "SI":
                //Hay que actualizar el nombre
                nuevoPrecio = obtenerDecimalPorConsola("Ingrese un nuevo precio para el producto");
                productoAActualizar.setPrecio(nuevoPrecio);
                break;
            case "NO":
                //No hay que cambiar nada
                System.out.println("El producto continuará con el precio " + productoAActualizar.getPrecio());
                break;
            default:
                System.out.println("Opción no válida");
                break;
        }
        //Resetear decicion, ahora se pregunta por el cambio de categoría
        decision = obtenerTextoPorConsola("¿Desea actualizar la categoría del producto? Pulse SI o NO");
        switch (decision.trim().toUpperCase()) {
            case "SI":
                //Por cortesía, listar las categorías disponibles
                System.out.println("Se mostrarán las categorías disponibles");
                listarCategorias();
                //Pedir el id de categoría, vigilar que sea valida (JESUS ASÍSTEME 🦜🦜🦜)
                int idNuevaCategoria = -1;

                do {
                    idNuevaCategoria = obtenerEnteroPorConsola("Ingrese el id de la nueva categoría del producto");
                    try {
                        nuevaCategoria = obtenerInstanciaCategoria(idNuevaCategoria);
                    } catch (IdNoEncontradoException e) {
                        System.err.println("El id suministrado no es válido");
                    }
                    
                } while (nuevaCategoria == null);
                productoAActualizar.setCategoria(nuevaCategoria);
                System.out.println("El producto ahora tiene la categoria " + nuevaCategoria.getNombre());
                break;

            case "NO":
                System.out.println("El producto continuará con la categoría" + productoAActualizar.getCategoria().getNombre());
                break;

            default:
                System.out.println("Opción no válida");
                break;
        }
    }

    @Override
    public void crear(){
        // Si la lista de categorías está vacía, derivar
        if(listaCategorias.isEmpty()){
            System.out.println("No existen categorías en la lista para elegir.");
            System.out.println("Por favor, crear una categoría primero");
        }

        //Mostrar las categorías disponibles
        System.out.println("A continuación se mostrarán las categorías disponibles");
        listarCategorias();

        //Capturar el nombre del producto
        String nombreProducto = obtenerNombreValido("Por favor, ingrese un nombre para el producto");
        double precio = obtenerDecimalPorConsola("Por favor, ingrese un precio para el producto");

        Categoria instanciaCategoria=null;
        boolean categoriaValida = false;

        while(!categoriaValida){
            int idCategoria = obtenerEnteroPorConsola("Por favor ingresa el id de la categoria");
            try {
                instanciaCategoria = obtenerInstanciaCategoria(idCategoria);
                categoriaValida = true;

            } catch (IdNoEncontradoException e) {
                System.err.println("Id no valido: " + e.getMessage());
                System.out.println("Por favor inténtelo de nuevo");
            }
        }

        //Ya tendria todo para crear el producto?
        Producto nuevoProducto = new Producto(nombreProducto,precio,instanciaCategoria);
        listaProductos.add(nuevoProducto);
        System.out.println("Se ha creado el producto " + nuevoProducto);
    }

    @Override
    public void eliminar() {
        // No se puede eliminar algo de una lista vacía !
        if(listaProductos.isEmpty()){
            System.out.println("No hay productos para eliminar en la lista");
            return;
        }
        //Por cortesía mostar la lista de productos
        System.out.println("Se mostrarán los productos disponibles: ");
        listar();

        //Por favor, evitemos ids invalidos
        int idAEliminar = -1;
        Producto productoAEliminar = null;

        do {
            idAEliminar = obtenerEnteroPorConsola("Por favor, ingrese un id válido del producto a eliminar");
            productoAEliminar = obtenerProductoPorId(idAEliminar);
            if(productoAEliminar == null){
                System.out.println("El id " + idAEliminar + " no es un id de producto válido");
            }

        } while (productoAEliminar == null);

        listaProductos.remove(productoAEliminar);
        System.out.println("Se ha eliminado el producto con el id: " + idAEliminar);
    }

    @Override
    public void listar() {
        if(listaProductos.isEmpty()){
            System.out.println("La lista de productos se encuentra vacía");
        }else{
            System.out.println("Listado de productos disponibles");
            for (Producto producto : listaProductos){
            System.out.println(producto);
            }
        }
    }
    
    // ============================== METODOS AUXILIARES============================================

    public Categoria obtenerInstanciaCategoria(int id) throws IdNoEncontradoException{
        Categoria instanciaCategoria = null;

        for(Categoria categoria : listaCategorias){
            if (categoria.getId() == id){
                instanciaCategoria = categoria;
                break;
            }
        }

        if(instanciaCategoria == null){
            throw new IdNoEncontradoException("No existe una categoría con ese id");
        }

        return instanciaCategoria;
    }


    //Obtener producto por id
    public Producto obtenerProductoPorId(int id){
        Producto productoBuscado = null;
        for(Producto producto : listaProductos){
            if(producto.getId() == id){
                productoBuscado = producto;
                break;
            }
        }
        return  productoBuscado;
    }

    public void listarCategorias(){
        for(Categoria categoria : listaCategorias){
            System.out.println(categoria);
        }
    }


    //Método para mostar el menú de la clase
    public void mostrarMenu(){
        System.out.println("\n");
        System.out.println("*-*-*-*-* GESTIÓN DE PRODUCTOS *-*-*-*-*");
        System.out.println("=========================================");
        System.out.println("Por favor, elija una opción: ");
        System.out.println("Pulse 1 para LISTAR PRODUCTOS");
        System.out.println("Pulse 2 para CREAR PRODUCTOS");
        System.out.println("Pulse 3 para MODIFICAR UN PRODUCTOS");
        System.out.println("Pulse 4 para ELIMINAR UN PRODUCTO");
        System.out.println("Pulse 9 para REGRESAR AL MENÚ PRINCIPAL");
        System.out.println("Pulse 0 para SALIR DEL PROGRAMA");
        System.out.println("\n");
    }

    public void gestionarProductos(){
        //Loop del menu

        int opcionSubmenu;

        do {
            mostrarMenu();
            opcionSubmenu = obtenerEnteroPorConsola("Por favor, elija una opcion: ");

            switch (opcionSubmenu) {
                case 1:
                    listar();
                    break;
                
                case 2:

                    crear();
                    break;

                case 3:
                    actualizar();
                    break;

                case 4:
                    eliminar();
                    break;
                
                case 9:
                    //Volver al menú principal
                    System.out.println("Volviendo al menú principal");
                    break;
                
                case 0:
                //Salir
                    System.out.println(" ¡ Hasta pronto ! 👋🏻");
                    break;
            
                default:
                    System.out.println("Opción no válida");
                    break;
            }

            
        } while (opcionSubmenu !=0 && opcionSubmenu !=9);
    } 
    
}//end of class
