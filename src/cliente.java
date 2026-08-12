public class cliente {
public String compra;
public String aluga;
public String nome;

    public cliente(String compra, String aluga, String nome) {
        this.compra = compra;
        this.aluga = aluga;
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "cliente{" +
                "compra='" + compra + '\'' +
                ", aluga='" + aluga + '\'' +
                ", nome='" + nome + '\'' +
                '}';
    }
}
