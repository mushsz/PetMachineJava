public class PetMachine {

    private boolean clean = true;

    private int water = 30;

    private int shampoo= 10;

    private Pet pet;


    public void takeShower(){
        if (this.pet == null){
            System.out.println("Coloque o pet na maquina para iniciar o banho!");
            return;
        }

        this.water -= 10;
        this.shampoo -= 2;
        pet.setClean(true);
        System.out.println("O pet " + pet.getName() + " está limpo");
    }

    public void addWater(){
        if (water == 30){
            System.out.println("A capacidade de água da maquina está no máximo");
            return;
        }

        water += 2;
    }
      public void addShampoo(){
        if (shampoo == 10){
            System.out.println("A capacidade de shampoo da maquina está no máximo");
            return;
        }

        shampoo += 2;
}

public int getWater(){
    return water;
}
    public int getShampoo(){
        return shampoo;
    }

    public boolean hasPet(){
        return pet != null;
    }


    public boolean setPet(Pet pet){
        if (!this.clean){
            System.out.println("A máquina está suja, para colocar pet é necessário limpa-la!");
            return false;
        }
        if (hasPet()){
            System.out.println("O pet "+ this.pet.getName() +" está na máquina neste momento!");
            return false;
        }
        this.pet = pet;
        return true;
    }

    public void removePet(){
        if (!hasPet()){
            System.out.println("Não há pet na máquina para remover!");
            return;
        }

        this.clean = this.pet.isClean();

        System.out.println("O pet " + this.pet.getName() + " foi tirado da máquina!");
        this.pet = null;
    }

    public void wash(){
        this.water -= 10;
        this.shampoo -= 2;
        this.clean = true;
        System.out.println("A maquina está limpa!");
    }

}
