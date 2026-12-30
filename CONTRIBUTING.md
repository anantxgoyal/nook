# Contributing to Nook

Nook is in planning. Documentation, accessibility feedback and reproducible research are useful now. Wait for maintainer approval before starting the Android project.

## A change from idea to review

1. Search [Issues](https://github.com/anantxgoyal/nook/issues). Describe one household problem, the expected outcome and how to tell it is solved. Use fictional data. For a bug, include app and Android versions, steps, expected and actual behaviour, and whether it occurs in airplane mode. Follow [SECURITY.md](SECURITY.md) for sensitive findings.
2. Triage weekly. Suggested labels include `bug`, `enhancement`, `docs`, `accessibility`, `l10n` and `data-safety`. Assign a version milestone only after agreeing on scope and a test. The [roadmap](ROADMAP.md) lists candidate slots.
3. Keep `main` reviewable and, once builds exist, releasable. Use short branches such as `docs/setup`, `feat/42-move-undo` or `fix/57-hindi-search`. Start with a clean working tree. Contributors without write access can use a fork and send a pull request upstream.
4. Use Conventional Commits. Examples include `docs: explain USB testing` and `fix(search): preserve Hindi vowel signs`. Keep unrelated refactors separate.
5. Link the issue in a focused pull request. State what someone can observe, which checks ran and what remains untested. Call out permissions, stored data, recovery, translations, accessibility, dependency licences and size impact. Use fictional screenshots only.
6. Seek review, resolve failed checks and prefer a squash merge with a meaningful title. Enable required checks on main once those checks exist and run reliably. Do not publish or push on someone else's behalf without permission.

For maintainers starting a **future** change in a clean clone with the upstream repository as origin, use PowerShell in the project folder.

```powershell
git status --short --branch
git switch main
git pull --ff-only origin main
git switch -c docs/clarify-testing
```

## Proposed 0.1.0 issues

Use the [prototype plan](PLAN-0.1.0.md) for task order, acceptance examples and the household trial. The [permanent application ID](ARCHITECTURE.md#android-identity) is settled. Implementation still needs maintainer approval.

| Order | Outcome | Acceptance check |
| --- | --- | --- |
| 1 | Verify the toolchain and establish the smallest build and CI | A clean checkout works with the verified wrapper, chosen ID and no production credentials |
| 2 | Create and rename nested places | Children follow a renamed parent and cycles are refused |
| 3 | Add and rename an item with a place | English and Hindi examples survive a restart offline |
| 4 | Find an item | The correct full path is visible and exact names win |
| 5 | Move and undo | A move updates the visible path and undo restores the previous one |
| 6 | Run a household trial | A second person finds what the first person added without coaching |

These are proposed tasks. No issues or milestones are created by this document.

## Continuous integration plan

- Once a build exists, trigger checks on pull requests and pushes to main. Use an ordinary hosted Linux runner, explicit timeouts, read-only repository contents and actions pinned to reviewed full commit hashes. Cancel superseded PR runs. Use the pull request event for untrusted code. Never expose secrets to it.
- Validate the wrapper and dependency checksums. Set up the pinned JDK and SDK, then run formatting, lint, unit tests and a debug build. Keep debug artifacts short-lived for authorized testers. Skip uploading private logs and real data. Run device tests at the minimum and a recent API before tagging.
- Keep the release path separate and manually approved. Build a clean release from the reviewed commit. Compare independent unsigned outputs and investigate differences before claiming reproducibility. Record the exact toolchain, source revision and checksums.
- Review updates monthly and urgent security fixes promptly. Group related upgrades, verify release notes and licences, rerun migration and device tests, compare size and update pins. Keep old data readable. Delay a release if recovery is uncertain.

## Releasing later

Use [Semantic Versioning](https://semver.org/) for the user-facing version. During 0.x, document breaking changes explicitly. After 1.0 use major for breaking changes, minor for compatible additions and patch for compatible fixes. Use tags such as `v0.1.0-beta.1` and `v0.1.0`. Increase Android versionCode for every distributed build. Track Room and backup format versions separately.

Before the first public build, settle the [signing and distribution plan](SECURITY.md). Verify an upgrade over the previous signed build when one exists. Publish only after maintainer approval. Attach a signed APK, SHA-256 checksum, minimum Android version, known issues, recovery guidance and changes from [CHANGELOG.md](CHANGELOG.md). Mark previews as prereleases.

Provide English and Hindi Fastlane metadata with fictional screenshots. Submit F-Droid metadata against public tagged source, including the build recipe and dependency information. Track F-Droid acceptance and availability separately. Verify the installed update after publication. Correct regressions with a higher version that preserves data.

Aim for useful prereleases roughly every two weeks and stable updates every four to six weeks when warranted. These are review opportunities, not deadlines.

References include [GitHub Actions security](https://docs.github.com/en/actions/reference/security/secure-use), [F-Droid inclusion](https://f-droid.org/en/docs/Inclusion_Policy/) and [reproducible builds](https://f-droid.org/en/docs/Reproducible_Builds/).
