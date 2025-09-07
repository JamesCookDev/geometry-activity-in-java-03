package exerc03_geometria;

// É necessário importar a nova classe também
import dimensao.bidimensional.TrianguloRetangulo;
import dimensao.bidimensional.TrianguloEquilatero;

public class Exerc03_Geometria {
    
    public static void main(String[] args) {
        // --- Parte do TrianguloRetangulo (já feita) ---
        TrianguloRetangulo tr1 = new TrianguloRetangulo();
        
        tr1.setCateto1(14.5);
        tr1.setCateto2(48.1);
        tr1.setHipotenusa(51.2);
        tr1.setAlturaHipotenusa(12.3);
        
        // Corrigido para chamar o método com o nome correto (calcularArea)
        double areaTr1 = tr1.calcularArea(); 
        System.out.println("Área do triângulo tr1: " + areaTr1);
        
        // Corrigido para chamar o método com o nome correto (calcularPerimetro)
        double perimetroTr1 = tr1.calcularPerimetro(); 
        System.out.println("Perímetro do triângulo tr1: " + perimetroTr1);

        // A LINHA ABAIXO PRECISA SER COMENTADA OU REMOVIDA PARA O RESTO DO CÓDIGO RODAR
        // TrianguloRetangulo tr2 = new TrianguloRetangulo(0.0,-1.2,3.0,9.9);
        
        System.out.println("\n--- Testes com Triangulo Equilatero ---");

        // TODO 10: Crie um objeto da classe TrianguloEquilatero
        TrianguloEquilatero te1 = new TrianguloEquilatero();
        
        // TODO 11: Atribua valor 6.33 para o atributo lado
        te1.setLado(6.33);
        // TODO 12: Atribua valor 5.48 para o atributo altura
        te1.setAltura(5.48);
        
        // TODO 13: Crie a variável para a área
        double areaTe1;
        // TODO 14: Chame o método e armazene o resultado
        areaTe1 = te1.calcularArea();
        // TODO 15: Imprima o valor da área
        System.out.println("Área do triângulo te1: " + areaTe1);
        
        // TODO 16: Crie a variável para o perímetro
        double perimetroTe1;
        // TODO 17: Chame o método e armazene o resultado
        perimetroTe1 = te1.calcularPerimetro();
        // TODO 16 (duplicado): Imprima o valor do perímetro
        System.out.println("Perímetro do triângulo te1: " + perimetroTe1);
    }
}