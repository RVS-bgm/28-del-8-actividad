public class Ejercicio1 {
    public static void main(String[] args) {


        for(  int i = 1; i <21; i++){
            //para que sea hasta el 20

            if(i % 15 == 0){
                System.out.println("FizzBuzz");
                //multiplo de 3 y 5
            } else {
                if (i % 3 == 0) {
                    System.out.println("Buzz");
                    //multiplo de 3
                } else {
                    if (i % 5 == 0){
                        System.out.println("Fizz");
                        //multiplo de 5
                    } else{
                        System.out.println(i);
                        //muestra el numero
                    }
                }
            }
        }



        for(int i =1 ; i<=20; i++){
            if(i % 3 == 0 && i % 5 ==0){
                System.out.println("FIZZBUZZ");
            } else if (i % 3 ==0){
                System.out.println("FIZZ");

            } else if (i % 5 == 0){
                System.out.println("BUZZ");
            } else{
                System.out.println(i);
            }
        }




    }
}
