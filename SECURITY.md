# Security policy

No application version has been released. There are no supported APKs or production signing keys managed by this repository.

## Reporting a concern

Do not post exploit details, credentials, device identifiers, backups or real household information in public issues. If the repository's [Security tab](https://github.com/anantxgoyal/nook/security) offers **Report a vulnerability**, use that private channel. Otherwise, request a private reporting channel from the maintainer with a generic message and withhold sensitive details until one is available.

In private, describe the affected version or commit, Android version, impact and minimal steps using fictional data. A maintainer should acknowledge, reproduce safely, assess affected versions and coordinate a fix and disclosure. Enable and test a private reporting channel before the first release.

## Safeguards to verify before distribution

- Inspect merged permissions, third-party code, logs, backup exclusions and device transfer behaviour. Keep the offline build free of internet access. Review new dependencies, assets, licences and checksums.
- Treat imports as untrusted. Bound expanded sizes, reject unsafe paths and invalid relationships, validate media and stage the whole restore. Interrupted or invalid imports must leave the existing inventory usable.
- Keep pull-request jobs free of credentials. Review changes to workflows, the Gradle Wrapper and dependency verification metadata. Separate debug artifacts from signed releases.

## Signing plan

Decide key custody and distribution before the first public APK. Generate the production key only with maintainer authorization, on a trusted system. Keep it and its passwords outside the repository and ordinary CI. Maintain protected offline backup copies in separate locations and test recovery securely. Record the public certificate fingerprint and verify signed artifacts with Android build tools.

Test the real upgrade path before promising that GitHub and F-Droid builds can update one another. Different signing identities normally prevent an in-place update. Investigate F-Droid reproducible builds with the upstream signature early. If credentials are exposed, restrict access, revoke affected tokens, assess signing continuity and communicate recovery steps privately before public disclosure.

See [Android app signing](https://developer.android.com/studio/publish/app-signing) and [F-Droid reproducible builds](https://f-droid.org/en/docs/Reproducible_Builds/).
