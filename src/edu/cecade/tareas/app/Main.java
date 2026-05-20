package edu.cecade.tareas.app;
import java.util.Scanner;
import edu.cecade.tareas.modelo.User;
import edu.cecade.tareas.modelo.Student;
import edu.cecade.tareas.modelo.Docente;
public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("-----Bienvenido al Programa-----");
        System.out.println("¿Qué desea realizar?\n1. Registrar docente\n2. Registrar estudiante");
        String nombre = sc.nextLine();
        Student estudiante = new Student();
    }
}
