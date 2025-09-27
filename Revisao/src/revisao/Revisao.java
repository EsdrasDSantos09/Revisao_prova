package revisao;

import java.util.ArrayList;
import java.util.List;

public class Revisao {

    public static void main(String[] args) {
        List<FormaGeometrica> formas = new ArrayList<>();
        
        formas.add(new Circulo(5));
        formas.add(new Retangulo(4,6));
        
        for(FormaGeometrica forma:formas){
            System.out.println("Área: " + String.format("%.2f", forma.calcularArea()));
        }
        System.out.println("-----------------------------------------------");
        List<Funcionario> funcionarios = new ArrayList<>();
        
        funcionarios.add(new Vendedor("Flockzin", 2500));
        funcionarios.add(new Estagiario("Suguro", 1200));
        
        for(Funcionario funcionario: funcionarios){
            System.out.println(funcionario.getNome() + " recebe: R$ " + funcionario.calcularSalario());
        }
    }
}
