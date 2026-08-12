public class funcionario {
    public String vende;

    public funcionario(String vende) {
        this.vende = vende;
    }

    @Override
    public String toString() {
        return "funcionario{" +
                "vende='" + vende + '\'' +
                '}';
    }
}
