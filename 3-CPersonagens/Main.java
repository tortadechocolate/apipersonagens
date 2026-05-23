public class Main {

    public static void main(String[] args) {

        Guerreiro g1 = new Guerreiro("Arthur", 10, 150, "Espada");
        Guerreiro g2 = new Guerreiro("Leon", 8, 120, "Machado");

        g1.atacar();
        g1.atacar(35);
        g1.atacar(50, "Dragao");

        System.out.println();

        g1.exibirInfo();

        System.out.println();

        g2.exibirInfo();

        System.out.println();

        if (g1.getPontosDeVida() > g2.getPontosDeVida()) {
            System.out.println(g1.getNome() + " esta em melhor estado.");
        } else if (g2.getPontosDeVida() > g1.getPontosDeVida()) {
            System.out.println(g2.getNome() + " esta em melhor estado.");
        } else {
            System.out.println("Os dois estao com a mesma quantidade de vida.");
        }
    }
}