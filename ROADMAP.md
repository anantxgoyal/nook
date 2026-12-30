# Nook · Product roadmap

Proposed for an offline Android app · 30 December 2026 · Nook is a working name

**Goal** — Anyone at home can identify the correct place to look in under 10 seconds. Measure the walk to the drawer and the time spent looking inside it separately. A fast answer that points to an empty drawer is a failure.

**First household** — Start with one shared device or one person maintaining the inventory. If relatives need their own phones, test a dated, read-only copy before investing in multi-device editing. Every core action must work in airplane mode.

## What to ship

| Milestone | Scope | Ready when |
|---|---|---|
| 0.1.0 · Prototype | Nested places, add, rename, search, move and undo. Use English and Hindi test data immediately. | A relative can add an item and someone else can find it without coaching. |
| 0.2.0 · Household alpha | Per-item SVG, emoji or photo, nicknames, Hindi interface, counts, repeated entry and portable backup. | A fresh install restores visual choices, included photos and paths. Removing the original photo from the gallery has no effect. |
| 0.3.0 · Public beta | Large and compact views, storage controls, accessible layout, restore preview, handling for failed writes and low storage, search tuning. | Old data survives upgrades. A damaged backup leaves the current inventory untouched. |
| 1.0.0 · Stable | Polish the beta. Make search and correction the two fastest actions. | Pass the household test below, document recovery, verify signing and test on a modest Android phone. |
| 1.1–1.3 · Accuracy | Start with uncertainty, temporary use and location hints. Improve mixed-language matching. | Users can fix wrong results in place, and relatives can find items they did not name. |
| 1.4–1.6 · Optional tools | Prioritize requests from real homes. Consider bulk move, CSV export, lent items and short movement history here. | Each tool has a specific frequent task and a way to recover from mistakes. |
| 2.x · Family access | Test read-only copies, location photos and optional labels. Keep the main screen unchanged. | A second person can identify old data and distinguish identical drawers. |
| 3.x · Experiments | Evaluate multi-writer sharing, offline voice or reminders individually. | Each feature earns its place in household trials and works without an account. |

Versions below are candidate slots, not deadlines. Choose one substantial change per release. Ranking reflects expected household benefit. A lower-ranked idea can ship earlier if it is cheap and safe.

## Ranked backlog of new ideas

Easy means a small interface or query change. Medium involves new data, several screens or recovery logic. Hard involves ambiguous matching, data exchange or complex correctness tests. Estimates assume one Android developer and include basic testing.

