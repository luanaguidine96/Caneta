public class Caneta {
   String modelo;
   String cor;
   float ponta;
   int carga;
   boolean tampada;

   void rabiscar(){
    if (this.tampada == true){
        System.out.println("estou tampada,não posso rabiscar");
    } else {
        System.out.println("rabisco");
    }
   }
   void tampar(){
    this.tampada = true;
   }

   void destampar(){
    this.tampada = false;
   }

   void status(){
    System.out.println(cor);
    System.out.println(ponta);
   }
}
