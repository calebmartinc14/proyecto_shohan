package shohan.funciones;

import java.util.Random;

public class FuncionDado {
    static void main() {
        Random random = new Random();
        int dado = random.nextInt(0, 7);
        System.out.println(dado);
    }
}
