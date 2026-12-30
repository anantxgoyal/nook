# Proposed architecture

Nook starts with one Android app module and one authoritative inventory per device. The design below describes future boundaries. No source tree, persistence model or schema exists yet.

## Proposed layout

```text
app/
  src/main/
    java/<application-package>/
      feature/       find, places and item editing
      data/          repositories, local persistence and search
      ui/theme/      shared Material 3 styles
    res/             strings, translations and vector resources
  src/test/          fast local checks
  src/androidTest/   device checks
  schemas/           Room exports once persistence exists
gradle/              version catalog and verified wrapper
.github/workflows/   checks after a build exists
```

Select a durable application ID before scaffolding. Keep the working title independent of the ID. Introduce new modules only when a testing, build or ownership problem justifies them.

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
