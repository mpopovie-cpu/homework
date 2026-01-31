package ru.otus.java.basic;

public class Main {

    public static void main(String[] args) {

        Animal cat = new Cat("Barsik" , 5 , 30 );
        Animal dog = new Dog("Rex" , 6 , 3 , 50 );
        Animal horse = new Horse("Spirit" , 10 , 4 , 80 );

        cat.run(20 );
        cat.swim(5 );
        cat.info();

        dog.run(15 );
        dog.swim(10 );
        dog.info();

        horse.run(40 );
        horse.swim(10 );
        horse.info();
    }
}
