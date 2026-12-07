# Week 4 Test Oracle

The homework’s Standard and Striker profiles are called Fighter and Assassin in JavaBattle. T01–T11 refer to Part B of the homework. The name, maximum HP, and resource assertions also use JavaBattle’s character profiles and constructor contract.

| JUnit test | Written requirement | Test setup | Expected result |
| --- | --- | --- | --- |
| `FreshStartedFighter` | **T01.** A fresh Standard combatant starts with 100 HP, 10 basic attack damage, and 5 defense. | Create a Fighter named `Fighter`. | Name `Fighter`, HP 100, max HP 100, basic attack 10, resources 5, max resources 10, defense 5. |
| `FreshStartedGuardian` | **T02.** A fresh Guardian starts with 130 HP, 8 basic attack damage, and 7 defense. | Create a Guardian named `Gaurdian`. | Name `Gaurdian`, HP 130, max HP 130, basic attack 8, resources 3, max resources 10, defense 7. |
| `FreshStartedAssassin` | **T03.** A fresh Striker starts with 80 HP, 12 basic attack damage, and 5 defense. | Create an Assassin named `Assassin`. | Name `Assassin`, HP 80, max HP 80, basic attack 12, resources 7, max resources 10, defense 5. |
| `guardianDefenseBlocksSeven` | **T04.** Guardian defense absorbs 7 damage from the next hit. | Defend at 130 HP, then take a hit for 10. | 127 HP (130 − 3). |
| `AssassinDefenceBlocksFive` | **T05.** Striker defense absorbs 5 damage from the next hit. | Defend at 80 HP, then take a hit for 10. | 75 HP (80 − 5). |
| `GaurdianHPdoesntGoPastZero` | **T06.** Damage has a lower HP bound of 0. | Deal 200 damage to a Guardian at 130 HP. | 0 HP. |
| `AssassinHealingDontGoPastMaxHP` | **T07.** The heal reward restores up to 25 HP, capped at maximum HP. | Give the heal reward to an Assassin at 70 HP. | 80 HP. |
| `guardianAttackAfterPower` | **T08.** One Power reward adds 2 to basic attack damage. | Give one attack upgrade to a fresh Guardian. | Basic attack damage rises from 8 to 10. |
| `SuperDealsFifteenAndCostThreeResources` | **T09.** A Special costs 3 resources and deals 15 damage. | Use Special with a Fighter at 5 resources against an enemy at 50 HP. | Fighter has 2 resources and the enemy has 35 HP. |
| `SecondSpecialIsRejectedWithoutSpendingResourcesOrLosingTheTurn` | **T10.** A Special requires at least 3 resources. A rejected attempt lets the player choose another action. | Use Special twice with a Fighter starting at 5 resources against an enemy at 30 HP. | The first call returns `true`, leaving 2 resources and 15 enemy HP. The second returns `false`, with 2 resources and 15 enemy HP still recorded. |
| `firstEnemyAndSecondEnemyTakesDamageSepratly` | **T11.** Each enemy has independent HP and starts at its own specified value. | Deal 10 damage to a 30 HP enemy, create a 45 HP enemy, then deal 5 damage to the second enemy. | When the second enemy is created, the enemies have 20 and 45 HP. After the second hit, they have 20 and 40 HP. |
| `FighterDamageTakenBoundries` | **Part C, HP bound.** Damage below current HP leaves the difference. Damage equal to or greater than current HP leaves 0. | Hit separate Fighters starting at 100 HP for 99, 100, and 101 damage. | 1, 0, and 0 HP, respectively. |
| `GuardianDamageTakenBoundries` | **Part C, HP bound.** Damage below current HP leaves the difference. Damage equal to or greater than current HP leaves 0. | Hit separate Guardians starting at 130 HP for 129, 130, and 131 damage. | 1, 0, and 0 HP, respectively. |
| `AssassinDamageTakenBoundries` | **Part C, HP bound.** Damage below current HP leaves the difference. Damage equal to or greater than current HP leaves 0. | Hit separate Assassins starting at 80 HP for 79, 80, and 81 damage. | 1, 0, and 0 HP, respectively. |
| `EnemyDamageTakenBoundries` | **Part C, HP bound.** Damage below current HP leaves the difference. Damage equal to or greater than current HP leaves 0. | Hit separate enemies starting at 30 HP for 29, 30, and 31 damage. | 1, 0, and 0 HP, respectively. |
| `StarterTest.clampingIsCorrect` | **`Checks.within` contract.** A value above the upper bound returns the upper bound. | Clamp 12 to the range 0–10. | Returns `10`. |
| `StarterTest.missingNumberIsRejected` | **`ConsoleChoice.read` contract.** A line that cannot be parsed as an integer returns `-1`. | Read `abc` with allowed choices 1–4. | Returns `-1`. |

The T10 test calls `Special()` directly. Verifying that the player gets another choice before the enemy acts requires an encounter-level assertion.
