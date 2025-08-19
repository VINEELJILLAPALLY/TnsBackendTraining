package com.kprit.tns.backendtrainig.oopsdemo;

// Base class
class Kprit {
    public Kprit() {   // constructor
        System.out.println("Kprit is affiliated to JNTU");
    }

    public void kprc() {
        System.out.println("KPRC is affiliated to OU");
    }
}

// Derived class from Kprit
class Branch extends Kprit {
    public void cse() {
        System.out.println("Computer Science Department");
    }

    public void csd() {
        System.out.println("Data Science Department");
    }
}

// Derived class from Branch
class Student extends Branch {
    public void name() {
        System.out.println("Vineel");
    }

    public void roll() {
        System.out.println("22RA1A6762");
    }
}

