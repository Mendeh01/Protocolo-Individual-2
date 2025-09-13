public class Main {
    public static void main(String[] args) {

        // Ejercicio 1
        Empleado e1 = new Empleado("Camila", 2500);

        System.out.println("=== Empleado ===");
        System.out.println("Nombre: " + e1.nombre); // Público
        System.out.println("Salario: " + e1.getSalario());

        e1.setSalario(3000); // Actualizando salario
        System.out.println("Salario actualizado: " + e1.getSalario());

        System.out.println();


        // Ejercicio 2

        CuentaBancaria cuenta = new CuentaBancaria("12345", 1000, "Ahorros");

        System.out.println("=== Cuenta Bancaria ===");
        cuenta.mostrarDetalles(); // Método público

        cuenta.setSaldo(1500); // Usando setter
        System.out.println("Saldo actualizado: " + cuenta.getSaldo());

       // cuenta.numeroCuenta = "00000";

        System.out.println();


        // Ejercicio 3

        System.out.println("=== Utilidades ===");
        System.out.println("Suma: " + Utilidades.sumar(10, 5));
        System.out.println("Resta: " + Utilidades.restar(10, 5));
        System.out.println("Multiplicación: " + Utilidades.multiplicar(10, 5));
        System.out.println("División: " + Utilidades.dividir(10, 5));

        try {
            System.out.println("División entre cero: " + Utilidades.dividir(10, 0));
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

