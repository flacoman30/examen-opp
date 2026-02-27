
package covid_test;
public class COVID_TEST {
      private double estatura;
         private String enfermedad;
           private int edad;
               private int peso;
   public String  getEnfermedad(){
       return enfermedad; 
   }
    public void setEnfermedad(String valor){   
       enfermedad = valor;
}    
    public double getEstatura(){
        return estatura;
    }
    public void setEstatura (double valor){
        estatura = valor;
    }
    public int getEdad(){
        return edad;
}
     public void setEdad(int valor){
        edad = valor;   
     }
    public int getPeso(){
        return peso;
}
     public void setpeso(int valor){
        peso = valor;  
     }
public void imprimirDatos(){
    System.out.println("enfermedades cronic" + enfermedad);
    System.out.println("estatura" + estatura);
    System.out.println("edad" + edad);
    System.out.println("peso" + peso);
}
public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            Persona persona = new Persona();
            persona.setenfermedad("no");
            persona.setestatura("176");
            persona.setedad(65);
            persona.setpeso("45k");
            persona.imprimirDatos();
}
}
}