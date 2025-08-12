public class Carro {
    private String marca;
    private Integer modelo;
    private String placa;
    private Integer velocidad;
    private String estado;

    public Carro(String marca, Integer modelo, String placa, Integer velocidad, String estado) {
        this.marca = marca;
        this.modelo = modelo;
        this.placa = placa;
        this.velocidad = velocidad;
        this.estado = estado;
    }

    public void mostrarInformacionCarro() {
        System.out.println("Marca del carro: " + marca);
        System.out.println("Modelo del carro: " + modelo);
        System.out.println("Placa del carro: " + placa);
        System.out.println("velocidad del carro: " + velocidad);
        System.out.println("El estado del carro es: " + estado);
    }

    public static void main(String[] args) {
        Carro ferrari = new Carro("Ferrari", 100, "VJN-MUY", 300, "limpio");
        Carro tesla = new Carro("Tesla", 80, "EFD-PLK", 270, "sucio");
        
        ferrari.mostrarInformacionCarro();
        tesla.mostrarInformacionCarro();
    }
}