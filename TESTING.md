# Testing plan

No application tests have run. The first acceptance question is whether somebody can find an object another person added without coaching.

## Connect a phone from Windows

1. Use an unlocked device and a data-capable cable. On Xiaomi phones, open **Settings → About phone → Detailed info and specs** and tap **OS version** or **MIUI version** repeatedly until developer mode is enabled. Some versions show the version tile directly in About phone.
2. Open **Settings → Additional settings → Developer options** and enable **USB debugging**. Leave bootloader unlocking and extra security toggles alone.
3. Connect to your trusted computer. In PowerShell run `adb devices -l`. Confirm the debugging prompt on the phone only for the computer you just connected. Run the command again.
4. Expect one row in state `device`. For `unauthorized`, unlock and accept the prompt. For an empty list, try another cable, USB port or File transfer mode, then check Windows Device Manager for an official OEM driver. For `offline`, reconnect and retry. Remove serial numbers before sharing output.
5. With a single authorized phone, run `adb shell getprop ro.build.version.sdk` to see the API level. This reads device information without installing an app. Revoke authorizations or disable USB debugging when no longer needed.

References include [Xiaomi developer options](https://www.mi.com/global/support/faq/details/KA-168765/), [Android hardware testing](https://developer.android.com/studio/run/device) and [Windows drivers](https://developer.android.com/studio/run/oem-usb).

## Prototype acceptance checks

| Scenario | Expected result |
| --- | --- |
| Create Bedroom → Cupboard → Drawer, rename Cupboard, then attempt a cyclic move | Full descendant paths change and the cycle is refused |
| Add Key, Keyboard, ताला and ताली, then restart in airplane mode | Entries persist. An exact name outranks a prefix. Hindi vowel signs remain distinct |
| Search for USB-C, AA, C++, quotes and an asterisk | Literal input is safe and yields results or a clear empty state |
| Move one of two chargers and undo | Only the selected item changes. Its original path returns. A failed write never claims success |
| Increase font size and use TalkBack on a small screen in both themes | Full paths and actions remain understandable and reachable |
| A second person finds a newly registered object | They name the right place unaided. Log the elapsed time and check that the item is really there |

Use synthetic fixtures in automated checks. Cover hierarchy, ranking and undo with unit tests. Exercise the real bundled SQLite driver, restart persistence, migrations and Compose interactions on Android. Test API 26 and a recent API in CI or on additional hardware before release. A current phone alone cannot validate the minimum.

### Spare keys checklist

Run the [shared-phone scenario](PLAN-0.1.0.md#the-spare-keys-test) in airplane mode. Use two differently tagged test objects, both entered as **Spare keys**. One person enters them. A second person performs the corrections without coaching.

- [ ] Save one set in Drawing room → Almirah → Drawer 2 and the other in Bedroom → Cupboard. Add a pencil to Drawer 2 as a control. Search for `key` and distinguish the sets by their full paths.
- [ ] Move the first set physically without updating the app. Finding the drawer empty counts as a miss. While the destination is unknown, view the result and cancel **Move**. Verify both saved paths remain unchanged.
- [ ] Once the relative finds the first set on Study → Table, have them correct that result. Check the old and new paths before confirming. Search again and verify the bedroom set and pencil stayed put.
- [ ] Simulate an accidental second move to Kitchen → Shelf in the app only. Rotate the phone and tap **Undo**. Confirm the selected set returns to Study → Table, even if search results changed order. Reopen the app and check all three paths.
- [ ] In a separate automated check, simulate a failed save and a failed undo. Each must retain the last committed path and show an error. After a newer edit, an old undo must never overwrite it.

## As capabilities arrive

- Export and commit Room schemas. Upgrade from every supported version. Verify identifiers, links, contents and rebuilt search results. Simulate interruption, low storage and malformed archives. Preserve the old inventory on failure.
- Apply the [search cases](ROADMAP.md#search-acceptance-cases) as each feature ships. In particular, verify branch renames and moves across 20 descendants. Vocabulary expansion and typo suggestions are later work.
- Inspect the final merged manifest. Verify no internet permission, automatic cloud exclusions, device transfer behaviour and redacted logs. Test all photo modes, backup previews and omitted-media recovery against [privacy commitments](PRIVACY.md).
- Measure release builds in decimal MB. Record device, API, ABI, version and fixture. Aim below 15 MB for the APK and 35 MB installed fresh. Report universal and per-ABI sizes independently. Cap image cache at 5 MB. Test totals below 50 MB for 500 items and 75 MB for 1,000 with 20% Normal photos averaging 75 KB. Measure Originals and exports separately.
- Use 10,000 synthetic records. Aim below 25 MB for database and index and at most 150 ms for the 95th percentile from typing to visible warm results on a budget phone. Measure cold launch separately.

## Household validation before 1.0

Follow the [full protocol](ROADMAP.md#the-household-test). One person enters 50 objects. Three others each try ten randomized tasks from an unlocked phone with the app closed. Stop at identification of the correct storage spot. Time walking and retrieval separately. Wrong drawers, help and missing objects count as misses. Aim for at least 27/30 under ten seconds and at least 9/10 per person. Repeat after a week. Keep results local and treat this as a pilot, not a general performance claim.
