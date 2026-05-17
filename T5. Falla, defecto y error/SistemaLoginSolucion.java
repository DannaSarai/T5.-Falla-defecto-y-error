// T5. Falla, defecto y error
// Módulo de registro e inicio de sesión en Java

import java.util.HashMap;
import java.util.Scanner;

public class SistemaLoginSolucion {

    static HashMap<String, String> usuarios = new HashMap<>();
    static HashMap<String, Boolean> cuentaBloqueada = new HashMap<>();

    public static void registrar(Scanner sc) {
        System.out.print("Ingrese su correo: ");
        String correo = sc.nextLine();

        if (usuarios.containsKey(correo)) {
            System.out.println("El correo ya está registrado.");
            return;
        }
        
        System.out.print("Ingrese su contraseña: ");
        String contrasena = sc.nextLine();
        
        usuarios.put(correo, contrasena);
        cuentaBloqueada.put(correo, false);

        System.out.println("Registro exitoso.");
    }

    public static void iniciarSesion(Scanner sc) {
        System.out.print("Ingrese su correo: ");
        String correo = sc.nextLine();

        if (cuentaBloqueada.getOrDefault(correo, false)) {
            System.out.println("Su cuenta está bloqueada.");
            return;
        }

        int intentos = 0;

        while (intentos < 3) {
            System.out.print("Ingrese su contraseña: ");
            String contrasena = sc.nextLine();

            if (usuarios.containsKey(correo)
                    && usuarios.get(correo).equals(contrasena)) {
                System.out.println("Inicio de sesión exitoso.");
                return;
            }

            System.out.println("Credenciales incorrectas.");
            intentos++;
        }

        cuentaBloqueada.put(correo, true);
        System.out.println("Cuenta bloqueada por superar los intentos permitidos.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 3) {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Registrarse");
            System.out.println("2. Iniciar sesión");
            System.out.println("3. Salir");

            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    registrar(sc);
                    break;

                case 2:
                    iniciarSesion(sc);
                    break;

                case 3:
                    System.out.println("Ha salido del programa :D");
                    break;

                default:
                    System.out.println("Opción no válida :(");
            }
        }

        sc.close();
    }
}