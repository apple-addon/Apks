AurAudio — rebranded Poweramp source (com.auris.audioplayer)
============================================================

BEFORE -> AFTER
---------------
package              com.maxmpz.audioplayer        -> com.auris.audioplayer
sharedUserId         com.maxmpz                    -> com.auris
app label            Poweramp                      -> AurAudio
Java packages        com.maxmpz.audioplayer.*      -> com.auris.audioplayer.*
                     com.maxmpz.widget.*           -> com.auris.widget.*
                     com.maxmpz.milk.*             -> com.auris.milk.*
                     com.maxmpz.poweramp.*         -> com.auris.player.*
                     com.maxmpz.dsp/app/utils/...  -> com.auris.dsp/app/utils/...
native lib file      libpowerampcore.so            -> libauriscore.so
native SONAME        libpowerampcore.so            -> libauriscore.so
System.loadLibrary   "powerampcore"                -> "auriscore"
JNI class strings    com/maxmpz/... , com.maxmpz... -> com/auris/..., com.auris...
native class count   (32 old descriptors)          -> 44 com/auris/* strings, 0 old
milk preset tokens   poweramp1 / poweramp1inv      -> auris1 / auris1inv
resource files       poweramp_* logos/plugins/skins-> auraudio_*
                     poweramp_logo_pref*.xml       -> auraudio_logo_pref*.xml
resource names       poweramp_* strings/ids        -> auraudio_* / pref_auris_*
UI strings           "Poweramp"                   -> "AurAudio"
theme / attrs        (unchanged names)             -> (unchanged, values rebranded)
MIME types           vnd.maxmpz.row / .milk.row    -> vnd.auris.row / .milk.row
custom scheme        rstrpoweramp                  -> rstrauris
API classes          PowerampAPIReceiver           -> auraudioAPIReceiver
                     PowerampAPIActivity           -> auraudioAPIActivity
                     PowerampLogoPreference        -> auraudioLogoPreference
URLs                 powerampapp.com / forum.*     -> aurisapp.com
attribution file     res/raw/oss.txt "maxmpz"      -> "auris"
APK brand hits       92 files containing "Poweramp" -> 0 (verified in APK)

Native engine: DSP thread, DSPI plugin, AudioTrack/AAudio/OpenSL ES/Hi-Res/USB
Exclusive outputs retained. Only NUL-terminated strings were rewritten in the
.so; code, relocations and sections are byte-identical in size.

Build: java -jar apktool_2.12.1.jar b /root/Apks/paws_auris -o auris.apk
