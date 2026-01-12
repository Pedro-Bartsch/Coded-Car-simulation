import java.util.Scanner;

public class  Main{
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        int option;
        Car car = null;
        do{
            System.out.println("\n=====================");
            System.out.println("==Carro Java VRUM==");
            System.out.println("=====================");
            System.out.println("1 - Ligar carro");
            System.out.println("2 - Acelerar");
            System.out.println("3 - Diminuir velocidade");
            System.out.println("4 - Virar para esquerda/direita");
            System.out.println("5 - Verificar velocidade");
            System.out.println("6 - Trocar a marcha");
            System.out.println("7 - Colocar/tirar do ponto morto");
            System.out.println("8 - Sair");

            option = scanner.nextInt();

            if (option == 1){
                if (car == null){
                    car = new Car();
                }
                if (car.turnOn()){
                    System.out.println("Tschrtr.... Tschrtr.... ");
                    System.out.println("Carro ligado com sucesso VRUM! VRUM! ");                    
                } else{
                    System.out.println("Coloque o carro no ponto morto para ligar");
                }
            } else if (option == 2){
                
                if (car == null) {
                    System.out.println("O carro nem ta ligado como que tu quer andar?");
                    continue;
                }
                if (car.getGear() == 0){
                    System.out.println("Não dá para acelerar no ponto morto");
                    continue;
                }

                System.out.println("Acelerando VRUM! VRUM!");
                car.accelerate();
                
            } else if (option == 3){

                if (car == null) {
                    System.out.println("O carro nem ta ligado como que tu quer andar?");
                    continue;
                }
                if (car.getGear() == 0){
                    System.out.println("Não dá para mudar velocidade no ponto morto");
                    continue;
                }
           
                System.out.println("Diminuindo velocidade VRUM! VRUM!");
                car.deaccelerate();

            } else if (option == 4 ){

                if (car == null) {
                    System.out.println("O carro nem ta ligado como que tu quer andar?");
                    continue;
                }
                
                System.out.println("Para onde tu vai virar (esquerda/direita)?");
                String direction = scanner.next();
                if(direction.equalsIgnoreCase("Direita")){
                    System.out.println("Virando para a direita");
                    car.turn("Direita");
                } else if (direction.equalsIgnoreCase("Esquerda")){
                    System.out.println("Virando para a esquerda");
                    car.turn("Esquerda");
                } else{
                    System.out.println("Direção inválida");
                }
                

            } else if(option == 5){
                if (car == null) {
                    System.out.println("O carro nem ta ligado como que tu quer andar?");
                    continue;
                }
                int actualSpeed = car.getSpeed();
                System.out.println("Velocidade atual: "+ actualSpeed + "km/h VRUM! VRUM!");
            } else if(option == 6){
                if (car == null) {
                    System.out.println("O carro nem ta ligado como que tu quer andar?");
                    continue;
                }
                System.out.println("Digite a marcha:");
                int gear = scanner.nextInt();
                
                if (!car.changeGear(gear)){

                    System.out.println("Marcha inválida");
                } 
                System.out.printf("Trocando para a %dº marcha\n", car.getGear());
                
            } else if (option == 7){
                if (car == null) {
                    System.out.println("O carro nem ta ligado como que tu quer andar?");
                    continue;
                }

                if(car.enterNeutral()){
                    System.out.println("Carro colocado no ponto morto");
                } else if(car.getSpeed() != 0){
                    System.out.println("Pare o carro antes de colocar no ponto morto");
                } else if(car.getGear() == 0) { 
                    System.out.println("Carro já está no ponto morto");
               } else{
                    System.out.println("Não foi possível colocar no ponto morto");
               }
            
            }
        } while(option != 8);
    }
}