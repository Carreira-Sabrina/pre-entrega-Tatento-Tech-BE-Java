package src.service;

import java.util.ArrayList;
import src.model.Categoria;
import src.utils.Utilidades;


public class ServicioCRUDCategoria extends ServicioCRUD<Categoria> {

    //Al crearse una instancia de esta clase, contructor necesita recibir la lista de categorías
    //Esa instancia se usa luego como inyeccion de dependencias

    private final ArrayList<Categoria> listaCategorias;

    //Constructor
    public ServicioCRUDCategoria(ArrayList<Categoria> listaCategorias) {
        this.listaCategorias = listaCategorias;
    }


    @Override
    public void crear() {
        String nombreCategoria;
        boolean categoriaExiste;
        
        do {
            nombreCategoria = obtenerNombreValido("Por favor, ingrese un nombre de categoria");
            categoriaExiste = saberSiNombreYaExiste(nombreCategoria);
            
        } while (categoriaExiste);
        //Capitalizar 
        nombreCategoria = Utilidades.capitalizarNombre(nombreCategoria);

        //crear una instancia de Categoria y guardarla en la lista
        listaCategorias.add(new Categoria(nombreCategoria));
        System.out.println("Se ha creado la Categoría " + nombreCategoria);
    }

    @Override
    public void listar() {
        if(listaCategorias.isEmpty()){
            System.out.println("No hay categorías creadas aún");
        }
        for(Categoria categoria : listaCategorias){
            System.out.println(categoria);
        }
    }


    @Override
    public void eliminar(){
        //No se puede eliminar algo en una lista vacía
        if(listaCategorias.isEmpty()){
            System.out.println("No se registran categorías para actualizar");
            return;
        }
        //Por cortesía, mostrar el listado de categorías
        System.out.println("A continuación se mostrará el listado de categorías disponibles");
        listar();

        //Por favor, evitemos ids invalidos
        //El loop pasó a estar en el método obtenerCategoriaValida(prompt), allí mismo se pide el id
        Categoria categoriaAEliminar = obtenerCategoriaValida("Por favor ingrese el id de categoría a eliminar");

        //Ya tenemos una instancia válida, ahora eliminar de la lista
        listaCategorias.remove(categoriaAEliminar);
        System.out.println("Se ha eliminado la categoría " + categoriaAEliminar.getNombre() + " correctamente");
    }

    @Override
    public void actualizar(){
        //No se actualizan listas vacías !
        if(listaCategorias.isEmpty()){
            System.out.println("No existen categorías en el listado para actualizar");
            return;
        }
        //Mostar, por cortesía, las lista de categorías
        System.out.println("A continuación, se mostrarán las categorías disponibles para actualizar: ");
        listar();

        //Siempre va a ser válida porque el do/while está en el método que se llama!
        Categoria categoriaAActualizar = obtenerCategoriaValida("Ingrese el id de la categoría a actualizar");
        //Intentar obtener un nuevo nombre de categoría que no esté repetido
        String nuevoNombre;
        boolean nombreYaExiste;
        do {
            nuevoNombre = obtenerNombreValido("Por favor, ingrese un nuevo nombre para la categoría");
            nombreYaExiste = saberSiNombreYaExiste(nuevoNombre);
            if(nombreYaExiste){
                System.out.println("Ya existe un categoría con ese nombre, por favor ingrese otro");
            }
        } while (nombreYaExiste == true);
        //Actualizar
        categoriaAActualizar.setNombre(nuevoNombre);
    }

    //============================ MÉTODOS AUXILIARES ==========================================

    protected Categoria obtenerCategoriaValida(String prompt){
        //El parámetro prompt personaliza el mensaje para pasar (eliminar/actualizar?) etc
        //El id se pide acá
        int idBuscado;
        Categoria categoriaEncontrada = null;

        do {
            idBuscado = obtenerEnteroPorConsola(prompt);
            categoriaEncontrada = obtenerInstanciaCategoria(idBuscado);
            if(categoriaEncontrada == null){
                System.out.println("El id suministrado no es válido");
            }
        } while (categoriaEncontrada == null);
        return categoriaEncontrada;

    }

    protected Categoria obtenerInstanciaCategoria(int id){
        Categoria categoriaEncontrada = null;

        for(Categoria categoria : listaCategorias){
            if(categoria.getId() == id){
                categoriaEncontrada = categoria;
                break;
            }
        }
        return categoriaEncontrada;
    }

    public boolean saberSiNombreYaExiste(String nombre){
        boolean existe = false;
        for(Categoria categoria : listaCategorias){
            if(categoria.getNombre().equals(nombre)){
                System.out.println("Ya existe una categoria con ese nombre");
                existe = true;
                break;
            }
        }
        return existe;
    }

    //Método para mostar el menú de la clase
    public void mostrarMenu(){
        System.out.println("\n");
        System.out.println("*-*-*-*-* GESTIÓN DE CATEGORÍAS *-*-*-*-*");
        System.out.println("=========================================");
        System.out.println("Por favor, elija una opción: ");
        System.out.println("Pulse 1 para LISTAR CATEGORIAS");
        System.out.println("Pulse 2 para CREAR CATEGORÍAS");
        System.out.println("Pulse 3 para MODIFICAR UNA CATEGORÍA");
        System.out.println("Pulse 4 para ELIMINAR UNA CATEGORÍA");
        System.out.println("Pulse 9 para REGRESAR AL MENÚ PRINCIPAL");
        System.out.println("Pulse 0 para SALIR DEL PROGRAMA");
        System.out.println("\n");
    }


    public void gestionarCategorias(){
        //Loop del menu

        int opcionSubmenu;

        do {
            mostrarMenu();
            opcionSubmenu = obtenerEnteroPorConsola("Por favor, elija una opcion: ");

            switch (opcionSubmenu) {
                case 1:
                    //Listar categorias
                    listar();
                    break;
                
                case 2:
                    //Crear una categoria
                    crear();
                    break;

                case 3:
                    //Modificar una categoria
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
                    System.out.println(" ¡ Hasta pronto ! 👋🏻");
                    break;
            
                default:
                    System.out.println("Opción no válida");
                    break;
            }

            
        } while (opcionSubmenu !=0 && opcionSubmenu !=9);
    }
    
}
