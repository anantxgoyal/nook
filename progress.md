# Nook session log

The newest session comes first. This log records work and verification. See [ROADMAP.md](ROADMAP.md) for proposed features and [CHANGELOG.md](CHANGELOG.md) for release notes.

## Session 011 · 2026-12-31 · Phase 1 integration

**Goal** — Verify hosted CI and integrate `build/phase-1-foundation` through [PR #3](https://github.com/anantxgoyal/nook/pull/3).

- Confirmed that [Android checks on the foundation commit](https://github.com/anantxgoyal/nook/actions/runs/52804550396) passed without failures. No CI fix was needed. The remaining branch changes cover only this session log.
- [Final PR checks](https://github.com/anantxgoyal/nook/actions/runs/52896684936) passed. Squash-merged PR #3 as `fd2957b` on `main` and verified the [post-merge run](https://github.com/anantxgoyal/nook/actions/runs/52897160911), including the debug artifact upload. Downloaded the 12,904,977-byte APK and confirmed its signature, debug ID, version and launcher. GitHub retains this artifact until 3 January 2027.
- Large text and TalkBack remain untested. Phase 2 requires separate approval.

## Session 010 · 2026-12-30 · Phase 1 push and hosted checks

**Goal** — Publish the Phase 1 branch for review and verify GitHub Actions.

- Confirmed the isolated maintainer account and repository. The first push required GitHub workflow permission. After the maintainer authorised it, pushed `04fd321` to `build/phase-1-foundation` and opened [draft PR #3](https://github.com/anantxgoyal/nook/pull/3) against `main`.
- Checked the staged files, Wrapper executable bit, whitespace and local documentation links. Excluded local SDK paths, credentials, APKs and build outputs.
- [Android checks](https://github.com/anantxgoyal/nook/actions/runs/52804550396) triggered for the correct commit. GitHub reported the job queued with no assigned runner at the last check. Hosted verification is pending. Keep this log update local for now so a new push does not supersede that run.
- Next, review the hosted result, push the log update and check the final PR head before merging with approval. Large text and TalkBack remain untested. Phase 2 requires separate approval.

## Session 009 · 2026-12-30 · Physical device test

**Goal** — Check the Phase 1 launcher on a Redmi running Android 16 (API 36) from `build/phase-1-foundation`.

- Confirmed an authorised USB connection and verified the local debug APK hash, signature, package and launcher. The phone initially blocked installation pending its separate USB install setting.
- Installed `0.1.0-debug` and verified the launcher, foreground process and rendering. Android reported 1,427 ms for one cold start. One of three initial frames was flagged as janky. This is a debug observation, not a performance benchmark.
- The maintainer confirmed the icon, title, English text and absence of permission prompts. Verified the Hindi subtitle visually with the maintainer and restored the app to the system language.
- With airplane mode on and Wi-Fi off, the launcher reopened from a stopped process in 925 ms and stayed in the foreground. The maintainer confirmed readable dark mode text and both orientations. Android recorded no crash or unresponsive app exits during the test.
- Stopped at the maintainer's request. Large text and TalkBack remain for a later test. Hosted CI is untested. Await approval before pushing the foundation or starting Phase 2.

## Session 008 · 2026-12-30 · Android foundation

**Goal** — Start only Phase 1 of 0.1.0 on `build/phase-1-foundation`. Leave persistence and inventory features for later approval.

- Added one Kotlin and Compose app module, a static launcher, English and Hindi resources, a separate debug identity and backup exclusions. Added a version catalog, Gradle Wrapper, manifest tests and [Android CI](.github/workflows/android.yml).
- Verified the distribution and Wrapper JAR against Gradle's published SHA-256 values. Both launchers started Gradle 9.6.0 on JDK 17. Added dependency locks and checksums. Local ktlint and actionlint checks passed.
- The first build exposed a Compose SDK requirement. Installed SDK Platform 37.1 alongside 37.0 and updated the project and CI. Gradle also installed SDK Platform-Tools 37.0.3. Minimum API 26 and target API 37 are unchanged.
- Verified the final debug APK (13.41 MB), signature, launcher and `.debug` ID. Three merged-manifest tests passed, including backup and permission checks. Offline lint reported no issues. Online lint flagged newer Gradle and Android plugin versions. Retained the compatible pair documented in [BUILDING.md](BUILDING.md).
- Repeated the build, tests and lint offline with strict verification in a clean source copy. All 55 tasks executed successfully using cached dependencies. The clean APK was 12.90 MB. All 122 extracted entries matched the incremental APK by SHA-256, but the archives differed.
- Hosted CI and phone checks remain untested. Next, review the local branch and run the [device checks](TESTING.md#foundation-checks) when authorised. Wait for approval to push or begin Phase 2.

## Session 007 · 2026-12-30 · Prototype planning review

**Goal** — Bring the v0.1.0 planning documents from `docs/v0.1.0-plan` into `main` with maintainer approval.

Opened [pull request #2](https://github.com/anantxgoyal/nook/pull/2) as `anantxgoyal`. Verified 52 internal links and confirmed that only eight Markdown files changed. The roadmap, licence and ignore rules are unchanged.

The Android build, device tests and household trial remain unrun. Wait for explicit approval before starting implementation.

## Session 006 · 2026-12-30 · Shared-phone corrections

**Goal** — Clarify how a relative can correct a single location and undo a mistake on `docs/v0.1.0-plan`.

- Added the [spare keys scenario](PLAN-0.1.0.md#the-spare-keys-test) and its [testing checklist](TESTING.md#spare-keys-checklist). Keep the previous path when the new location is unknown. Only the selected item changes when a relative knows where it is.
- Reviewed the documentation links and the expected paths after a correction and an undo. The household trial and device checks remain unrun. The next step is documentation review. Application development still needs explicit approval.

## Session 005 · 2026-12-30 · Prototype planning and Android identity

**Goal** — Decide the permanent application ID and plan 0.1.0 on `docs/v0.1.0-plan`.

- Recorded the maintainer's choice of `io.github.anantxgoyal.homeinventory` as the [permanent release ID](ARCHITECTURE.md#android-identity). Nook remains the working title.
- Wrote the [prototype plan](PLAN-0.1.0.md) with seven work items, English and Hindi search examples, move and undo rules, device checks and a two-person household trial.
- Checked the ID format, proposed package path and internal links. The existing roadmap and licence are unchanged. Public listing checks found no exact match on Google Play or F-Droid. Availability is not guaranteed and no ID was registered.
- No app files, builds, tests, GitHub issues or releases were created. Wait for maintainer approval before starting the first build. Toolchain compatibility and household targets remain untested.

## Session 004 · 2026-12-30 · Documentation pull request

**Goal** — Bring the initial project documentation from `docs/project-setup` into `main` with maintainer approval.

Opened [pull request #1](https://github.com/anantxgoyal/nook/pull/1) as `anantxgoyal`. Verified that the change covers 12 Markdown files and preserves the supplied roadmap, GPLv3 licence and Android ignore rules.

No Android build or tests were run. The repository remains in planning until the maintainer approves application development.

## Session 003 · 2026-12-30 · Initial documentation commit

**Goal** — Publish the planning and contributor guides on `docs/project-setup` under the maintainer's GitHub account.

### Completed

- Collected the updated README, original roadmap, project guides and session log into one documentation-only change. The private workstation audit stayed outside the repository.
- Kept the existing GPLv3 licence and Android ignore rules unchanged.

### Verified

- Confirmed the Nook owner login, repository permissions and branch base. Checked the Markdown links and compared the roadmap with the supplied original.

### Next steps

- Review the documentation branch before merging it into `main`. Android development remains on hold until explicitly approved.

## Session 002 · 2026-12-30 · GitHub account isolation

**Goal** — Use the maintainer's GitHub identity for Nook while keeping the default account available for other projects.

**Branch** — `docs/project-setup`.

### Completed

- Checked the upstream URLs and repository-only Git author. Created a separate Windows GitHub CLI profile for Nook and a clone-local `git nook-gh` command.
- Completed browser authorization for `anantxgoyal`. Scoped the GitHub CLI credential helper to Nook's HTTPS URL in this clone.
- Documented account checks, sign-in boundaries and the existing approval requirement for remote changes in [AGENTS.md](AGENTS.md).

### Verified

- The local command refused to run without a configured Nook login. The repository still points to `anantxgoyal/nook`.
- GitHub CLI reported secure keyring storage. `git nook-gh api user --jq .login` returned `anantxgoyal` and GitHub confirmed `ADMIN` access to the repository.
- An authenticated read of the remote main branch used Nook's helper. The original default account and CLI configuration remained unchanged. No global Git configuration was added.

### Pending

- No push was attempted. Remote changes still require maintainer approval. Recreate the local alias and helper if moving to a new clone.
- Android development remains on hold pending explicit approval.

## Session 001 · 2026-12-30 · Workstation and project preparation

**Goal** — Prepare a lightweight Windows development environment and agree on a workflow before writing Android code.

**Branch** — `docs/project-setup`, based on `main` at `127936e`.

### Completed

- Inspected the upstream repository, cloned it locally, opened it in VS Code and configured a repository-only Git author with a GitHub no-reply address.
- Chose Codex, VS Code, a local JDK and Android SDK, physical USB testing and future GitHub Actions checks. Kept the existing Platform-Tools installation.
- Installed Temurin 17, Android command-line tools, API 37.0 and Build Tools 36.0.0. Configured user-level environment variables.
- Preserved the supplied roadmap and existing GPLv3 licence. Prepared the README, agent instructions, design, architecture, contributor, privacy, security, build, test and changelog documents. Added this ongoing log.

### Verified

- GitHub read access, local branch, Git author, roadmap integrity, licence integrity and internal documentation links.
- Java and javac 17.0.21.1, Android CLI, resource packaging tools, D8, Android Lint and signing-tool version checks.
- Android CLI listed Command-line Tools 24.0, Build Tools 36.0.0 and platform 37.0 revision 2. The target inventory recognized API 37.0.
- ADB recognized an authorized physical ARM64 phone running Android 16 (API 36). No app was installed.

### Pending

- Owner authentication for future remote changes. No push, release, remote workflow or production key was created.
- No project, Gradle Wrapper, application code, database schema, tests or APK exists yet. Build compatibility, minimum API support and performance remain untested.
- Wait for explicit approval before starting 0.1.0. The first development decision will be a durable application ID, followed by a minimal verified build and CI checks.
