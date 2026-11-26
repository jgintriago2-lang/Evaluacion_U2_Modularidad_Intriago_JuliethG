public class Intriago_P1 {
    static int f(int x) { 
        return x * x; 
    }
    static int g(int x) {
        return f(x) + f(x + 1);
    }
    static int pot(int b, int e) { 
        if (e == 0) 
            return 1;
        return b * pot(b, e - 1); 
    };
    static void m(int a, int[] v) {
         a++;
         v[1] += a; 
    } 
        public static void main(String[] a) {
            int x = 2;
            int a = 5;
            int[] v = {1, 2, 3};
            m(a, v);
            System.out.println(g(x) + " " + f(g(1)));
            System.out.println(x);
            System.out.println(pot(2, 3));
            System.out.println(a + " " + v[1]);
                   
    }
}
/*1er. Salida de datos: 13 25
                   2*/

/*2da. Salida de datos: 13 25
                        2
                        8
 */

/*3ra. Explicación: Se duplica la variable a en el main y en el método

*/