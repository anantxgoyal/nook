# Privacy commitments

**Foundation stage.** The launcher displays bundled text and a vector graphic. It has no inventory input, storage, accounts, advertising or analytics. The manifest disables automatic backup and specifies exclusions for cloud backup and device transfer. Actual transfer behaviour still needs device testing. The following sections describe planned features. Review this notice before distribution.

## What stays on the phone

Item names and locations can reveal valuables and routines. The plan is one local inventory, no sign-in, advertising, analytics or tracking, and no internet permission in the offline app. Inspect the final manifest for permissions introduced by libraries. Keep searches, paths, notes and images out of logs and public bug reports.

Anyone who can use an unlocked shared device may see names and locations. Hiding a photo does not hide those details. Avoid sensitive records in prototypes, especially before recovery is available.

## Planned photo choices

| Mode | Local handling | Copies |
| --- | --- | --- |
| Normal | Correct orientation, remove metadata and use compressed WebP | Include in personal backups |
| Private | Apply Normal processing, hide casual previews and reveal on request | Omit by default from backups and always from family copies. Require explicit consent and a readable-archive warning for a personal backup exception |
| Original | Retain selected bytes, including possible GPS and camera metadata | Warn before saving and including in personal backups. Share only an explicitly selected metadata-stripped copy |

Private is a visibility rule. It provides no separate encrypted vault. Keep source gallery files untouched. Avoid persistent Private thumbnails. Clearing previews must leave saved photos intact.

## Future backups and transfers

Exclude inventory data, preferences and photos from automatic cloud backup. Review and test device transfer rules separately. The system document picker may show cloud locations. Explain local selection, show included and omitted files and warn that a plain ZIP is readable. Files outside the app may persist after deletion or uninstall. Omitted photos cannot be recovered from that archive.

Use dated read-only copies for later sharing trials. Explain that a recipient may keep an old copy. Any future networking proposal requires separate permission, privacy and trust review. See [ROADMAP.md](ROADMAP.md#data-protection-and-recovery) and [SECURITY.md](SECURITY.md).
