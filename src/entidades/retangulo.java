package entidades;

public class retangulo {
    public double largura;
    public double altura;

    //Métodos
    public double getArea() {
        return largura*altura;
    }
    public double getPerimetro() {
        return 2*(largura+altura);
    }
    public double diagonal() {
        return Math.sqrt(largura * largura + altura * altura);
    }

}
