package ru.otus.java.basic;

public class Dog extends Animal {

    public Dog(String name , int runSpeed , int swimSpeed , int stamina ) {
        super(name , runSpeed , swimSpeed , stamina , AnimalType.DOG );
    }

    @Override
    public int run(int distance ) {

        if (getStamina() < distance ) {
            setTired();
            System.out.println(getName() + " got tired while running ");
            return -1 ;
        }

        reduceStamina(distance );
        int time = distance / getRunSpeed();
        System.out.println(getName() + " runned " + distance + " meters ");
        return time ;
    }

    @Override
    public int swim(int distance ) {

        int needStamina = distance * getType().getSwimCost();

        if (getStamina() < needStamina ) {
            setTired();
            System.out.println(getName() + " got tired while swimming ");
            return -1 ;
        }

        reduceStamina(needStamina );
        int time = distance / getSwimSpeed();
        System.out.println(getName() + " swamed " + distance + " meters ");
        return time ;
    }
}
