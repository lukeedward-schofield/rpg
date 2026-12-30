# RPG Console Game --- Development Roadmap

## Project Purpose

Build a Java console RPG primarily as a long-term learning project. The
goal is to improve Java skills by continuously expanding a playable
game, starting with fundamentals and introducing more advanced concepts
only when the game needs them.

The game should not depend on a large, hardcoded storyline. Its depth
should emerge from interactions between gameplay systems such as
exploration, combat, crafting, inventory, and progression.

## Design Direction

Build a **systems-driven adventure RPG** with a simple premise: an
adventurer explores an unknown region and grows stronger through
encounters and discoveries.

Core gameplay systems: - **Exploration:** Discover locations, gather
materials, and encounter enemies or random events. - **Combat:** Fight
enemies using attacks, equipment, items, and eventually special
abilities. - **Progression:** Gain experience, level up, improve stats,
and unlock stronger equipment. - **Crafting:** Turn gathered resources
into useful items. - **World simulation:** Give locations distinct
resources, enemies, and risks. - **Persistence:** Save character and
world progress so a play session can continue later.

A meaningful gameplay loop could be: gather herbs, encounter a wolf,
survive the fight, craft a healing potion, and return to the forest
better prepared. A fixed storyline is not required for this to be
engaging.

## Development Roadmap

The phases are milestones, not deadlines. Implement them incrementally,
and do not move to the next phase until the current phase is playable
and its acceptance criteria are met.

### Phase 1 --- Playable Prototype

**Java concepts:** Classes, objects, methods, loops, conditionals, input
handling.

**Features** - A player with health, attack power, experience, and
level. - Enemies with their own stats and behaviors. - Turn-based combat
with player-selected actions. - Exploration that can produce encounters,
resources, or no event. - An inventory that stores gathered items. -
Crafting with real recipes. - Input validation so invalid commands do
not crash the game. - A reliable game loop that supports returning from
activities and exiting.

**Acceptance criteria:** The player can explore, fight, collect
materials, craft an item, and see character state change across these
activities. The core systems must be connected rather than isolated
placeholders.

### Phase 2 --- RPG Progression System

**Java concepts:** Encapsulation, enums, collections, object
relationships.

**Features** - Multiple weapon, armor, and consumable types. - Equipment
that affects character stats. - Experience thresholds and level-up
rewards. - Enemies with different stats, rewards, and behaviors. -
Inventory capacity and item stacking. - A character status screen.

**Acceptance criteria:** Characters with different equipment and levels
can have meaningfully different combat outcomes.

### Phase 3 --- A World Without a Fixed Story

**Java concepts:** Interfaces, inheritance or composition, random
generation.

**Features** - Multiple locations with distinct resources and enemies. -
Random encounters and loot tables. - A world map with unlockable
areas. - Dynamic quests generated from available world activities. -
NPCs and merchants with reusable interaction rules.

**Acceptance criteria:** The player can explore and make progress
through different combinations of encounters and objectives without
needing a predefined sequence of story chapters.

### Phase 4 --- Persistent Game State

**Java concepts:** File I/O, serialization or data parsing, exception
handling.

**Features** - Save and load character progress. - Preserve inventory,
equipment, and unlocked locations. - Handle missing, invalid, or
corrupted save data. - Support multiple save slots.

**Acceptance criteria:** Closing and reopening the game restores saved
progress accurately.

### Phase 5 --- More Sophisticated Game Systems

**Java concepts:** Generics, lambdas, streams, testing, design patterns.

**Features** - Configurable enemy and item definitions. - More complex
status effects and combat actions. - Event-driven systems for actions
such as defeating enemies or crafting items. - Automated tests for
gameplay rules. - Data-driven content so new enemies and items can be
added without rewriting core logic.

**Acceptance criteria:** New content can be introduced with minimal
changes to existing gameplay systems, and important game rules have
automated tests.

### Phase 6 --- Advanced Extensions

**Java concepts:** Architecture, databases, APIs, and concurrency when
justified.

**Possible features** - SQLite-backed data persistence. - A mod-friendly
content system. - An interactive terminal interface. - Optional external
APIs or a graphical frontend. - More advanced simulations or background
processes where useful.

**Acceptance criteria:** The game has a clearly separated core that can
support additional interfaces or capabilities without requiring a
complete rewrite.

## Initial Requirements: Phase 1

### Requirement 1 --- Persistent Player State

The player must be represented by a `Player` object. Health and other
character attributes must belong to that player rather than being
recreated as local variables every time combat begins.

### Requirement 2 --- Functional Enemies

An `Enemy` must have its own identity and combat attributes. The game
must be able to create different enemies without duplicating the entire
combat system.

### Requirement 3 --- Interactive Combat

Replace the coin-toss-based combat flow with player-selected actions.
The player should be able to attack and eventually use other actions,
while enemies retaliate according to the combat rules.

### Requirement 4 --- Meaningful Exploration

Choosing Adventure must have an actual gameplay result. It could yield
resources, trigger a random encounter, or produce another exploration
outcome.

### Requirement 5 --- Functional Inventory and Crafting

Resources collected during exploration must be stored. Crafting must
consume the appropriate materials and produce an actual item.

### Requirement 6 --- Reliable Game Loop

The menu must handle invalid input, allow the player to return from
activities, and stop correctly when the player exits or loses.

### Phase 1 Definition of Done

A player can start the game, explore, collect resources, fight an enemy,
craft an item, and continue playing with the same character state. No
database, GUI, or fixed storyline is required.

## Guiding Principles

1.  **Build a playable game first.** Prefer a small working feature over
    a large collection of placeholders.
2.  **Learn concepts when the game needs them.** Do not introduce design
    patterns, concurrency, or a database before they solve a real
    problem.
3.  **Separate mechanics from content.** Combat should resolve attacks
    without needing custom code for every enemy; crafting should process
    recipes without requiring a separate method for every item.
4.  **Start with Java-defined content.** Enemy definitions, recipes, and
    loot tables can initially live in code and move to external data
    files when that becomes useful.
5.  **Avoid premature architecture.** Keep the design understandable at
    the current skill level and refactor as requirements grow.
6.  **Keep the project iterative.** Each phase should build on the
    previous one and leave the game runnable.

## Collaboration Workflow

Work in a challenge-based style: - Define requirements and acceptance
criteria for the current milestone. - Implement the feature
independently. - Review the implementation and clarify any concepts that
are not yet understood. - Decide whether the acceptance criteria are
satisfied. - Choose the next challenge based on the state of the
project.

Do not generate the entire application or prescribe every implementation
step unless explicitly requested. The purpose is to build the game while
developing a deeper understanding of Java.

## Current Starting Point

The existing project is a basic Java console application with: - A menu
containing Adventure, Craft, Combat, and Exit. - Placeholder Adventure
and Craft actions. - A basic random-damage combat loop. - A `Player`
class with initial health and level fields. - An empty `Enemy` class. -
A Maven project configuration.

**Next milestone:** Make Adventure, Craft, and Combat into connected
gameplay systems, beginning with the Phase 1 requirements.
