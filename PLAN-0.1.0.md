# Nook 0.1.0 · Household prototype

**Phase 1 only · 30 December 2026.** The maintainer approved the Android foundation, Gradle Wrapper and CI. The [Android application ID](ARCHITECTURE.md#android-identity) is settled. The flows below remain proposals. Wait for separate approval before starting persistence or any inventory feature.

**Question to answer** — Can one person enter an object and another person find the right drawer, without coaching, on one shared phone in airplane mode?

For example, a parent records **Spare keys → Drawing room → Almirah → Drawer 2**. Later a relative opens Find, types **key** and can name the drawer directly from the results. On the same shared phone, the relative must be able to correct that one record and undo a mistake without needing the original person.

## Scope

| Include in the first trial | Leave for the roadmap |
| --- | --- |
| One local inventory, one current place per item | Family copies, accounts, sharing and synchronisation |
| Create, browse and rename nested places | Reorganising whole branches in the UI, deletion, maps, templates and counts |
| Add, rename and move individual items, undo the latest move | Batch actions, temporary locations, history and trash |
| Search saved English and Hindi item names, show full paths | Nicknames, translations, Hinglish matches, typo suggestions and combined item/place queries |
| English controls, translatable strings, system light/dark themes and accessible labels | Full Hindi interface, image choices, custom themes and settings |
| Local persistence and safe failures | Portable backup, restore, export, labels and reminders |

The [roadmap](ROADMAP.md#what-to-ship) sets the milestones. Use disposable test records because this prototype has no recovery or export feature. Keep distribution private to the trial unless separately approved.

## How the first household uses it

### 1. Start in Find

Open directly to a labelled search field. Keep **Find** and **Places** as the two main destinations and **Add item** within thumb reach. No permission prompt or onboarding should interrupt the first task.

- Empty inventory — offer “Add your first item” and “Create a place”. Never prefill a real home.
- Empty query with saved items — show an alphabetical list with full paths. Keep the field ready to tap. Avoid opening the keyboard over the list on launch.
- No result — retain the query and offer a clear action. Never invent a location. A read failure must show a retry option instead of an empty-home message.
- Each result shows the item name and complete path, with the final container emphasised. Wrap long paths and Hindi text. Keep the query and list position when returning from an edit where possible.

### 2. Create places without losing the item

From **Add item**, enter a name, choose **Place** and create any missing levels in sequence. For example, create Bedroom, then Cupboard inside Bedroom, then Top shelf. Return with Top shelf selected and the item name intact. A room alone is a valid destination. Floors are optional parent places.

**Places** also lets someone browse from a room into its children, see direct contents, add a child or rename a place. Show the current parent path while choosing a destination. Back moves up one level in the picker and cancelling leaves the saved item untouched. Places explicitly saved in the picker remain available.

Reject blank names after trimming. To avoid two indistinguishable paths, propose requiring distinct sibling place names after normalisation. Allow “Drawer 2” under different parents. Explain a conflict and offer the existing place. Keep duplicate item names legal.

### 3. Add and rename

Require just a name and a place. Show the full destination before saving. Prevent repeat taps from saving twice. On success return to a visible confirmation of the item and path. On failure keep the draft and allow retry. Warn before discarding unsaved changes. A name edit must preserve the existing location and identity.

### 4. Move and undo

From the matching search result, select **Move**. Show the item name and full old and new paths together before saving. Disable the current destination. A cancelled or failed move must not change results. After a successful move show the destination and an accessible **Undo** action.

For the prototype, keep one undo opportunity available until dismissal, another successful inventory edit or the end of the running session. Preserve it across screen rotation. Avoid a short, fixed timeout. Undo applies only if the item is still at the expected destination and its previous place remains valid. If the state has changed, explain why and show the current path. Never roll back a newer edit. After a restart, show the last committed location.

#### The spare keys test

Suppose two items are named **Spare keys**. One is recorded in Drawing room → Almirah → Drawer 2 and the other in Bedroom → Cupboard. The relative recognises the first set by its saved path.

| What the relative knows | What to do on the shared phone |
| --- | --- |
| Drawer 2 is empty, and nobody knows where the keys went | Leave the record alone. Show the path as **Last saved location**. Opening a result or cancelling a move changes nothing. Count the empty drawer as a miss in the trial. |
| The relative finds that set on the study table | Choose the Drawer 2 result and move it to Study → Table. Update only the selected item's location. Leave the bedroom set and every other item in Drawer 2 untouched. |
| The relative then accidentally saves Kitchen → Shelf | Tap **Undo**. Restore Study → Table, the most recent correct location. Repeat the search and reopen the app to check that the correction persisted. |

Use the selected item's stable identity for both actions, even if the results reorder. If the relative cannot distinguish the sets, leave both unchanged. The later “Not here” and “Found here” features remain in the [ranked backlog](ROADMAP.md#ranked-backlog-of-new-ideas).

## Search contract

Search **item names only** in this milestone. The path comes from the current place hierarchy. A parent rename therefore changes the displayed path without turning the old name into a search alias.

| Fictional input or action | Required outcome |
| --- | --- |
| Search `key` among Key, Spare keys and Keyboard | Key comes first. Both prefix matches remain visible |
| Search `spare ke` | Both terms match Spare keys regardless of case |
| Search `चाबी` and `चाब` | The saved चाबी appears for both. No cross-script dictionary is required |
| Search `ताला` and `ताली` | Preserve the vowel signs and distinguish the two names |
| Search `USB-C`, `C++`, `AA`, quotes or `*` | Treat input as text. Exact punctuation matches work. Invalid search syntax never reaches the user |
| Search for two items named Charger | Show both full paths. Moving one changes only that result |
| Rename Cupboard to Almirah above 20 items | Every descendant shows the new path immediately and after restart |
| Type quickly, clear the query, then search again | An older response never replaces the newest results |

Rank exact full names first, then whole-word matches, then token prefixes. For multiple terms require every term to match. Break ties by normalised item name, full path and stable identity. Keep the original spelling for display. Apply the same Unicode normalisation, whitespace handling and case rules when indexing and searching. Use a literal fallback for punctuation-heavy text.

Before committing to search behaviour, test the [bundled SQLite driver's FTS5 support](https://developer.android.com/reference/kotlin/androidx/room3/Fts5) on Android. Check [Unicode token categories](https://www.sqlite.org/fts5.html#unicode61_tokenizer) with Hindi examples, including spacing and non-spacing marks. If tokenisation loses distinctions, fix it before accepting the search work.

## Work sequence after approval

These are proposed work items for the [six contribution milestones](CONTRIBUTING.md#proposed-010-issues). The numbers below describe order, not GitHub issue numbers. Keep pull requests focused and reviewable. Split a step whenever its tests and behaviour can be reviewed separately.

| Order | Work item | Evidence needed to move on |
| --- | --- | --- |
| 1 | Establish one Android module, verified Gradle Wrapper, version catalog and basic CI | Clean checkout builds a debug app with the expected ID. Inspect the merged manifest. CI can run without a signing secret |
| 2 | Prove local persistence and search support | Room generation succeeds with KSP. Bundled FTS5 passes the Hindi and punctuation checks on Android. Record the initial size cost and export the initial Room schema when it exists |
| 3 | Create, browse and rename places | Test roots, deep paths, duplicate siblings, parent renames and invalid parent links. Reject cycles in the data layer even without a branch-move screen |
| 4 | Add and rename items | A first-time user can save a name and a newly created place without retyping. Data survives rotation and restart. Simulated write failure preserves prior data |
| 5 | Find and disambiguate | Pass every applicable search example above. Results show the correct current path without a details tap. Test a rebuilt index against the same inventory |
| 6 | Move and undo | Exercise success, cancellation, no-op, stale undo, failed storage write and restart. Confirm that a second identically named item is unaffected |
| 7 | Validate the whole journey | Run the device checks and household trial below. Record misses, measured sizes and remaining risks. Decide whether to repeat the trial or plan 0.2.0 |

### Engineering boundaries

- Start with the [candidate toolchain](BUILDING.md#toolchain-decision-30-december-2026), one app module and the [existing architecture](ARCHITECTURE.md). Target API 26 as the minimum and API 37 for compilation and target behaviour, subject to the first compatibility checks. Verify the resolved compiler, Compose, KSP and Room combination before building features.
- Use native Compose Material 3, Navigation 3 and screen ViewModels with StateFlow. Keep dependencies manually wired. Defer DataStore until there is a preference to save. Keep images, analytics and network libraries out of the prototype.
- Give items and places stable identities. Resolve paths from parent relationships. Make saved records authoritative and the search index rebuildable. An interrupted edit must leave a consistent inventory. Never recreate the inventory to repair an index.
- Use the physical phone for fast feedback. Start with two Gradle workers locally. Keep the minimum-API emulator in CI or use separate hardware. Run formatting, lint, local tests and a debug build on pull requests when available.

## Definition of done

The following checks are pending. Record the device, API level, revision and result when they run.

- [ ] On API 26 and a recent Android version, exercise a fresh start, save, rename, search, move, undo, restart and failed write. Repeat the main flow on a physical phone in airplane mode.
- [ ] Review the final permissions, automatic backup exclusions and device transfer behaviour. Require no internet permission, accounts, sensitive logs or runtime permissions for the core journey.
- [ ] Test both themes, 48 dp touch targets, large text, TalkBack, long Hindi paths and a small display. Verify the complete destination can be heard as well as read.
- [ ] Confirm the debug ID is separate. Record cold start, search latency, installed size and database size with synthetic data. Compare release measurements with [roadmap budgets](ROADMAP.md#storage-budgets-and-checks) only once a representative release build exists.
- [ ] Complete the household trial. Resolve any wrong path, lost record or unsafe undo before calling the prototype ready. A successful prototype does not authorize a public APK, signing key or release.

### Household trial

1. In airplane mode, ask one person to enter ten harmless test objects in at least two rooms. Include duplicate names, one three-level path, a Hindi name and similar containers. Let that person choose the names and confirm the objects are actually there.
2. Ask a second person to find five randomly chosen objects without coaching. Start each attempt with the phone unlocked and the app closed. Stop when they name the correct full place. Verify physical retrieval separately. Include a Hindi example and distinguish similar items by describing the intended object.
3. Run the [spare keys checklist](TESTING.md#spare-keys-checklist) with two harmless, distinguishable test sets. Have the second person correct the first person's entry and undo a mistaken move without coaching. Check the physical location against the reopened app.
4. Record only anonymous task numbers, elapsed time, correctness, help needed and an error category. Keep the notes local. A wrong drawer, a missing object or help counts as a miss. Record correct but slow answers separately.

**Pass the prototype** when one person can add an item and another can locate it unaided, and the move and undo checks preserve the correct path. Report the number of correct unaided answers under ten seconds out of five. Investigate each miss before expanding scope. The [larger 27-of-30 pilot](ROADMAP.md#the-household-test) remains a later milestone.
