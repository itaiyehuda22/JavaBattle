# Mutation
before to the change all tests pass


**I changed the the Guardian defence from 7 to 5**
the tests that failed becuase of the mutation were: FreshStartedGuardian because he checks if the defence of a new gaurdian charactera is 7.
Also the guardianDefenceBlocksSeven fails becuase it checks if the guardian has recived 3 damage after blocking an attack that deals 10 damage, so if the defence is not 7 than the damage will not be 3.

after restoring the change the tests pass.