| Rank | Feature and problem it solves | Version | Effort | Main risk and safeguard |
|---|---|---|---|---|
| 1 | **“Not here” and “Found here”** · Someone silently moved the scissors. Mark the old place uncertain and correct it from the result. | 1.1 | Medium | A mistaken report can hide good information. Preserve the last confirmed place and allow undo. |
| 2 | **Usual home and temporary spot** · The iron belongs in the cupboard but is on the study table tonight. Offer “Put back”. | 1.1 | Medium | Automatic return could invent a location. Keep the temporary spot until someone confirms. |
| 3 | **Search by item and place together** · “Bedroom charger” should narrow five chargers using the room name, even when it is absent from the item name. | 1.2 | Medium | A renamed room can leave stale matches. Test moves and renames of whole branches. |
| 4 | **Hindi and Hinglish equivalents** · A relative types “chabi” for चाबी or “key” without setting nicknames on every item. Ship a small, editable offline vocabulary. | 1.2 | Medium | Ambiguous words can bury real matches. Show the reason for a match and rank exact names first. |
| 5 | **Landmark hints on places** · “Drawer 2” is unclear. Save “second from top, left side, blue handle” once for all contents. | 1.1 | Easy | Furniture changes. Allow editing the hint directly from a result. |
| 6 | **Typo suggestions** · “Chargre” currently gives an empty screen. Suggest “charger” on weak or empty results. | 1.3 | Medium | Similar words may be wrong. Never silently substitute, and limit comparisons to a small local vocabulary. |
| 7 | **Read-only family copy** · A parent needs to search on their own phone while one person maintains the master. Transfer selected places as a separate dated snapshot. | 2.0 | Hard | Copies become stale and cannot be recalled. Show the date everywhere, omit photos by default and never merge into the master. |
| 8 | **Location photo with a marker** · Two identical almirahs stand together. Mark the correct door or shelf once for all items inside. | 2.0 | Medium | Room photos expose valuables. Crop locally, strip metadata and exclude them from sharing by default. |
| 9 | **Several storage spots per item** · AA batteries are in both the kitchen and study. Show all known spots under one result. | 1.4 | Medium | Counts drift. Store each spot once and distinguish unknown quantity from zero. |
| 10 | **Recover recently deleted items** · A family member deletes a record by mistake and should not need a full restore. | 1.3 | Medium | Removed photos persist. Show the retention period, offer permanent deletion and exclude trash from exports. |
| 11 | **Duplicate warning while adding** · Two people catalogue the same HDMI cable. Show similar items in that exact place before saving. | 1.3 | Easy | Identical items can be real. Always offer “Add another”. |
| 12 | **Search shortcut or widget** · A relative wants the keyboard ready from the launcher. | 1.2 | Easy | Home screens expose data. Show a generic search button without item names or history. |
| 13 | **Search by appearance** · Someone remembers only a red pouch. Add optional colour and object-type labels with text equivalents. | 1.4 | Medium | Extra fields slow entry. Keep them optional and never rely on colour alone. |
| 14 | **Pinned essentials** · Frequently needed items such as spare keys can be found without typing. | 1.3 | Easy | Sensitive names may appear on launch. Pin only by request and offer a hide switch. |
| 15 | **Read-only browsing mode** · Relatives using a shared phone accidentally edit the inventory. | 1.4 | Easy | It can be mistaken for access control. Describe it as protection from accidental taps. |
| 16 | **Check one drawer** · After cleaning, compare the actual contents with the list and confirm what remains. | 1.5 | Medium | A skipped item may still be there. Leave unchecked records unchanged. |
| 17 | **Collect several items** · Get a passport, adapter and power bank in one trip with a list grouped by room. | 1.5 | Medium | A saved list reveals plans. Keep lists temporary unless explicitly saved. |
| 18 | **Related items** · A camera, spare battery and cable live in separate places. Show related items without moving them. | 1.5 | Medium | Deleted items leave broken links. Remove links safely and show each current location independently. |
| 19 | **Find by nearby objects** · A person remembers the tape was beside the scissors. Let them browse the scissors’ immediate neighbours. | 1.3 | Easy | Unrelated valuables may appear. Require a tap and respect any sharing filters. |
| 20 | **Starter room templates** · A blank inventory feels like a lot of work. Offer editable room names in English and Hindi. | 1.2 | Easy | Presets can create clutter. Preview and select individual rooms. |
| 21 | **Share one direction** · A visitor needs the spare bedsheet. Preview just the selected item and path as text. | 1.4 | Easy | Other apps can retain the message. Exclude photos, history and notes by default. |
| 22 | **Backup freshness indicator** · A phone may fail months after the last export. Show changes since the last successful backup in Settings. | 1.3 | Easy | A saved file might be gone. Distinguish “last exported” from “verified readable”. |
| 23 | **CSV import with preview** · A household has an existing spreadsheet and wants to avoid retyping it. | 2.1 | Hard | Duplicate names, malformed rows and mismatched paths can damage data. Preview, report errors and import atomically. |
| 24 | **Optional app lock** · A borrowed phone can expose documents and valuables. Offer device authentication on return. | 2.1 | Medium | Anyone with accepted device credentials may get in. Explain that exports are separate and test recent-app previews. |

## Decisions on the original plan

