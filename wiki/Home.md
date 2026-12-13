# Dragon Kingdom: Battle of the Realms

This Assignment 4 project adapts my Assignment 3 Java console game into a browser game. The original Java source is in `original-java/Samuel_Java_3`. The playable browser version is in `warsim-battle`.

## How to play

Pick a dragon, elemental power, and magic ward. Each round, choose Spark, Surge, or Ancient Fury. Stronger attacks can deal more damage but are harder to land. Your rival responds if it survives. Health bars and the battle journal show the fight as it happens. Use **Play Again** to set up a fresh duel.

## Comparing the two versions

| Java console game | Browser adaptation |
| --- | --- |
| `DragonKingdom.java` runs setup, turns, and replay | `game.js` handles selections, turns, and the replay button |
| Dragon, power, and ward subclasses define stats and combat behavior | `rules.js` stores those stats and resolves attacks |
| `RealmDisplay.java` prints menus and combat messages | HTML and CSS display the arena, health bars, and battle journal |
| `RuneReader.java` validates numbered input | Select menus and buttons offer valid choices, and the rules check attack values |

The browser version adds a graphical arena and an optional synthesized music loop.
