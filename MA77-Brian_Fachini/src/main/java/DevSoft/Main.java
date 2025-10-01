package DevSoft;

public class Main {
    public static void main(String[] args) {
        System.out.println("------- Motores -------");
        System.out.println("\nMotor 1\n");
        Motor motor1 = new Motor();
        motor1.Tipo = "Em Linha";
        motor1.Combustivel = "Gasolina";
        motor1.Pistao = 4;
        motor1.Cavalos = 203;
        motor1.Temperatura = 87.8f;
        motor1.Cilindradas = 2.0f;
        motor1.Ligado = false;
        motor1.info();
        motor1.ligar();
    }
}