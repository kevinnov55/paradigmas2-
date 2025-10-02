package co.edu.poli.examen1.vista;

import java.util.Scanner;
import co.edu.poli.examen1.model.*;

public class Cliente {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OperacionCrud servicio = new ImplOperacionCrud();
        
        System.out.println("Bienvenido al Sistema de Gestion de Recetas!");
        crearRecetasEjemplo(servicio);
        System.out.println("Recetas de ejemplo creadas exitosamente.\n");
        
        int opcion;
        do {
            mostrarMenu();
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcion) {
                case 1:
                    ejecutarCreate(scanner, servicio);
                    break;
                case 2:
                    ejecutarRead(scanner, servicio);
                    break;
                case 3:
                    ejecutarReadAll(servicio);
                    break;
                case 4:
                    ejecutarUpdate(scanner, servicio);
                    break;
                case 5:
                    ejecutarDelete(scanner, servicio);
                    break;
                case 6:
                    ejecutarConsultar(scanner, servicio);
                    break;
                case 7:
                    ejecutarComparar(scanner, servicio);
                    break;
                case 8:
                    System.out.println("Gracias por usar el sistema!");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
            
            if (opcion != 8) {
                System.out.println("Presione Enter para continuar...");
                scanner.nextLine();
            }
            
        } while (opcion != 8);
        
