# Working on Nook

Use this file at the start of every Codex session in this repository.

## Before editing

1. Read README.md, the latest entry in progress.md, the full ROADMAP.md and the relevant design, architecture, build and test guides. Check the current task and branch with `git status --short --branch`. Preserve unrelated local edits.
2. Treat the roadmap as product context. A proposed milestone does not authorize implementation. The initial setup phase is documentation and tooling only. Wait for explicit maintainer confirmation before scaffolding Android, starting 0.1.0, generating schemas or building APKs.
3. Preserve LICENSE, attribution, roadmap decisions and the distinction between planned and shipped work. Surface conflicts for a decision. Never infer a licence change from a candidate in planning notes.
4. Keep work on a short-lived branch. Explain important choices in simple English, give PowerShell verification commands and describe system changes before making them. Never push, publish, change remote settings or create production credentials without explicit authorization.

## GitHub account isolation

For the maintainer's Windows clone of `anantxgoyal/nook`, use the repository-local `git nook-gh` alias for GitHub CLI operations. Plain `gh` uses the computer's default profile, which may belong to another project. The local alias and credential settings are not included in a fresh clone. Contributors should use their own identities and forks.

1. Before an authenticated operation, run `git remote get-url origin`, `git remote get-url --push origin` and `git nook-gh api user --jq .login`. Expect both URLs to be `https://github.com/anantxgoyal/nook.git` and the login to be `anantxgoyal`. Check `git config --local --get user.name` and the repository's no-reply address before committing.
2. Check access with `git nook-gh repo view anantxgoyal/nook --json nameWithOwner,viewerPermission`. Stop if the alias is missing, authentication fails, the target differs or permissions are insufficient. Do not fall back to plain `gh` or another account.
3. Keep the Nook CLI profile under `%LOCALAPPDATA%\Nook\gh`. Scope `GH_CONFIG_DIR` to the Nook command or a dedicated sign-in process. Keep Git's HTTPS helper local to this repository and its upstream URL. Never switch or log out the shared account, change global Git configuration, or persist account variables at user or machine scope for Nook.
4. If reauthorization is necessary, use the dedicated profile and have the maintainer complete GitHub's browser flow privately. Never display tokens, one-time codes or credential-helper output. Recheck the login and permissions after authentication. Successful login grants no permission to push, publish or edit remote settings.

## Product constraints

- Optimise for a correct, visible full place path in under ten seconds. Keep Find first. Do not introduce mandatory setup, accounts, tracking, ads, proprietary app dependencies or remote services.
- Core tasks must work offline. Review merged permissions, backups and transfer rules. Never log household content, use real inventories as fixtures or expose credentials. Use only fictional examples in public materials.
- Support English and Hindi from the start of testing. Preserve combining marks, original display text and accessible labels. Verify large type, TalkBack, dark mode and 48 dp touch targets.
- Follow the roadmap's single-device model. Do not infer confirmation from viewing an item. Preserve recovery paths for moves, migrations and restores. Never silently erase data or weaken Private photo exclusions.
- Keep size goals measurable. Share vector resources, process images locally and record licences for every shipped asset and dependency.

## Session handover

Before ending each project work session, add one dated entry at the top of [progress.md](progress.md), below the introduction. Use the next session number. Update the same entry if work continues during that session. Record the goal, branch, completed work, verification results, untested assumptions, blockers and next authorized step. Preserve previous entries. Keep it brief and safe to publish. Omit credentials, personal paths, device identifiers and private household data. Keep release-facing changes in CHANGELOG.md.

## Engineering once development is approved

- Begin with one Android module, feature packages, Kotlin, Compose Material 3, Navigation 3, ViewModels, StateFlow and manual wiring. Add dependencies only for a current requirement. Check stable versions, licences, transitive dependencies and F-Droid buildability.
- Keep place links authoritative, prevent cycles and test every descendant after a rename or move. Keep FTS5 rebuildable. Commit exported Room schemas with migration tests once persistence exists.
- Prefer the checked-in Gradle Wrapper, limited workers and a physical device. Avoid a local emulator on an 8 GB laptop. Never commit local SDK paths, keys, secrets, private backups or generated binaries.
- Follow CONTRIBUTING.md and TESTING.md. Run applicable checks and name any that could not run. Update affected docs and CHANGELOG.md. Report changed files, results, assumptions and outstanding risks. A documentation-only change does not require an APK.
