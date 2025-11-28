/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio.pkg3.pkg37;

/**
 *
 * @author xavis
 */
public class Ejercicio337 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Inciso B
        Person p1 = new Person();
        Person p2 = new Person();
        PhDStudent phd1 = new PhDStudent();
        Teacher t1 = new Teacher();
        Student s1 = new Student();

        s1 = p1;
        s1 = p2;
        p1 = s1;
        t1 = s1;
        s1 = phd1;
        phd1 = s1;


    }
    
}
