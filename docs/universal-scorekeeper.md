# Universal scorekeeper

Owner requirement: select the sport when creating a series. Existing chess series must remain readable and retain all scores.

## Initial sport profiles
- Chess: win/draw/loss, configurable match points (default 1/0.5/0).
- Cricket: innings runs, wickets, legal balls, explicit result including tie, draw and no result; no automatic winner from raw runs alone.
- Football: goals, explicit penalty shootout result where applicable, configurable league points (default 3/1/0).
- Badminton, tennis, volleyball and table tennis: sport-specific games/sets and configurable formats.
- Basketball: points and periods.
- Carrom and Ludo: configurable board points or participant rankings.
- Custom: named score fields and explicit result rules.

## Architecture
Use a versioned series schema with stable sport identifier, participants, competition format, rules snapshot and match records. Separate scoring adapters from storage and presentation. Start with manual final-result entry; live scoring and tournament automation are later features. Do not silently apply one sport's rules to another.

## Compatibility
Inspect the actual legacy storage schema before implementing migration. Preserve unknown fields and original records; test migration on synthetic copies and ensure idempotence. Preserve Android package identity and signing requirements. Do not alter embedded assets or CSP hashes without verification.

## Acceptance
Sport selection appears during series creation; fields and summaries match selected sport; existing chess data survives upgrade; invalid scores are rejected; offline persistence works after restart. Test all supported profiles before advertising support. No backend or paid services required.

Status: design specification only; implementation and runtime verification pending.