- **Keep in 1.0** — Nested places, names and nicknames, shared vector illustrations, emoji and optional photos, fast search, move with undo, counts, English and Hindi, and a tested portable backup. Make bulk entry a simple “Save & add another” that keeps the current place.
- **Simplify floors** — A floor can already be a parent location. Allow a flat home with no named floors. Skip a separate floor editor.
- **Defer bulk move and history** — Start with undo. Add batch moves only with a preview and a single undo operation. Keep a short local history if households need it to resolve mistakes. Never treat viewing an item as confirming its location.
- **Defer lending and exports** — Add manual borrower labels before requesting contact access. Ship CSV first. Keep PDF only if people actually print inventories. Plan a warning for readable exports.
- **Test labels before building a printing system** — Try handwritten box codes on a few opaque containers. If useful, print a human-readable short label alongside a QR containing a stable opaque identifier. Labels must survive moves and restores. A QR is never authorization.
- **Drop the dashboard from the main plan** — Counts belong next to places. Add a separate maintenance view only if users need to act on specific problems.
- **Postpone the 2D map** — Compare a marked cupboard photo with a paper map prototype. Build a map only if it repeatedly helps unfamiliar users find the right physical spot faster than the photo.
- **Keep multi-writer sync experimental** — A local network can work without internet service but requires a different permission and trust model. If zero networking is a permanent promise, stay with explicit file exchanges. Never use a whole-database overwrite as sync.
- **Reconsider reminders and voice** — A warranty organizer has a different daily purpose. Only build a reminder if missed dates are a recurring problem. Voice must pass an airplane-mode test on supported phones using a redistributable engine and model.

## Interface direction

Use native Material 3 with warm neutral surfaces, a deep teal accent, readable system type, subtle dividers and restrained motion. Support dark mode, large text and TalkBack. Use labelled touch targets of at least 48 dp. Keep dynamic colour optional. Verify actual contrast in light, dark and dynamic themes.

**Find** opens first. A prominent search field sits above a compact result list. **Places** provides a second route when a person knows the room but forgets the name. **Add item** stays in thumb reach. Put Settings in the top bar. Avoid a welcome carousel, mandatory setup, statistics and a permanent filter bar.

> **Iron** · In use  
> **Study → Table**  
> Usual home · Bedroom → Almirah → Lower shelf  
> Put back · Change location

> **Spare keys** · Last confirmed 12 Dec  
> Drawing room → Almirah → **Drawer 2**  
> Second from top, blue handle  
> Found here · Not here

Show the full path in the results. Allow long Hindi labels to wrap. State uncertainty in words. When someone taps “Not here”, keep the previous place visible as “Last known” and offer a correction. Never guess the new location.

## Item visuals and offline storage

**Default to a shared vector illustration.** On the Add and Edit screens, let the user choose **Illustration**, **Emoji** or **Photo** separately for each item. Changing one charger’s image leaves every other charger untouched. A name and location are still sufficient to save an item.

| Choice | What the user sees | What Nook stores |
|---|---|---|
| Illustration (SVG) | Suggest a coloured illustration from the item name or nickname. Offer a searchable picker so the user can override it. | Bundle each illustration once as an Android vector drawable. Save a stable icon ID on the item. |
| Emoji | Choose a system emoji such as 🔑 or 🎧. Keep the item name visible because rendering varies by device. | Save the Unicode sequence, including any modifiers. No separate image file. |
| Photo | Take or pick a photo when appearance matters. Preview the result, mode and file size before saving. | Keep one app-managed file in the selected mode. Leave the source in the gallery untouched. |

Start with common objects such as an iron, earphones, a power bank and a plug adapter. Use a local English, Hindi and Hinglish dictionary for suggestions. Start small and grow toward 500–1,000 original or FOSS-compatible illustrations if size tests allow. Record attribution and licences. Use a generic object icon for unknown names or missing IDs.

**Home and search** — Offer large image cards and a compact list. Both show the full location. Let users enlarge a visual without storing a second full-size image. Decode only the dimensions needed for the screen. Keep the preference on the device.

### Photo modes

All three modes work in airplane mode. Picking, resizing, encoding, storage and preview happen locally. No account, upload, remote icon catalogue or downloaded model is required. Allow a default in Settings and an override on every photo.

