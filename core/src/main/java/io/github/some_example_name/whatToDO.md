# This week's plan

Goal: get one full vertical slice working — play a spell card → effect
resolves against a real target → state mutates → view/UI reflects it.

## Day 1 — Make targeting strategies real
- Real `SingleEnemyTarget` that returns live opponents from `GameState`, not `List.of()`.
- Fix the duplicate-name gotcha: two `SingleEnemyTarget` classes exist in different packages (`cards.SpellCards` and `target.cardRelated`) — pick one, delete the other.

## Day 2 — Wire `Effect.apply()`
- Un-comment and finish it: resolve targets via the strategy, loop, call `applyEffectToTarget`, branch into `MultipleRoundsEffect.subscribe()` when needed.

## Day 3 — Make dropping a card do something
- In `CardController.touchUp`, detect a valid drop and emit `SpellCardPlayedEvent`/`MonsterCardPlayedEvent` instead of just snapping back.
- Add a listener (in `CardSystem`) that reacts to those events: spend mana, discard, apply the spell's effects or add the monster to the field.
- Make sure the discard step redraws the same number of cards that were discarded, back up to hand size.

## Day 4 — `MonsterController` + fighting
- Implement drag-monster-onto-opponent → emit `FightEvent` → a listener that deals damage both ways and checks `EnemyDiedEvent`.

## Day 5 — Round phases
- Drive `GameState.roundPhase` through the correct order: `SPELL_PHASE → MONSTER_PHASE → FIGHT_PHASE → DISCARD_PHASE → ENEMY_TURN`.
- Emit `PlayerTurnBeginEvent`/`EnemyTurnStartEvent` along the way — this also unblocks `MultipleRoundsEffect`, which already listens for `EnemyTurnStartEvent` but nothing emits it yet.

## Day 6 — Bring UI feedback back
- Un-comment and reconnect `Hud` (health/mana bars, phase button — make sure it shows the current phase correctly) and `AnimationDirector` (hurt/attack/death) into `CombatScreen`, subscribed to the events from days 3–5.

## Day 7 — Bug pass + polish
- Fix `MonsterDamageBuff` ignoring its `amount` param (hard-codes +2).
- Clean out leftover `System.out.println`s in `Cards`/`MonsterDamageBuff`.
- Decide whether the dead `GameState.start()/get()/end()` singleton should just go.
- Play through the full loop a few times and see what breaks.
