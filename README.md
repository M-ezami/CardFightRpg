# CardFightRpg — Current Status

A libGDX/Java card-battler. This doc is a snapshot of what's actually wired up
and working vs. what's scaffolding, dead code, or still a stub — organized by
subsystem. It replaces the old architecture-notes README (kept below as
"Architecture notes & ground rules").

Entry point: `GdxGame` → `GameScreen` (press SPACE) → `CombatScreen`.

## Boot flow

- `GdxGame.create()` builds `Assets`, `MonsterAsset`, and a `GdxGame`-level `EventBus`, then shows `GameScreen`.
- `GameScreen` waits for SPACE, then builds a `Player`, one `Opponent` (`EasyEnemy`), a `GameState`, and hands off to `CombatScreen`.
- `CombatScreen` builds the `Stage`, `BoardView`, `GameSystems`, and `GameInput`, and sets the stage as the input processor.
- There is currently only one combat encounter possible per run — no win/loss handling, no return to `GameScreen`, no second round.

## Game state (`data/`)

- `GameState` holds the `Player`, the `Opponent` list, selected cards, and `RoundPhase`. Views read from it; nothing currently writes to `roundPhase` except the default.
- **Dead code:** `GameState.start()/get()/end()` implement a static singleton, but `start()` never assigns `instance`, and nothing in the active code path calls `start()` or `get()` — `GameScreen` just does `new GameState(player, opponents)` and threads the instance through constructors instead. The singleton accessors are unused and `get()` would throw if called.
- `Cards` manages hand/draw pile/discard pile/deck plus two "temp field" lists for spells played onto the field. Draw/discard/reshuffle logic is implemented and looks functional, including the empty-hand edge case. Lots of leftover `System.out.println` debug logging.

## Cards (`cards/`, `data/Cards.java`)

- `Card` interface + `AbstractCard` → `MonsterCard` / `SpellCard` is the hierarchy, and it's in decent shape.
- `MonsterCard` just wraps a `Monster`. Only one concrete card: `SimpleMonsterCard`.
- `SpellCard` holds a list of `Effect`s and can report `isOverMultipleRounds()`. Concrete spells: `FireCard`, `SlowBurn`, `MonsterGainDamageCard`, `OpponentSkipTurn`, plus a stray `SingleEnemyTarget` card class that duplicates the name of a targeting class (confusing but separate).
- **Not implemented:** there's no code path that actually *applies* a spell's effects to a target. `SpellCard.emitEffects(...)` exists only as a commented-out method, and `Effect.apply(...)` is likewise commented out. Playing a spell currently cannot do anything beyond existing as data.
- `Player.playCard()` spends mana and discards — that's the only "playing a card" logic that runs today, and nothing currently calls it either.

## Entities (`enitites/`)

- `Targatable` (base for anything that can take damage/be targeted) → `Monster` → `Opponent`/implicitly `Player`. Health, position, `contains()` hit-testing all implemented.
- `Player`: fixed deck (`setupPlayerDeck()`), one starting `SimpleMonster`, mana pool (max 3). Functional as a data holder.
- `Monster`: abstract, has damage/targeting-strategy fields and `MonsterEffect` turn hooks (`onStartTurn`, `onEndTurn`, `onAttack`, `onBeingAttacked`) — all four hooks are empty bodies, no behavior yet.
- `Opponent`: adds AI effect selection (`getRandomEffect()` — weighted random pick from an abstract `createEffectPool()`) and rendering (`draw()`). `EasyEnemy` is the only concrete opponent.
- Nothing currently calls `getRandomEffect()` or any `onAttack`/`onBeingAttacked` hook — enemy "AI" is defined but not driven by anything yet.

## Effects & targeting (`effects/`, `target/`)

### How a card is *supposed* to go from data to a game effect

```
SpellCard ──holds──> List<Effect>
Effect    ──holds──> TargetingStrategy (+ optional MultipleRoundsEffect)
Effect.apply(state, selectedTarget)          [COMMENTED OUT — see below]
  └─ targetingStrategy.getTargets(state, selectedTarget)  → List<Targatable>
       └─ for each target: effect.applyEffectToTarget(target, state)
            └─ if isOverMultipleRounds(): defer via MultipleRoundsEffect.subscribe(...)
               else: apply immediately
```

A `MonsterCard` is simpler — it just carries a `Monster` and gets dropped onto
the field; there's no `Effect`/`TargetingStrategy` involved for monsters.

### `Effect` hierarchy

- `Effect` (abstract): holds `amount`, a `TargetingStrategy`, and an optional `MultipleRoundsEffect`. `isOverMultipleRounds()` is just `multipleRoundsEffect != null`.
- `DamageEffect extends Effect`: adds its own `damageAmount` field and calls `target.takeDamage(damageAmount)`.
- `MonsterBuff extends Effect` (abstract) → `MonsterDamageBuff`: casts the target to `Monster` and calls an abstract `applyMonsterBuff(Monster)`.
- `MultipleRoundsEffect`: not an `Effect` itself — it's a little re-firing helper. `subscribe(Runnable action)` wraps `action` in an `EventListener<EnemyTurnStartEvent>`, runs it once per `EnemyTurnStartEvent`, and auto-unsubscribes once `turnCounter >= specifiedTurns`. This is how "deal 2 damage for 3 turns" is meant to work.

