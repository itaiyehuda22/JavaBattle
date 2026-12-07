## Usage of AI

I've asked the AI codex using GPT sol 6.2 to generate 5 suggests 5 unit test for the Character's class.
A useful test he suggested was to check whether the special attack succeeded if the character has exactly enough resources.
An over specified test was to check if the upgraded attack still reports knockout. Since Attack doesn't report about knockout and it is handled by the Action function, the test is not needed.
