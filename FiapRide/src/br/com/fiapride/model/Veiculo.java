package br.com.fiapride.model;

public class Veiculo {

    private String proprietario;
    private String placa;
    private double nivelCombustivel;

    public Veiculo(String proprietario, String placa) {
        this.proprietario = proprietario;
        this.placa = placa;
        this.nivelCombustivel = 0;
    }

    public void abastecer(double litros) {
        if (litros > 0) {
            nivelCombustivel += litros;
        } else {
            System.out.println("Quantidade inválida para abastecimento!");
        }
    }

    public void consumir(double litros) {
        if (litros > 0 && litros <= nivelCombustivel) {
            nivelCombustivel -= litros;
        } else {
            System.out.println("Combustível insuficiente ou valor inválido!");
        }
    }

    public String getProprietario() {
        return proprietario;
    }

    public String getPlaca() {
        return placa;
    }

    public double getNivelCombustivel() {
        return nivelCombustivel;
    }

    public void setProprietario(String proprietario) {
        if (proprietario != null && !proprietario.isEmpty()) {
            this.proprietario = proprietario;
        }
    }

    public void setPlaca(String placa) {
        if (placa != null && !placa.isEmpty()) {
            this.placa = placa;
        }
    }
}