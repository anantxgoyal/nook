# Proposed architecture

Nook has one Android app module. Phase 1 contains only a launcher activity, Compose Material 3 content, resources and build checks. The inventory, repositories, ViewModels, navigation and persistence design below are planned. There is no database or schema.

## Android identity

**Decision accepted on 30 December 2026.** The permanent release application ID is `io.github.anantxgoyal.homeinventory`. The prefix identifies the original GitHub maintainer and the last segment describes the household inventory. Nook remains the working display name. A change of title, website, repository or maintainer must leave the release ID intact.

| Purpose | Android project value |
| --- | --- |
| Release application ID | `io.github.anantxgoyal.homeinventory` |
| Initial namespace and base Kotlin package | `io.github.anantxgoyal.homeinventory` |
| Debug application ID | `io.github.anantxgoyal.homeinventory.debug` |
| Launcher labels | Nook for release, Nook (Debug) for local testing |

The app declares its [application ID explicitly](https://developer.android.com/build/configure-app-module) and uses the same namespace. A [debug suffix](https://developer.android.com/build/build-variants) lets test and release apps coexist with separate data. Never assume that a prototype inventory will transfer into a release install.

This decision records an identifier. It does not reserve it with a distributor. Recheck availability before distribution. Keep the release ID consistent across GitHub and F-Droid, preserve signing continuity and test an actual update before promising interchangeability. See [signing policy](SECURITY.md#signing-plan).

## Proposed layout

```text
app/
  src/main/
    java/io/github/anantxgoyal/homeinventory/
      feature/       find, places and item editing
      data/          repositories, local persistence and search
      ui/theme/      shared Material 3 styles
    res/             strings, translations and vector resources
  src/testDebug/     debug manifest checks
  src/test/          planned shared local checks
  src/androidTest/   device checks
  schemas/           Room exports once persistence exists
gradle/              version catalog and verified wrapper
.github/workflows/   checks after a build exists
```

Introduce new modules only when a testing, build or ownership problem justifies them. See the [0.1.0 plan](PLAN-0.1.0.md) for the first implementation steps after approval.

## A move from tap to result

1. A Compose screen sends a move request to a screen ViewModel. Navigation 3 carries stable identifiers between screens.
2. The ViewModel calls a repository using coroutines. The repository validates the destination and coordinates the local write. Wire dependencies manually.
3. Room 3 with bundled SQLite holds authoritative records. A move and its effect on search must remain consistent. Offer undo only for a successful write and guard against overwriting a later change.
4. The repository emits updated data. A StateFlow publishes screen state and Compose renders the new path. A write failure must leave the prior path intact.

## Invariants worth testing

- Stable public identifiers survive renames, moves and eventual backups. Local integer keys can support indexing. Resolve paths from parent links, prevent cycles and require a destination before removing a nonempty place.
- Use KSP for Room. Prove FTS5 support with the bundled driver on a real device. Keep the index rebuildable. Invalidate descendant paths on branch edits. Exact names outrank prefixes. Handle punctuation as literal user input.
- Preserve display text. Apply matching normalization to both index and query. Test Unicode marks in Devanagari. Cross-script vocabulary and typo suggestions belong to later milestones.
- Use Preferences DataStore when settings exist. Store later photos as app-private files outside Room. Share stable vector IDs. Follow [photo and export rules](PRIVACY.md) for every preview, copy and cache.
- Version database migrations and portable backups independently. Stage and validate restores separately before replacing anything. Never use destructive fallback for household data.

## Build and distribution boundaries

No server, account service, analytics SDK or network image loader is planned. Review every direct and transitive dependency for licence, size, native ABI support and F-Droid compatibility. Measure bundled SQLite's size on universal and per-architecture builds. See [BUILDING.md](BUILDING.md) and [TESTING.md](TESTING.md) for checks to perform once development starts.
