package DevSoft;

public class Motor {
    String Tipo;
    String Combustivel;
    int Pistao;
    int Cavalos;
    float Temperatura;
    float Cilindradas;
    boolean Ligado;

    void info(){
        System.out.println("Tipo: " + this.Tipo);
        System.out.println("Combustível Utilizado: " + this.Combustivel);
        System.out.println("Quantidade de Pistão: " + this.Pistao);
        System.out.println("Quantos Cavalos possui: " + this.Cavalos);
        System.out.println("Temperatura Atual: " + this.Temperatura);
        System.out.println("Cilindrada do Motor: " + this.Cilindradas);
        System.out.println("Está Ligado? " + this.Ligado);
    }

    void ligar(){
        if (this.Ligado == false){
            System.out.println("\nLigando Motor!\n");
            this.Ligado = true;
            System.out.println("Motor Ligado!");
            System.out.println("\n--- Atualizando Informações! ---\n");
            System.out.println("Motor está ligado? " + this.Ligado);
        }
        else {
            System.out.println("Motor já está ligado!");
        }
    }
}
