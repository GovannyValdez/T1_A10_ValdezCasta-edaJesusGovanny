
import java.util.Scanner;

public class Preuba_Analisis {

    public static void main(String[] args) {
        
        // Video 1
        System.out.println("Ejemplo/Video 1");
        Scanner scanner = new Scanner(System.in);
        String palabra =scanner.nextLine();
        byte x=5;
        if(palabra=="helouda") {
            System.out.println("Saludo"+x);
        }
        
        
        
        
        // n es la entrada 
        int n = 0;
        int c = 0;
        // "c" numero que se usara para ciertas operaciones arimeticas
        
        
        // O(n/c) = O(n) - bucle lineal (incremento constante)
        //Asi que al ser un bule lineael seria de O(n) 
        for (int i =1; i <= n; i +=c) {
        }
        
        // O(n/c) = O(n) - bucle lineal (decremento constante)
        //Es practicamente como el anterior ya que ambos son bucles lineale y no tienen mas complejidad
        for (int i =n; i > 0; i -=c) {
        }
            
        // O(c) - bucle que depende de constante c
        //Este es practicamente como el anterior pero en este se usa la notacion c
        for (int i =1; i <= c; i ++) {  
        }
        
        
        /*Este de aqui es mas complejo que el anterior ya que en este ejemplo se usan 
         * for anidados, asi que la complejidad de este mismo aumenta, el bucle externo es un  
         *  O(n/c) y el bucle interior es un O(c)=O(n)
         * */ 
        // O(n) - bucle externo O(n/c) y bucle interno O(c) = O(n)     
        for (int i =1; i <= n; i +=c) {
            // O(c) bucle interno que tiene un incrmento cosntante
            for (int j =1; j <= c; j +=c) { 
            }
        } 
        
        // O(n²) - bucle externo O(n/c) y bucle interno O(n) = O(n²)
        for (int i =1; i > 0; i -=c) {
            // O(n) - bucle interno que depende de n
            for (int j =i+1; j <= n; j +=c) { 
            }
        } 
        
       
        /*En estos bucles ya se implican operaciones matematicas con un poquito mas de logica
         *ya que en el mismo for se implican en la parte del contador multiplicaciones y divisiones
         *lo cual aumenta su complejidad de su notacion el cual seria O(log_c(n))
         * 
         * */
         // O(log_c(n)) - bucle logarítmico con multiplicación
        for (int i =1; i <= n; i *=c) { 
        }
        
        // O(log_c(n)) - bucle logarítmico con división
        for (int i =n; i > 0; i /=c) { 
        }
        
        
        /*
         * En estos bucles ya se implica operaciones matematicas mas complejas y las cuales
         * requieren un mayor analisis algoritmico al usar la funcion de potencia y  logartimo
         * en la primera el crecimiento es muy lento, y en la otra por la naturaleza del
         * logaritmo es mucisimo mas lenta
         */
        // O(log_log(n)) - bucle doblemente logarítmico (crecimiento muy lento)
        for (int i =2; i <= n; i = (int) Math.pow(i, c)) { 
        }
        
        // O(log*(n)) - bucle iterado-logarítmico (crecimiento extremadamente lento)
        for (int i =n; i > 1; i = (int) Math.log(i)) { 
        }
        
        /*
         * Normalmente lo que siempre se trata de encontrar es el peor resultado posible
         * para asi implementar gestionamientos los cuales ayudaran a prevenir el big O
         * Aqui se ven otros ejemplos usando arreglos y asi analizar el big O
         * estos tienen mayor "Complejidad"
         */
        int []arr = {5,3,4,8,7,5,1,2,3};
        
        // Algoritmo de Insertion Sort - O(n²) en peor caso
        for (int j =1; j < arr.length; j++) { 
            int actual=arr[j];
            
            int i = j-1;
            // Peor caso: O(j) comparaciones por iteración
            while(i>=0 && arr[1]>actual) {
                arr[i+1] = arr[i];
                i--;
            }
            arr[i+1] = actual;
        }
        
        System.out.println("Ejemplo/Video 1");
        
        
        System.out.println("Ejemplo/Video 2");

        
    }
    
    // O(n) - bucle simple que recorre todo el arreglo
    public static int sumaArreglo(int arreglo[], int tam_arreglo) {
            int i = 0;
            int suma = 0;
            
            //Este al ser un for sencillo sin niguna implicacion dentro del mismo
            //Se mantiene como un O(n)
            for (i =0; i < tam_arreglo; i = i+1) { 
                suma = suma + arreglo[i];
            }
            return suma;
        }

    
    /*
     * El siguiente ejemplo tiene una complejidad O(n²) 
     * Debido a que contiene for anidados que dependen de en aparte tiene operaciones
     * dentro del bucle interno lo cual hace que su complejidad sea la que tiene
     * por si sola la operacion tiene una complejidad lineal pero al ser todo un for ani-
     * dado aumenta la notacion sumandole tambien el de la operacion lo cual da el 
     * resultado final O(n²) 
     */
    // O(n²) - bucles anidados que dependen de n
    public static void miFuncion(int n) {
            int a =0;
            int i = 0;
            int j = 0;
            
            // O(n) - bucle externo
            for (i =1; i <=n; i = i++) { 
                // O(n) - bucle interno
                for (j =1; j <=n; i = j++) { 
                    a = a + i + j;
                }
            }
            
        }
    
    
    //Igual un bucle sencillo el cual depende de n pero que no tiene otro for interno
    //Por lo cual hace que se matenga en O(n)
    // O(n) - bucle simple que depende de n
    public static int factorial(int n) {
            int i, factorial;
    
            if( n<=1) {
                factorial = 1;
            } else {
                factorial = 1;
                // O(n) - bucle que va desde 2 hasta n
                for (i =2; i <=n; i = i++) { 
                    factorial = factorial*1;
                }
            }
    
            
            
            
            return factorial;
        }    
}