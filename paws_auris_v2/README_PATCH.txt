AurAudio — rebranded Poweramp v2 source (com.auris.audioplayer)
==============================================================

BEFORE -> AFTER
---------------
source APK            paws_v2.apk (versionCode 1037009, build-1037-uni)
package               com.maxmpz.audioplayer      -> com.auris.audioplayer
sharedUserId          com.maxmpz                  -> com.auris
app label             Poweramp                    -> AurAudio
Java packages         com.maxmpz.audioplayer.*    -> com.auris.audioplayer.*
                      com.maxmpz.poweramp.*       -> com.auris.player.*
                      com.maxmpz.{widget,milk,dsp,app,utils,preference,equalizer}.*
                                                  -> com.auris.*
native lib            libpowerampcore.so          -> libauriscore.so
SONAME                libpowerampcore.so          -> libauriscore.so
System.loadLibrary    "powerampcore"              -> "auriscore"
JNI descriptors       com/maxmpz/... , com.maxmpz.. -> com/auris/..., com.auris...
milk preset tokens    poweramp1[inv]              -> auraudio1[inv]
resource files        poweramp_*                  -> auraudio_*
resource names        poweramp_* / pref_poweramp_* -> auraudio_* / pref_auraudio_*
UI strings            Poweramp / POWERAMP         -> AurAudio / AURAUDIO
URLs                  powerampapp.com             -> aurisapp.com
MIME                  vnd.maxmpz.*                -> vnd.auris.*
custom scheme         rstrpoweramp                -> rstrauris
API classes           PowerampAPI/Activity/Receiver/LogoPreference
                                                  -> AurAudioAPI/Activity/Receiver/LogoPreference
attribution           res/raw/oss.txt maxmpz      -> auris

LICENSE/PAYMENT PARITY (same as previous Poweramp patch)
- license state normalized to verified full (0x110) in:
    smali/com/auris/app/base/BaseApplication.smali  (native verification callback)
    smali/ׅ/jc.smali                                (persisted prefs restore)
- pending license-check state and purchase flags cleared on load
- trial ExpiredActivity removed from AndroidManifest
- purchase screens emptied: res/xml/{feature_packages,buy_methods,already_purchased}.xml
- feature-pack + license-status entries removed from res/xml/general.xml
- purchase FAQ entry removed from res/xml/support.xml
- Play Billing proxy activities, billing meta-data, BILLING permission,
  RuStore PayActivity removed from manifest (library classes remain inert)

VERIFIED
- builds with apktool 2.12.1 -> 25M APK
- 0 files in APK contain "poweramp" or "maxmpz"
- 0 missing JNI class descriptors for libauriscore.so
- manifest/XML class references resolve (AurAudioAPIReceiver, AurAudioAPIActivity,
  AurAudioLogoPreference)

Build: java -jar apktool_2.12.1.jar b /root/Apks/paws_auris_v2 -o paws_v2_auris.apk
