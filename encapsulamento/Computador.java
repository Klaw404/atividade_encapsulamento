package encapsulamento;

public class Computador {
    private String marca;
    private String modelo;
    private String defeito;

    public Computador(String marca, String modelo, String defeito) {
        this.marca = marca;
        this.modelo = modelo;
        this.defeito = defeito;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getDefeito() {
        return defeito;
    }

    public void setDefeito(String defeito) {
        this.defeito = defeito;
    }

    public void exibirDados() {
        System.out.println("Marca: " + marca + " | Modelo: " + modelo + " | Defeito: " + defeito);
    }
}