| Mode | Proposed behaviour | Storage and sharing |
|---|---|---|
| Normal (default) | Balanced quality for everyday identification. Correct orientation, remove EXIF and GPS, and resize to at most 768 px on the long side without upscaling. | Use lossy WebP. Aim for 50–80 KB and cap the saved file at 100 KB. Include in personal backups. |
| Private | Use Normal compression and metadata removal. Show a generic icon on browsing screens and reveal the photo on request in item details. | Keep on this device. Exclude the photo and previews from family copies, reports, shared links and backups by default. Warn that an omitted photo cannot be restored. |
| Original | Preserve the selected file byte for byte. Show its actual size and warn that it may contain location or camera metadata. | No 100 KB cap. Include in personal backups with a size and metadata warning. Share only a metadata-stripped copy when explicitly selected. |

Private is a proposed visibility and export rule for the photo. The item name and location remain visible. It does not provide a separate encrypted vault. Avoid persistent previews of Private images. Show how many photos a backup skips and let the owner explicitly include Private photos in that backup after a warning about readable ZIP files. Family copies always exclude Private photos.

For Normal and Private, start around 75–80% quality. Measure the encoded bytes and reduce quality or dimensions as needed. If the result is unreadable, let the user retry or choose Original. Never silently switch modes. Explain that switching a compressed file to Original requires reselecting the source. Confirm before discarding the only full-resolution copy.

### Storage budgets and checks

These are engineering targets to measure on release builds. Use decimal units throughout. **500 photos × 100 KB = 50 MB for photo files alone.** The app, database, search index, cache and exported backups use additional space.

| Measurement | Target or test case |
|---|---|
| Release APK | Aim below 15 MB. Report universal and architecture-specific sizes separately. |
| Fresh install including bundled icons | Aim below 35 MB. Measure on real phones. |
| Image disk cache | Cap at 5 MB. Generate previews on demand and allow clearing them without deleting saved photos. |
| Typical 500-item home | Aim below 50 MB installed including app data and cache. Test 400 illustrations or emoji and 100 Normal photos averaging 75 KB, or 7.5 MB of photos. |
| Typical 1,000-item home | Aim below 75 MB under the same mix, with 15 MB of photos. |
| Database and search index | Aim below 25 MB for 10,000 basic records without image files. |

Track Original photos, extra location pictures and exported backups separately from the sample budgets. In **Settings → Storage**, show actual photo bytes by mode, database and index size, cache size, and counts by visual type. Provide a cache-clear action and preview savings before any optional recompression. Never batch-convert Originals without explicit selection and confirmation.

Enable release code and resource shrinking. Keep image files out of Room. Back up stable icon IDs, emoji sequences, modes and eligible image files. Use a placeholder for omitted files. Clean up unreferenced files only after a successful edit and after checking recoverable trash.

## Technical decisions

| Area | Proposed choice | Reason |
|---|---|---|
| Platform | Native Kotlin, Jetpack Compose, Material 3, Navigation 3 | One Android codebase and native accessibility. No server, web runtime or account layer. |
| State | Screen ViewModels, coroutines, StateFlow, repositories and manual dependency injection | Start with one app module and feature packages. Add boundaries only when they solve a concrete testing or ownership problem. |
| Persistence | Room 3 with KSP and AndroidX bundled SQLite | Use the stable line. FTS5 support depends on the driver. Keep ordinary tables authoritative and make the search index rebuildable. |
| Identity | Stable public IDs alongside local integer keys | Paths and names change. Printed identifiers and backups must survive renames. Keep local integer row IDs for FTS. |
| Places | A parent link per location with cycle prevention | Derive paths from the tree. Reject moves into descendants. Require an explicit destination before removing a nonempty place. |
| Search | FTS5 for token and prefix matches, plus explicit exact-match ranking | Index item names, aliases and relevant place terms. Use a separate vocabulary for cross-script matching and a bounded typo fallback. |
| Photos and settings | App-private files by photo mode, local Coil 3 loading, Preferences DataStore | Keep large images out of the database. Respect each mode’s metadata policy, handle rotation and avoid remote image loaders. |
| Portability | One ZIP containing versioned JSON and photos, Kotlin serialization and Android’s system document picker | One restore path. CSV and PDF are readable reports and cannot restore a complete household. |
| Later tools | CameraX and ZXing Core for labels, Android PdfDocument for printing, WorkManager for deferrable work | Add dependencies when a feature ships. Check every direct and transitive dependency, font, icon and model for licensing. |
| Quality | Gradle Kotlin DSL, version catalog, Android Lint, ktlint, JUnit, Room migration tests, Compose UI tests and Macrobenchmark | Pin and verify build inputs. Measure release builds on real hardware before optimizing. |

