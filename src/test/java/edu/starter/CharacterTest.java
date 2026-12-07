package edu.starter;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CharacterTest {
    @Test
    void FreshStartedFighter() {
        Character unit = new Fighter("Fighter");
        assertEquals("Fighter", unit.getName());
        assertEquals(100, unit.getHP());
        assertEquals(100, unit.getMaxHP());
        assertEquals(10, unit.getAttackDamage());
        assertEquals(5, unit.getResources());
        assertEquals(10, unit.getMaxResources());
        assertEquals(5, unit.getDefenceHP());

    }

    @Test
    void FreshStartedGuardian() {
        Character unit = new Guardian("Gaurdian");
        assertEquals("Gaurdian", unit.getName());
        assertEquals(130, unit.getHP());
        assertEquals(130, unit.getMaxHP());
        assertEquals(8, unit.getAttackDamage());
        assertEquals(3, unit.getResources());
        assertEquals(10, unit.getMaxResources());
        assertEquals(7, unit.getDefenceHP());
    }

    @Test
    void FreshStartedAssassin() {
        Character unit = new Assassin("Assassin");
        assertEquals("Assassin", unit.getName());
        assertEquals(80, unit.getHP());
        assertEquals(80, unit.getMaxHP());
        assertEquals(12, unit.getAttackDamage());
        assertEquals(7, unit.getResources());
        assertEquals(10, unit.getMaxResources());
        assertEquals(5, unit.getDefenceHP());

    }

    @Test void guardianDefenseBlocksSeven() {
        // Arrange
            Character unit = new Guardian("gaurdian");
            unit.Defend();
            unit.takeDamage(10);
            assertEquals(127, unit.getHP());
    }


    @Test void AssassinDefenceBlocksFive() {
        Character unit = new Assassin("Assassin");
        unit.Defend();
        unit.takeDamage(10);
        assertEquals(75, unit.getHP());
    }

    @Test void GaurdianHPdoesntGoPastZero(){
        Character unit = new Guardian("gaurdian");
        unit.takeDamage(200);
        assertEquals(0, unit.getHP());
    }

    @Test void AssassinHealingDontGoPastMaxHP(){
        Character unit = new Assassin("Assassin");
        unit.takeDamage(10);
        Reward.GiveReward(unit, Reward.HEAL);
        assertEquals(80, unit.getHP());
    }

    @Test
    void guardianAttackAfterPower() {
        Character unit = new Guardian("Guardian"); // arrange
        Reward.GiveReward(unit, Reward.UPGRADE_ATTACK); // act
        assertEquals(10, unit.getAttackDamage()); // assert: 8 + 2
    }

    @Test void SuperDealsFifteenAndCostThreeResources(){
        Character unit = new Fighter("Fighter");
        Character unit2 = new Enemy("Enemy", 50);
        unit.Special(unit2, 3, 15);
        assertEquals(35, unit2.getHP());
        assertEquals(2, unit.getResources());
    }

    @Test
    void SecondSpecialIsRejectedWithoutSpendingResourcesOrLosingTheTurn() {
        Character player = new Fighter("Fighter");
        Character enemy = new Enemy("Enemy", 30);
        assertTrue(player.Special(enemy, 3, 15));
        assertEquals(2, player.getResources());
        assertEquals(15, enemy.getHP());

        assertFalse(player.Special(enemy, 3, 15));
        assertEquals(2, player.getResources());
        assertEquals(15, enemy.getHP());

    }

    @Test
    void firstEnemyAndSecondEnemyTakesDamageSepratly() {
        Character first = new Enemy("First", 30);
        first.takeDamage(10);
    
        Character second = new Enemy("Second", 45);
        assertEquals(20, first.getHP());
        assertEquals(45, second.getHP());
    
        second.takeDamage(5);
        assertEquals(40, second.getHP());
        assertEquals(20, first.getHP());
    }

    


    @Test void FighterDamageTakenBoundries(){
        Character unit = new Fighter("Fighter");
        unit.takeDamage(99);
        assertEquals(unit.getHP(), 1);

        Character unit2 = new Fighter("Fighter2");
        unit2.takeDamage(100);
        assertEquals(unit2.getHP(), 0);

        Character unit3 = new Fighter("Fighter3");
        unit3.takeDamage(101);
        assertEquals(unit3.getHP(), 0);
    }


    @Test void GuardianDamageTakenBoundries(){
        Character unit = new Guardian("Guardian");
        unit.takeDamage(129);
        assertEquals(unit.getHP(), 1);

        Character unit2 = new Guardian("Guardian2");
        unit2.takeDamage(130);
        assertEquals(unit2.getHP(), 0);

        Character unit3 = new Guardian("Guardian3");
        unit3.takeDamage(131);
        assertEquals(unit3.getHP(), 0);
    }
    
    @Test void AssassinDamageTakenBoundries(){
        Character unit = new Assassin("Assassin");
        unit.takeDamage(79);
        assertEquals(unit.getHP(), 1);

        Character unit2 = new Assassin("Assassin2");
        unit2.takeDamage(80);
        assertEquals(unit2.getHP(), 0);

        Character unit3 = new Assassin("Assassin3");
        unit3.takeDamage(81);
        assertEquals(unit3.getHP(), 0);
    }
    
    @Test void EnemyDamageTakenBoundries(){
        Character unit = new Enemy("Enemy", 30);
        unit.takeDamage(29);
        assertEquals(unit.getHP(), 1);

        Character unit2 = new Enemy("Enemy2", 30);
        unit2.takeDamage(30);
        assertEquals(unit2.getHP(), 0);

        Character unit3 = new Enemy("Enemy3", 30);
        unit3.takeDamage(31);
        assertEquals(unit3.getHP(), 0);
    }
    
    @Test void MetamorphicPowerUpgrade(){
        Character before = new Guardian("before");
        Character upgraded = new Guardian("upgraded");
        Reward.GiveReward(upgraded, Reward.UPGRADE_ATTACK);
        assertEquals(before.getAttackDamage() + 2, upgraded.getAttackDamage());
        assertEquals(before.getMaxHP(), upgraded.getMaxHP());
    }

}