### Worked examples (as currently coded, not necessarily as intended)

- **`FireCard`**: one `DamageEffect(amount=3, SingleEnemyTarget, damageAmount=3)` — deals 3 damage once. Note `amount` and `damageAmount` are passed the same value here but are genuinely two separate fields on `Effect`/`DamageEffect`; only `damageAmount` is ever actually applied, `amount` is just used in `getDescription()`.
- **`SlowBurn`**: `DamageEffect(amount=3, SingleEnemyTarget, damagePerTurn=2, MultipleRoundsEffect(3 turns))` — the card description says "6 damage over 3 turns", which only works out (2×3=6) because of `damagePerTurn`; the `amount=3` parameter is dead weight here, unused by the damage math.
- **`MonsterGainDamageCard`**: `MonsterDamageBuff(amount=2, AllMonstersTarget, MultipleRoundsEffect(3))`. **Bug to be aware of:** `MonsterDamageBuff.applyMonsterBuff()` ignores the `amount` field entirely and hard-codes `monster.gainDamageAmount(2)` — so this card would always add +2 regardless of what amount you construct it with. Also has leftover debug `System.out.println`s.
- **`OpponentSkipTurn`**: no `Effect` at all — just a `SpellCard` with no behavior wired up yet, pure data/flavor text.
- **`SimpleMonsterCard`**: a `MonsterCard` wrapping a `SimpleMonster`, no effects/targeting involved.

### Targeting strategies — mostly stubs

`TargetingStrategy` is a 3-method interface: `getTargets(GameState)`,
`isValidTarget(Targatable)`, `requiresTarget()`. Implementations:

| Strategy | Package | `getTargets()` | `isValidTarget()` | Status |
|---|---|---|---|---|
| `PlayerTarget` | `target/enemy` | returns `List.of(state.getPlayer())` | `instanceof Player` | **Actually implemented** |
| `SingleFriendlyTarget` | `target/cardRelated` | `List.of()` (stub) | `instanceof Monster` | half-stub |
| `AllMonstersTarget` | `target/cardRelated` | `List.of()` (stub) | always `true` | half-stub |
| `SingleEnemyTarget` | `cards/SpellCards` | `List.of()` (stub) | always `false` | pure stub |
| `PlayerOrMonsterTarget`, `AllEnemysTarget` | `target/enemy`, `target/cardRelated` | — | — | **empty files**, no class body, not even implementing `TargetingStrategy` yet |

**Gotcha worth knowing about:** there are *two* classes both named
`SingleEnemyTarget` in different packages —
`cards.SpellCards.SingleEnemyTarget` (a stub that always returns no/invalid
targets) and `target.cardRelated.SingleEnemyTarget` (an empty file). `FireCard`
and `SlowBurn` import the one in `cards.SpellCards` because that's the
unqualified name that resolves in their package — easy to grab the wrong one
if you add a new import elsewhere.

### Why none of this runs yet

`Effect.apply(GameState, Targatable)` — the one method that would walk a
`TargetingStrategy` and call `applyEffectToTarget` on each resulting target —
exists only as a commented-out block in `Effect.java`. Nothing calls
`applyEffectToTarget` directly either. So today: a `SpellCard` can hold fully
constructed `Effect`s with real damage numbers and turn counts, but there is
no code path that resolves its targets and actually applies them to
`GameState`. Same for `MultipleRoundsEffect.subscribe()` — it's never called,
and even if it were, `EnemyTurnStartEvent` is itself never `emit()`'d
anywhere, so the re-fire mechanism has no trigger yet either.

## Events (`events/`)

- `EventBus` (singleton-ish, `getInstance()`) + `EventListener` is a simple pub/sub, implemented and reasonably clean.
- Event types exist for most of the intended flow: `MonsterCardPlayedEvent`, `SpellCardPlayedEvent`, `FightEvent`, `EnemyDiedEvent`, `DiscardEvent`, `ChooseCardsToDiscardEvent`, phase events (`PlayerTurnBeginEvent`, `EnemyTurnStartEvent`, `MonsterPlayedEvent`).
- **Nobody subscribes to anything right now.** Every `eventBus.subscribe(...)` call in the codebase lives in commented-out code (`Hud`, `AnimationDirector`) except `MultipleRoundsEffect`'s internal use. Every `eventBus.emit(...)` call also lives in commented-out code (old `Hud`). So the event bus is wired and testable in isolation, but nothing in the live game currently emits or reacts to a gameplay event.
- Two parallel `RoundPhase` enums exist conceptually as one (`events/utilities/RoundPhase`), used by `GameState`, but nothing drives phase transitions.

## Input handling (`input/` legacy vs `inputs/` active — mid-migration)

This is the area you were just actively editing (per git status) and it's genuinely two systems:

