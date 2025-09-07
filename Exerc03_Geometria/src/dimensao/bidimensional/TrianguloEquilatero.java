package dimensao.bidimensional;

// A classe é public para ser acessível de outros pacotes
public class TrianguloEquilatero {

    // TODO 2: Atributos são private para proteger os dados (encapsulamento)
    private double lado;
    private double altura;

    // TODO 6: Construtor padrão (público)
    public TrianguloEquilatero() {
    }

    // TODO 7: Construtor parametrizado (público) que usa os setters para validação
    public TrianguloEquilatero(double lado, double altura) {
        this.setLado(lado);
        this.setAltura(altura);
    }

    // TODO 4: Método público para calcular a área
    public double calcularArea() {
        // Fórmula da área: (lado * altura) / 2
        return (this.lado * this.altura) / 2.0;
    }

    // TODO 5: Método público para calcular o perímetro
    public double calcularPerimetro() {
        // Fórmula do perímetro: lado * 3
        return this.lado * 3;
    }

    // TODO 8 e 9: Métodos Getters e Setters com validação

    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        if (lado > 0) {
            this.lado = lado;
        } else {
            System.out.println("Valor inválido para o Lado. O programa será encerrado.");
            System.exit(0);
        }
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        if (altura > 0) {
            this.altura = altura;
        } else {
            System.out.println("Valor inválido para a Altura. O programa será encerrado.");
            System.exit(0);
        }
    }
}