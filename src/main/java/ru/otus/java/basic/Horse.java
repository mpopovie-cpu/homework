package ru.otus.java.basic;

public class Horse extends Animal {

    public Horse(String name , int runSpeed , int swimSpeed , int stamina ) {
        super(name , runSpeed , swimSpeed , stamina , AnimalType.HORSE );
    }

    @Override
    public int run(int distance ) {

        if (getStamina() < distance ) {
            setTired();
            System.out.println(getName() + " is exhausted ");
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
            System.out.println(getName() + " is too tired to swim ");
            return -1 ;
        }

        reduceStamina(needStamina );
        int time = distance / getSwimSpeed();
        System.out.println(getName() + " swamed " + distance + " meters ");
        return time ;
    }
}