### Search acceptance cases

| Input or action | Expected outcome |
|---|---|
| “key” with items named Key and Keyboard | Exact item name first. Prefix matches follow. |
| “charger bedroom” and “bedroom charger” | The same bedroom chargers appear first in both orders. |
| “चाबी”, “chabi”, “chaabi” and “key” | With the corresponding vocabulary enabled, the same relevant keys appear. An exact name wins over an expanded term. |
| “ताला” and “ताली” | Distinct words stay distinct. Preserve vowel signs and combining marks when normalizing and tokenizing. |
| “USB-C”, “AA”, “C++”, quotes or an asterisk | Input is treated as user text. Provide a normalized literal fallback for punctuation-heavy names. Never expose raw search syntax errors. |
| “chargre” | Offer “charger” only as a labelled suggestion. |
| Move a toolbox containing 20 records to the balcony | Every descendant immediately shows the new path. The old room stops matching those records unless mentioned elsewhere. |
| Search for an item marked missing | Show the last known location with a visible uncertainty label. Do not mark it found merely because it was opened. |

SQLite’s default unicode61 token categories omit combining marks. Test including Unicode mark categories alongside letters and numbers on the actual Android build. Normalize the index and the query consistently while retaining original display text. Tokenization alone cannot translate or transliterate.

### Data protection and recovery

- Omit the internet permission from the offline build. Inspect the final merged manifest. Keep item names and paths out of logs, telemetry, test fixtures and public bug reports.
- Explicitly exclude the inventory, settings and photos from automatic cloud backup. Review device-transfer rules separately and test them on supported Android versions.
- Explain that a plain ZIP is readable. The system picker can offer cloud providers. Tell users how to select local storage and show what will be included before writing.
- Stage restores separately. Check format version, identifiers, parent links, cycles, file paths, extracted size and media integrity. Preview totals, preserve the old inventory and recover safely after interruption. Test older archives against newer versions.
- Keep a single authoritative inventory per device in 1.x. A read-only copy is a separate view with a visible source date. It must never silently replace writable records.

## How to run releases

**Suggested rhythm** — Review issues weekly, publish a GitHub prerelease roughly every two weeks when there is something useful to test, and aim for one stable release every four to six weeks. Delay an update that risks data loss. Fix critical regressions as soon as the fix is verified.

### Repository setup

- Pick a durable Android application ID independent of the working title. Choose a license before inviting contributions. GPL-3.0-or-later is a candidate if keeping distributed derivatives open matters. Verify license compatibility first.
- Include a README with screenshots and offline guarantees, build instructions, a changelog, contribution guide, privacy notice, security reporting instructions and third-party notices. Use fictional items in every screenshot.
- Keep the main branch releasable. Use GitHub Issues for reproducible problems, milestones for releases, and short-lived branches with focused pull requests. Ask bug reporters for app and Android versions, reproduction steps and expected behaviour. Discourage private backups or real household photos.
- Provide English and Hindi store descriptions and screenshots in Fastlane metadata. Pin the Gradle wrapper, toolchain and dependency versions. Keep credentials away from pull-request jobs.
- Plan signing before the first public APK. Keep protected backup copies of the signing key. Pursue F-Droid reproducible builds early if the same signed app should update across GitHub and F-Droid. Test the actual update path before promising it.

