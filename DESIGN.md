# Design direction

Phase 1 presents a static launcher with an original vector house and drawer, the app name and a localised description. It follows the system light or dark theme. The interactions below are planned. The [roadmap](ROADMAP.md#interface-direction) defines feature timing.

## Find a place quickly

Imagine two chargers, one in the study and one in the bedroom. A search for “charger” should show both names with their complete paths. The person should be able to choose the right one without opening each result.

- Open **Find** first. Put a prominent text field above a compact list. Keep **Places** available for browsing, **Add item** within thumb reach and Settings in the top bar.
- Use readable names and wrap paths at natural breaks. Emphasise the final container without hiding its parents. Give repeated names enough context to distinguish them.
- When a search fails, keep the query editable. When a move succeeds, show its destination and offer Undo. A failed move must leave the last saved location visible.
- Start with a name and place. Later, suggest a shared vector from a small offline dictionary. Let people override it per item with another illustration, a system emoji or a photo. Keep names readable if media disappears.
- In 0.1.0, label the path **Last saved location**. Let a relative correct one known location through **Move** and undo a mistake on the shared phone. Leave temporary locations and explicit “Not here” and “Found here” states for later. Never guess where a missing object went.

## Material 3 palette

| Candidate role | Colour | Intended use |
| --- | --- | --- |
| Deep teal | `#176B5B` | Primary action on light surfaces |
| Soft mint | `#DDF3EB` | Selected surface or light accent on dark |
| Warm white | `#FAFAF7` | Light background |
| Charcoal | `#191C1B` | Primary light-theme text |
| Muted grey | `#626966` | Secondary text on light surfaces |
| Dark background | `#111513` | Dark surface |

Use rounded shapes, quiet dividers, system typography and short transitions that respect reduced motion. Choose separate dark-theme foregrounds. Check contrast for actual pairs, including pressed, disabled and optional dynamic colours. Pair colour with text or a recognisable symbol.

## Accessibility review

Use labelled targets of at least 48 dp. Check TalkBack reading order from item to complete path to action. At large font sizes, let rows grow. Test long Hindi names, mixed scripts, a small screen and keyboard visibility. Keep user-facing strings in resources and avoid joining translated sentence fragments. Test cases are in [TESTING.md](TESTING.md).
