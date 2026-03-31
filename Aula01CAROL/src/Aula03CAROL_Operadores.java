public class Aula03CAROL_Operadores {
    public static void main(String[] args) {

        //opeadores -- comparaçao

        int a = 10;
        int b = 9;

        //                 true
        System.out.println(a > b);
        //                  false
        System.out.println(a == b);
        //                  false
        System.out.println(a < b);
        //                  false
        System.out.println(a <= b);
        //                  true
        System.out.println(a >= b);
        //                  true
        System.out.println(a != b);


        System.out.println();


        int a1 = 10;
        int b1 = 10;

        //                 false
        System.out.println(a > b);
        //                  true
        System.out.println(a == b);
        //                  false
        System.out.println(a < b);
        //                  true
        System.out.println(a <= b);
        //                  true
        System.out.println(a >= b);
        //                  false
        System.out.println(a != b);


        System.out.println();


        int a2 = 10 + 5 * 2 - (2 * 2) / 2; //18

        // 10 + 5 * 2 - 4 / 2
        // 10 + 10 - 4 / 2
        // 10 + 10 - 2
        // 20 -2
        // 18

        // Convençao PEMDAS
        // parensteses
        // exponentes
        // multiplicaçao/divisao
        // adicao/subtraçao

        double b2 = 5 - 4 / 2 + (16 * 0.5); //11.0

        int resultado = a2;
        double resultado2 = b2;

        //
        System.out.println(a > b);
        //
        System.out.println(a == b);
        //
        System.out.println(a < b);
        //
        System.out.println(a <= b);
        //
        System.out.println(a >= b);
        //
        System.out.println(a != b);


        System.out.println();



        //comparaçao de string!
        //                  false
        //                  ASCII
        System.out.println("Gui == gui");

        String valor1 = "ab";
        String valor2 = "ac";

        //
        System.out.println();

       // booloean resultado = (10 > 5) && (3 < 8) || (2 > 10)


        // diametro entre 10 e 20;
        // diametor maior 20;
        // menor que 5 ou mair que 15
        // considere raio = 10.0

        double raio = 10.0;
        double diametro = 2 * raio;

        System.out.println("a) Entre 10 e 20 " + (diametro >= 10 &&  diametro <= 20)); //true
        System.out.println("b) Maior que 20 "  + (diametro > 20)); // false
        System.out.println("c Menor que 5 ou 15 " + (diametro < 5 || diametro > 15 )); // Tru


        // condicionais










    }
}
