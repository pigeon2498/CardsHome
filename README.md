# CardsHome Projector Toolkit

A Python ADB toolkit for customising HY300Pro-style Android projectors.

### Features
- Install CardsHome and supporting apps.
- Install SmartTube and AirPlay.
- Disable or remove selected preinstalled apps.
- Back up projector storage.
- Undo changes and restore apps.

### Requirements
- Python 3
- ADB enabled on the projector.
- Computer and projector on the same network.

### Usage

```bash
python3 cardshome_toolkit.py [PROJECTOR-IP]
```

Follow the on-screen menu and accept the ADB authorisation prompt on your projector.

**Note:** Primarily designed for HY300Pro-style projectors. Backups cover user storage, not the full firmware.entirely sure.

All that has been tested so far is macos (im working on a windows way)
