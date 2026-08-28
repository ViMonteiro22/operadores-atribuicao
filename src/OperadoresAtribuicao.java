public class OperadoresAtribuicao {
    public static void main(String[] args) {
        // = += -= *= /= %=

        double bonus = 1800;
       // bonus = bonus + 1000; (codigo maior)
        bonus += 1200;
       // bonus -= 1200;
       // bonus *= 3;
       // bonus /= 4;
       // bonus %= 2;
        System.out.println(bonus);

        //
        int contador = 0;
        contador += 1; // contador = contador + 1;
        contador++;
        contador--;
        ++contador;
        --contador;
        int contador2 = 0;
        System.out.println(contador);
    }
}