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

### Installing
Download the file from the newest release, and the optional apk files from the apk folder. (they are all included here if you would like to check it in virus total) For the moment linux and mac users are the only ones supported. Once downloaded go to your terminal and enter "python3 cardshome_toolkit.py [PROJECTOR-IP]" it may pop up on your projector asking to allow connection with your device, click allow always and redo the prompt. After in your terminal it will show a list of numbers and you are to choose from whatever option you like, 1 changes everything and gets rid of the malware, removes stock apps so be aware. You are able to restore any changes and you have much customisation when it comes to your projector. Once your done, running the quit script from the terminal will kill the connection with the projector and your free to turn either off.

<img width="361" height="243" alt="Screenshot 2026-12-30 at 10 43 30 pm" src="https://github.com/user-attachments/assets/b26bc4b2-0d40-4e9c-959c-0e2881955c9d" />

Follow the on-screen menu and accept the ADB authorisation prompt on your projector.

**Please Note:** Primarily designed for HY300Pro-style projectors. Backups cover user storage, not the full firmware. And to use say Netflix on the new os you need to have it installed prior to the upgrade as it removes the google playstore.

(All that has been tested so far is macos (im working on a windows way)
