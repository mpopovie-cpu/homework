package ru.otus.java.basic;

public class Cat extends Animal {

    public Cat(String name , int runSpeed , int stamina ) {
        super(name , runSpeed , 0 , stamina , AnimalType.CAT );
    }

    @Override
    public int run(int distance ) {

        if (getStamina() < distance ) {
            setTired();
            System.out.println(getName() + " is too tired ");
            return -1 ;
        }

        reduceStamina(distance );
        int time = distance / getRunSpeed();
        System.out.println(getName() + " runned " + distance + " meters ");
        return time ;
    }

    @Override
    public int swim(int distance ) {
        System.out.println(getName() + " cant swim ");
        return -1 ;
    }
}
