#!/bin/sh
# Ubuntu/Debian: apt install aapt apksigner zipalign dalvik-exchange android-sdk-platform-23 default-jdk-headless zip
set -e
J=/usr/lib/android-sdk/platforms/android-23/android.jar
KEY="$HOME/.cardshome-key"
rm -rf build
mkdir -p build/obj
javac --release 8 -cp $J -d build/obj src/com/cards/home/Main.java
dalvik-exchange --dex --output=build/classes.dex build/obj
aapt package -f -M AndroidManifest.xml -I $J -F build/u.apk
(cd build && zip -q u.apk classes.dex)
zipalign -f 4 build/u.apk build/a.apk
[ -f "$KEY" ] || keytool -genkeypair -keystore "$KEY" -alias k -keyalg RSA -validity 10000 -dname CN=CardsHome
apksigner sign --ks "$KEY" --out CardsHome.apk build/a.apk
