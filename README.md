# Nook

**Where did we put the spare keys?** Nook is a planned free, open-source Android app for finding things at home. One person records an item and where it belongs. Another should be able to find the right drawer in under ten seconds.

> **Spare keys**<br>
> Drawing room → Almirah → Drawer 2

**Project status — planning.** Nook is a working name. This repository contains the product plan and contributor guides. There is no Android project, installable APK or published release yet.

## The first household

Start on one shared phone. The proposed [0.1.0 prototype](ROADMAP.md#what-to-ship) covers nested places, adding and renaming, search, moving an item and undoing a move. Test with English and Hindi names from day one. A Hindi interface, pictures and portable backups come later. A correct answer matters more than a fast guess.

## Commitments

- Keep core tasks available in airplane mode. No accounts, ads, tracking, required cloud services or proprietary app dependencies.
- Let people own and eventually export their inventory. Minimise permissions and keep household details out of logs.
- Design for older phones, large text and TalkBack. Android 8.0 (API 26) is the proposed minimum.
- Aim for GitHub Releases and F-Droid. Neither distribution channel is live.

## Explore the project

| Start here | What you will find |
| --- | --- |
| [Roadmap](ROADMAP.md) · [Design](DESIGN.md) | Milestones, household trials and interaction choices |
| [Architecture](ARCHITECTURE.md) · [Building](BUILDING.md) | Proposed structure and toolchain preparation |
| [Testing](TESTING.md) · [Contributing](CONTRIBUTING.md) | Acceptance checks, pull requests and releases |
| [Privacy](PRIVACY.md) · [Security](SECURITY.md) | Data handling goals and reporting guidance |
| [Session log](progress.md) · [Changelog](CHANGELOG.md) · [Agent guide](AGENTS.md) | Work by session, release history and Codex instructions |

## Licence

GNU General Public License version 3. See [LICENSE](LICENSE) for the full terms.
