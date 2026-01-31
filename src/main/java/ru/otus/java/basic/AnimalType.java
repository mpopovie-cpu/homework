package ru.otus.java.basic;


    public enum AnimalType {

        CAT( -1 ),
        DOG( 2 ),
        HORSE( 4 );

        private int swimCost ;

        AnimalType(int swimCost ) {
            this.swimCost = swimCost ;
        }

        public int getSwimCost() {
            return swimCost ;
        }
    }

