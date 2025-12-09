import java.util.Scanner;

public class Main {

    private final static Scanner scanner = new Scanner(System.in);

    private final static PetMachine petMachine = new PetMachine();
    public static void main(String[] args){

        var option = -1;

        do {
            System.out.println("===Escolha uma das opções===");
            System.out.println("1 - Dar banho no pet");
            System.out.println("2 - Abastecer a maquina com água");
            System.out.println("3 - Abastecer a maquina com shampoo");
            System.out.println("4 - Verificar água da maquina");
            System.out.println("5 - Verificar shampoo da máquina");
            System.out.println("6 - Verificar se tem pet no banho");
            System.out.println("7 - Colocar pet na máquina");
            System.out.println("8 - Retirar pet da máquina");
            System.out.println("9 - Limpar máquina");
            System.out.println("0 - Sair");


            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("Opção inválida!");
                continue;
            }
            try {
                option = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida! Digite um número.");
                continue;
            }

            switch (option){
                case 1 -> petMachine.takeShower();
                case 2 -> setWater();
                case 3 -> setShampoo();
                case 4 -> verifyWater();
                case 5 -> verifyShampoo();
                case 6 -> checkIfHasPetInMachine();
                case 7 -> setPetInPetMachine();
                case 8 -> petMachine.removePet();
                case 9 -> petMachine.wash();
                case 0 -> System.exit(0);
                default -> System.out.println("opção inválida!");
            }
        }while (option != 0);
    }
    

        private static void setWater(){
            System.out.println("Tentando colocar água na máquina");
            petMachine.addWater();
        }
          private static void setShampoo(){
            System.out.println("Tentando colocar shampoo na máquina");
            petMachine.addShampoo();
        }
            private static void verifyWater(){
            var amount = petMachine.getWater();
            System.out.println("A máquina está no momento com " +amount +" Litro(s) de água");
        }

        private static void verifyShampoo(){
            var amount = petMachine.getShampoo();
            
            System.out.println("A máquina está no momento com " +amount +" Litro(s) de shampoo");
        }

        private static void checkIfHasPetInMachine(){
            var hasPet = petMachine.hasPet();
            System.out.println(hasPet ? "Tem pet na máquina": "Não tem pet na máquina");
        }

    public static void  setPetInPetMachine(){
        var name = "";
        while (name == null || name.isEmpty()){
            System.out.println("Informe o nome do pet");
            name = scanner.nextLine();
        }
        var pet = new Pet(name);

        boolean placed = petMachine.setPet(pet);
        if (placed) {
            System.out.println("O pet " + pet.getName()+ " foi colocado na máquina");
        } else {
            System.out.println("Não foi possível colocar o pet na máquina.");
        }
    }
}