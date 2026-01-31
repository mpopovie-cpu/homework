package ru.otus.java.basic;

    public abstract class Animal {

        private String name ;
        private int runSpeed ;
        private int swimSpeed ;
        private int stamina ;
        private boolean isTired = false ;
        private AnimalType type ;

        public Animal(String name , int runSpeed , int swimSpeed , int stamina , AnimalType type ) {
            this.name = name ;
            this.runSpeed = runSpeed ;
            this.swimSpeed = swimSpeed ;
            this.stamina = stamina ;
            this.type = type ;
        }

        public String getName() {
            return name ;
        }

        public int getRunSpeed() {
            return runSpeed ;
        }

        public int getSwimSpeed() {
            return swimSpeed ;
        }

        public int getStamina() {
            return stamina ;
        }

        public AnimalType getType() {
            return type ;
        }

        public void reduceStamina(int value ) {
            stamina -= value ;
        }

        public void setTired() {
            isTired = true ;
        }

        public abstract int run(int distance );
        public abstract int swim(int distance );

        public void info() {
            System.out.println("Name : " + name );
            System.out.println("Stamina : " + stamina );
            System.out.println("Tired : " + isTired );
            System.out.println();
        }
    }


