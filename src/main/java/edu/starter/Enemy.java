package edu.starter;


public class Enemy extends Character {

    public Enemy(String name, int HP){
        super(name, HP, 0, false, 0, 10, 100, 5);

    }
    boolean Action(Character opponent){
        return super.Action(opponent, 1);
    }
}
