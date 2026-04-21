public class PrototipoLM extends CocheDeCarreras{

    private boolean sistemaHibrido ;
    public  PrototipoLM(boolean sistemaHibrido,String marca,String modelo,int velocidadMaxima ){
        this.sistemaHibrido=sistemaHibrido;
        super(marca, modelo, velocidadMaxima);

    }

    public void setSistemaHibrido(boolean sistemaHibrido) {
        this.sistemaHibrido = sistemaHibrido;
    }

    @Override
    public void competir(){
      if (sistemaHibrido  ){
          System.out.println("El prototipo :" + getMarca() +" "+ "modelo: "+getModelo()+" utiliza motor Hibrido");
      }
      else {
          System.out.println("El prototipo :" + getMarca() +" "+ "modelo: "+getModelo()+" utiliza motor de combustion");


      }

    }


}