### Release checklist

- [ ] In airplane mode, switch one item between SVG, emoji and all three photo modes. Verify another item using the same icon stays unchanged. Test large cards and compact rows.
- [ ] Measure the storage budgets above. Check Normal and Private file sizes, Original byte fidelity, Private exclusions, backup previews and restoration after clearing the cache.

- [ ] Link the issue, describe observable behaviour and identify any changes to data, permissions or translations.
- [ ] Run GitHub Actions on pull requests for build, lint, formatting and unit tests. Run emulator tests on the minimum and a recent supported Android version before tagging.
- [ ] Commit exported Room schemas and test every supported upgrade path. Restore an old backup and a deliberately broken one. Never erase household data to recover from a failed migration.
- [ ] Exercise TalkBack, large type, Hindi, airplane mode, a small screen, low storage and a cold launch. Verify release builds on a modest physical phone.
- [ ] Increase Android versionCode on every distributed build, including betas. Use tags such as v1.1.0-beta.1, v1.1.0 and v1.1.1. Document breaking changes separately from database schema and backup format versions.
- [ ] Draft the GitHub release with a signed APK, SHA-256 checksum, user-facing changes, known issues, minimum Android version and any recovery instructions. Mark previews as prereleases. Keep the signing key out of the repository.
- [ ] For F-Droid, submit build metadata pointing to public tagged source and document build dependencies. Track inclusion and build status separately from GitHub. Avoid promising simultaneous releases.
- [ ] After release, verify an update over the prior stable version, read bug reports and publish a higher-version corrective release if needed. Never assume an older app can open an upgraded database.

## The household test

1. Ask one person to catalogue 50 real objects, including similar names, visually similar storage units and bilingual terms. Avoid sensitive records during early tests.
2. Ask three other people to find ten randomized items each. Include a relative unfamiliar with the app and someone who prefers Hindi. Start from an unlocked phone with the app closed. Stop when the person identifies the correct storage spot. Time physical retrieval separately.
3. Count failed searches, wrong drawers and tasks requiring help as misses. Aim for at least 27 of 30 correct in under ten seconds, with at least 9 of 10 per person. This is a proposed pilot threshold. Repeat with more households before making a broad performance claim.
4. After a week of normal use, repeat with fresh tasks. Record whether each miss came from an unknown word, wrong result order, unclear directions, stale data or a missing record. Let the most frequent failure choose the next milestone.
5. Separately test a synthetic inventory of 10,000 items. Aim for 95% of warm searches to update the visible list within 150 ms of typing on a budget phone. Measure cold-start time separately. Keep timings local.

## Maintainer references

- [Android vector drawables](https://developer.android.com/develop/ui/views/graphics/vector-drawable-resources) · [Android image compression formats](https://developer.android.com/reference/android/graphics/Bitmap.CompressFormat)

- [Android architecture](https://developer.android.com/topic/architecture/recommendations) · [Material 3](https://developer.android.com/develop/ui/compose/designsystems/material3) · [Accessibility defaults](https://developer.android.com/develop/ui/compose/accessibility/api-defaults)
- [Room 3 releases](https://developer.android.com/jetpack/androidx/releases/room3) · [Room FTS5 driver support](https://developer.android.com/reference/kotlin/androidx/room3/Fts5) · [SQLite tokenizer options](https://www.sqlite.org/fts5.html#unicode61_tokenizer)
- [Room migrations](https://developer.android.com/training/data-storage/room/migrating-db-versions) · [Android backup behaviour](https://developer.android.com/identity/data/autobackup) · [Document picker](https://developer.android.com/training/data-storage/shared/documents-files)
- [F-Droid inclusion](https://f-droid.org/en/docs/Inclusion_Policy/) · [Submission and reproducible builds](https://f-droid.org/en/docs/Submitting_to_F-Droid_Quick_Start_Guide/) · [GitHub Releases](https://docs.github.com/en/repositories/releasing-projects-on-github/managing-releases-in-a-repository)