        scanner.close();
    }
    
    public static void mostrarMenu() {
        System.out.println("SISTEMA DE GESTION DE RECETAS");
        System.out.println("1. Crear nueva receta");
        System.out.println("2. Consultar receta por ID");
        System.out.println("3. Mostrar todas las recetas");
        System.out.println("4. Actualizar receta existente");
        System.out.println("5. Eliminar receta");
        System.out.println("6. Consultar informacion especifica");
        System.out.println("7. Comparar dos recetas");
        System.out.println("8. Salir del sistema");
        System.out.println("-------------------------------------");
    }
    
    public static void ejecutarCreate(Scanner scanner, OperacionCrud servicio) {
        System.out.println("CREAR NUEVA RECETA");
        try {
            Receta nuevaReceta = capturarRecetaUsuario(scanner);
            boolean creada = servicio.create(nuevaReceta);
            
            if (creada) {
                System.out.println("Receta creada exitosamente!");
                mostrarDatosReceta(nuevaReceta);
            } else {
                System.out.println("Error al crear la receta.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    public static void ejecutarRead(Scanner scanner, OperacionCrud servicio) {
        System.out.println("CONSULTAR RECETA POR ID");
        System.out.print("Ingrese el ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        try {
            Receta receta = servicio.read(id);
            if (receta != null) {
                System.out.println("Receta encontrada:");
                mostrarDatosReceta(receta);
            } else {
                System.out.println("No se encontro receta con ID: " + id);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    public static void ejecutarReadAll(OperacionCrud servicio) {
        System.out.println("TODAS LAS RECETAS");
        try {
            Receta[] recetas = servicio.readAll();
            if (recetas.length == 0) {
                System.out.println("No hay recetas en el sistema.");
            } else {
                System.out.println("Total: " + recetas.length + " recetas");
                for (int i = 0; i < recetas.length; i++) {
                    if (recetas[i] != null) {
                        System.out.println("\n--- Receta #" + (i + 1) + " ---");
                        mostrarDatosReceta(recetas[i]);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    public static void ejecutarUpdate(Scanner scanner, OperacionCrud servicio) {
        System.out.println("ACTUALIZAR RECETA");
        System.out.print("ID de la receta a actualizar: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        try {
            Receta existente = servicio.read(id);
            if (existente == null) {
                System.out.println("No se encontro receta con ID: " + id);
                return;
            }
            
            System.out.println("Receta actual:");
            mostrarDatosReceta(existente);
            
            System.out.println("Ingrese los nuevos datos:");
            Receta actualizada = capturarRecetaUsuario(scanner);
            
            boolean resultado = servicio.update(actualizada);
            if (resultado) {
                System.out.println("Receta actualizada!");
                mostrarDatosReceta(actualizada);
            } else {
                System.out.println("No se pudo actualizar.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    public static void ejecutarDelete(Scanner scanner, OperacionCrud servicio) {
        System.out.println("ELIMINAR RECETA");
        System.out.print("ID de la receta a eliminar: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        try {
            Receta receta = servicio.read(id);
            if (receta == null) {
                System.out.println("No se encontro receta con ID: " + id);
                return;
            }
            
            System.out.println("Receta a eliminar:");
            mostrarDatosReceta(receta);
            
            System.out.print("Confirma eliminacion? (s/n): ");
            String confirmacion = scanner.nextLine().toLowerCase();
            
            if (confirmacion.equals("s") || confirmacion.equals("si")) {
                boolean eliminada = servicio.delete(id);
                if (eliminada) {
                    System.out.println("Receta eliminada!");
                } else {
                    System.out.println("Error al eliminar.");
                }
            } else {
                System.out.println("Operacion cancelada.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    public static void ejecutarConsultar(Scanner scanner, OperacionCrud servicio) {
        System.out.println("CONSULTA ESPECIFICA");
        System.out.println("1. Por autor");
        System.out.println("2. Por categoria");
        System.out.print("Opcion: ");
        
        int tipo = scanner.nextInt();
        scanner.nextLine();
        
        try {
            switch (tipo) {
                case 1:
                    System.out.print("Nombre del autor: ");
                    String autor = scanner.nextLine();
                    Receta[] recetasAutor = servicio.findByAutor(autor);
                    
                    if (recetasAutor.length == 0) {
                        System.out.println("Sin recetas de ese autor.");
                    } else {
                        System.out.println("Recetas de '" + autor + "':");
                        for (Receta r : recetasAutor) {
                            mostrarDatosReceta(r);
                        }
                    }
                    break;
                    
                case 2:
                    System.out.print("Categoria: ");
                    String categoria = scanner.nextLine();
                    Receta[] recetasCategoria = servicio.findByCategoria(categoria);
                    
                    if (recetasCategoria.length == 0) {
                        System.out.println("Sin recetas en esa categoria.");
                    } else {
                        System.out.println("Recetas en '" + categoria + "':");
                        for (Receta r : recetasCategoria) {
                            mostrarDatosReceta(r);
                        }
                    }
                    break;
                    
                default:
                    System.out.println("Opcion invalida.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    public static void ejecutarComparar(Scanner scanner, OperacionCrud servicio) {
        System.out.println("COMPARAR RECETAS");
        
        System.out.print("ID primera receta: ");
        int id1 = scanner.nextInt();
        
        System.out.print("ID segunda receta: ");
        int id2 = scanner.nextInt();
        scanner.nextLine();
        
        try {
            Receta r1 = servicio.read(id1);
            Receta r2 = servicio.read(id2);
            
            if (r1 == null) {
                System.out.println("Receta " + id1 + " no encontrada.");
                return;
            }
            
            if (r2 == null) {
                System.out.println("Receta " + id2 + " no encontrada.");
                return;
            }
            
            System.out.println("COMPARACION");
            System.out.println("RECETA 1:");
            mostrarDatosReceta(r1);
            
            System.out.println("RECETA 2:");
            mostrarDatosReceta(r2);
            
            System.out.println("ANALISIS");
            
            int tiempo1 = r1.getTiempoPreparacion() + r1.getTiempoCoccion();
            int tiempo2 = r2.getTiempoPreparacion() + r2.getTiempoCoccion();
            
            System.out.println("Tiempo total:");
            System.out.println("  Receta 1: " + tiempo1 + " min");
            System.out.println("  Receta 2: " + tiempo2 + " min");
            
            if (tiempo1 < tiempo2) {
                System.out.println("  -> Receta 1 es mas rapida");
            } else if (tiempo2 < tiempo1) {
                System.out.println("  -> Receta 2 es mas rapida");
            } else {
                System.out.println("  -> Mismo tiempo");
            }
            
            System.out.println("Calificaciones:");
            System.out.println("  Receta 1: " + r1.getCalificacion() + "/5.0");
            System.out.println("  Receta 2: " + r2.getCalificacion() + "/5.0");
            
            if (r1.getCalificacion() > r2.getCalificacion()) {
                System.out.println("  -> Receta 1 mejor calificada");
            } else if (r2.getCalificacion() > r1.getCalificacion()) {
                System.out.println("  -> Receta 2 mejor calificada");
            } else {
                System.out.println("  -> Misma calificacion");
            }
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    public static void crearRecetasEjemplo(OperacionCrud servicio) {
        try {
            Pais colombia = new Pais("CO", "Colombia");
            Pais mexico = new Pais("MX", "Mexico");
            
            Autor kevin = new Autor("Kevin Ovalle", colombia, "123456", 30, 10, "kevin@email.com");
            Autor ana = new Autor("Ana Garcia", mexico, "654321", 28, 5, "ana@email.com");
            
            Ingrediente[] ingredientes1 = {
                new Ingrediente("Harina", "g", 500.0),
                new Ingrediente("Azucar", "g", 200.0)
            };
            
            Instruction[] instrucciones1 = {
                new Instruction("INS01", 1, "Mezclar ingredientes", 5, "Facil")
            };
            
            valorNutricional valor1 = new valorNutricional(200, 10, 5, 25);
            comentario com1 = new comentario("C01", "Carlos", "2025-08-21", 4.5);
            
            Receta receta1 = new Receta(
                "Facil", ingredientes1, kevin, instrucciones1,
                20, 30, "Horno", "Postre", 6, "Colombiana",
                "Bizcocho tradicional", valor1, 1, colombia,
                2015, false, com1, 4.7
            );
            
            Ingrediente[] ingredientes2 = {
                new Ingrediente("Chocolate", "g", 100.0)
            };
            
            Instruction[] instrucciones2 = {
                new Instruction("INS02", 1, "Derretir chocolate", 10, "Media")
            };
            
            valorNutricional valor2 = new valorNutricional(300, 15, 4, 40);
            comentario com2 = new comentario("C02", "Luis", "2025-09-01", 5.0);
            
            RecetaPostre receta2 = new RecetaPostre(
                "Media", ingredientes2, ana, instrucciones2,
                15, 25, "Horno", "Postre", 4, "Vegana",
                "Brownie saludable", valor2,
                2, mexico, 2022, true, com2, 4.9, 8
            );
            
            servicio.create(receta1);
            servicio.create(receta2);
            
        } catch (Exception e) {
            System.out.println("Error creando ejemplos: " + e.getMessage());
        }
    }
    
    public static Receta capturarRecetaUsuario(Scanner scanner) {
        System.out.println("DATOS DE LA RECETA");
        
        System.out.print("ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Descripcion: ");
        String descripcion = scanner.nextLine();
        
        System.out.print("Dificultad (Facil/Media/Alta): ");
        String dificultad = scanner.nextLine();
        
        System.out.print("Tipo de coccion: ");
        String tipoCoccion = scanner.nextLine();
        
        System.out.print("Tipo de receta: ");
        String tipoReceta = scanner.nextLine();
        
        System.out.print("Categoria: ");
        String categoria = scanner.nextLine();
        
        System.out.print("Tiempo preparacion (min): ");
        int tiempoPrep = scanner.nextInt();
        
        System.out.print("Tiempo coccion (min): ");
        int tiempoCoc = scanner.nextInt();
        
        System.out.print("Porciones: ");
        int porciones = scanner.nextInt();
        
        System.out.print("Calificacion (0.0-5.0): ");
        double calificacion = scanner.nextDouble();
        
        System.out.print("Año: ");
        int anio = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Es saludable? (true/false): ");
        boolean saludable = scanner.nextBoolean();
        scanner.nextLine();
        
        System.out.println("AUTOR");
        System.out.print("Nombre: ");
        String nombreAutor = scanner.nextLine();
        
        System.out.print("Cedula: ");
        String cedula = scanner.nextLine();
        
        System.out.print("Edad: ");
        int edad = scanner.nextInt();
        
        System.out.print("Experiencia (años): ");
        int experiencia = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Pais: ");
        String pais = scanner.nextLine();
        
        System.out.println("INGREDIENTE");
        System.out.print("Nombre: ");
        String nombreIng = scanner.nextLine();
        
        System.out.print("Cantidad: ");
        double cantidad = scanner.nextDouble();
        scanner.nextLine();
        
        System.out.print("Unidad: ");
        String unidad = scanner.nextLine();
        
        System.out.println("INSTRUCCION");
        System.out.print("Descripcion: ");
        String descInst = scanner.nextLine();
        
        System.out.print("Duracion (min): ");
        int duracion = scanner.nextInt();
        scanner.nextLine();
        
        Pais paisObj = new Pais("CO", pais);
        Autor autor = new Autor(nombreAutor, paisObj, cedula, edad, experiencia, email);
        
        Ingrediente[] ingredientes = {new Ingrediente(nombreIng, unidad, cantidad)};
        Instruction[] instrucciones = {new Instruction("INS01", 1, descInst, duracion, dificultad)};
        
        valorNutricional valor = new valorNutricional(200, 10, 5, 30);
        comentario com = new comentario("C01", "Usuario", "2025-10-01", calificacion);
        
        return new Receta(
            dificultad, ingredientes, autor, instrucciones,
            tiempoPrep, tiempoCoc, tipoCoccion, tipoReceta,
            porciones, categoria, descripcion, valor, id, paisObj,
            anio, saludable, com, calificacion
        );
    }
    
    public static void mostrarDatosReceta(Receta receta) {
        if (receta == null) {
            System.out.println("Receta nula.");
            return;
        }
        
        System.out.println("DATOS DE LA RECETA");
        System.out.println("ID: " + receta.getIdReceta());
        System.out.println("Descripcion: " + receta.getDescripcion());
        System.out.println("Dificultad: " + receta.getDificultad());
        System.out.println("Coccion: " + receta.getTipoCoccion());
        System.out.println("Tipo: " + receta.getTipoReceta());
        System.out.println("Categoria: " + receta.getCategoria());
        System.out.println("Preparacion: " + receta.getTiempoPreparacion() + " min");
        System.out.println("Coccion: " + receta.getTiempoCoccion() + " min");
        System.out.println("Porciones: " + receta.getPorciones());
        System.out.println("Calificacion: " + receta.getCalificacion() + "/5.0");
        System.out.println("Año: " + receta.getAnioCreacion());
        System.out.println("Saludable: " + (receta.isEsSaludable() ? "Si" : "No"));
        
        System.out.println("AUTOR:");
        System.out.println("  Nombre: " + receta.getAutor().getNombre());
        System.out.println("  Email: " + receta.getAutor().getEmail());
        System.out.println("  Pais: " + receta.getAutor().getPais().toString());
        
        System.out.println("INGREDIENTES:");
        for (int i = 0; i < receta.getIngredientes().length; i++) {
            Ingrediente ing = receta.getIngredientes()[i];
            System.out.println("  " + (i+1) + ". " + ing.getNombre() + " - " + 
                             ing.getCantidad() + " " + ing.getUnidad());
        }
        
        System.out.println("INSTRUCCIONES:");
        for (int i = 0; i < receta.getInstrucciones().length; i++) {
            Instruction inst = receta.getInstrucciones()[i];
            System.out.println("  " + inst.getNumero() + ". " + inst.getDescripcion() + 
                             " (" + inst.getDuracion() + " min)");
        }
        System.out.println("---------------------------------");
    }
}