- **`input/` (legacy, fully commented out):** `InputHandler`, `InputRouter`, `FightInputHandler`, `SpellPhaseInputHandler`, `MonsterPhaseInputHandler`, `DiscardInputHandler`, `EnemyTurnInputHandler` — a whole per-`RoundPhase` `InputMultiplexer` design. Every file's content is commented out top to bottom. This is the old approach described in the "architecture notes" section below ("there are different input handlers and we have an input router..."). It is not compiled into anything live, just kept for reference.
- **`inputs/` (active, new): a per-Actor-type controller map.**
  - `GameInput` registers one `Controller` per `Actor` subclass (`CardView` → `CardController`, `MonsterView` → `MonsterController`) and dispatches `touchDown`/`touchDragged`/`touchUp` on the `Stage` by looking up `event.getTarget().getParent().getClass()` in that map.
  - `CardController`: drag works (lifts the card 100px on pick-up, follows the pointer, snaps back to its start position on release). **It never emits a `MonsterCardPlayedEvent`/`SpellCardPlayedEvent` or calls into `CardSystem`** — dropping a card anywhere just resets it to its original slot. So cards can be picked up and dragged but not actually *played* yet.
  - `MonsterController`: all three methods are empty stubs — monster-side input (e.g. dragging a monster to attack) isn't implemented at all.
  - `CardSystem` (in `systems/`) is essentially empty — its one method (`getValidTargets`) is commented out, and `CardController`'s call to it is also commented out.

**Net effect:** you can currently drag a card around the hand and watch it snap back. Nothing else in the input → effect → state → view loop is connected yet.

## Views & rendering (`view/`, `ui/`)

- View hierarchy matches the architecture notes: `BoardView` (root) → `OpponentView`, `MonsterFieldView`, `HandView` → `CardView`/`MonsterView`. All read from `GameState`-derived lists passed in at construction time.
- `BoardView.highlight(List<Targatable>)` exists but is an empty stub (meant for showing valid spell targets — referenced, commented-out, in `CardController`).
- `CardView` rendering (title/description/art layout) is implemented.
- `MonsterFieldView` is only 22 lines — minimal, likely just a `ContainerView` wrapper, not fleshed out.
- **`Hud` and `AnimationDirector` are entirely commented out and not instantiated anywhere in the active code.** There is no on-screen health/mana bar, no turn banner, no phase button, no attack/hurt/death animation triggering right now, despite fairly complete-looking implementations sitting dormant in those two files.

## Systems (`systems/`)

- `GameSystems` is just a container holding a `CardSystem`.
- `CardSystem` is a near-empty placeholder (see Input section) — this is meant to be the "one system owns state mutation for an event" piece described in the architecture notes, but it doesn't yet react to any event or mutate any state.

## Summary: what actually works end-to-end today

- Boot → start combat → render the board, hand of cards, monster field, opponent.
- Drag a card in your hand (it snaps back on release).
- Deck/hand/discard/draw bookkeeping (`Cards`) if something were to call it.

## What's stubbed, dead, or disconnected

| Area | State |
|---|---|
| `input/` package | 100% commented out, superseded by `inputs/` |
| `GameState` singleton accessors | dead, `start()` is a no-op bug |
| Playing a card (monster or spell) | no event emitted on drop, no listener would catch it anyway |
| `CardSystem` | empty |
| `Effect.apply()` / `SpellCard.emitEffects()` | commented out — effects can't be applied to a target |
| `MonsterController` | empty stub |
| Event bus subscribers | none active — bus works, nothing listens |
| `Hud` | fully commented out, not instantiated |
| `AnimationDirector` | fully commented out, not instantiated |
| Opponent AI (`getRandomEffect`, turn hooks) | defined, never invoked |
| Round phase transitions | enum exists, nothing changes `GameState.roundPhase` |
| Win/loss, multiple encounters | not implemented |

---

## Architecture notes & ground rules

(Original design intent, kept from the previous README — still the target shape even though most of it isn't load-bearing yet.)

### General architecture
- We read and write to `GameState`.
- Views only read from it — they're the visual representation of `GameState`.
- Almost everything except views is a data class or a system.
- The whole architecture is meant to be event-driven.
- Be careful about what counts as an event — e.g. a "hand changed" event shouldn't be an event; `HandView` should just read from `GameState` → deck and refresh itself continuously.

### Views
- `BoardView` is the parent view.
- `BoardView` gets its sizes from `BoardLayout` (hardcoded board-split sizes).
- `BoardView` draws/updates all other views — it calls into smaller section views like `HandView`.
- Hierarchy: `BoardView` → `HandView` → `CardView`, `BoardView` → `MonsterFieldView` → `MonsterView`.
- All of them read from `GameState`.

### Systems
- One system owns the state-mutation responsibility for a given event.
- `CardSystem`/card-play flow is meant to be the reference example: a system reacts to a "card played" event and reads/modifies `GameState`. (Not implemented yet — see status above.)

### Input handling
- Originally: different input handlers per round phase, switched by an `InputRouter` based on game stage. Noted in the original README as "kind of bullshit, not sure, rolling with it for now" — and it has since been replaced by the per-Actor-type `inputs/` controller approach described above.

### Possible improvements
- Clearer separation between phases — maybe a dedicated controller per phase, revisited now that input is per-actor-type instead.
