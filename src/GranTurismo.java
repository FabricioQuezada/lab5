public class GranTurismo extends CocheDeCarreras {
private int pesoExtraLastre;
public GranTurismo(int pesoExtraLastre,String marca,String modelo,int velocidadMaxima){

    super(marca, modelo, velocidadMaxima);
    this.pesoExtraLastre=pesoExtraLastre;



}

    public int getPesoExtraLastre() {
        return pesoExtraLastre;
    }

    public void setPesoExtraLastre(int pesoExtraLastre) {
        this.pesoExtraLastre = pesoExtraLastre;
    }

    @Override
    public void competir() {
        System.out.println("El piloto del auto de la marca: " + getMarca() + " "+ " de modelo: " + getModelo() +
                "conduce con  " + pesoExtraLastre + " kg de peso extra.");
    }

}
