AurAudio Music — rebranded HiByMusic source (com.auraudio.music)
===============================================================

BEFORE -> AFTER
---------------
package            com.hiby.music                 -> com.auraudio.music
app label          HiByMusic                      -> AurAudio
app classes        com.hiby.music.*                -> com.auraudio.music.*
                   com.hiby.eby.*                  -> com.auraudio.eby.*
                   com.hiby.xqrcode/dlna/...       -> com.auraudio.* (non-JNI modules)
JNI class trees    com.hiby.music.sdk.**  (18)     -> KEPT com.hiby.music.sdk.**
                   com.hiby.dlna.**       (52)     -> KEPT com.hiby.dlna.**
                   com.hiby.uatlib.**     (41)     -> KEPT com.hiby.uatlib.**
                   com.hiby.usbhid.**     (4)      -> KEPT com.hiby.usbhid.**
                   com.hiby.music.smartlink.** (135)-> KEPT
                   com.hiby.music.roon.**  (28)     -> KEPT
native .so files   unchanged (libhibyservice.so, libhibylink.so,
                   libhibylinkServer.so, libdlnaserver.so, libuatlib.so,
                   libraat-hiby-app.so, ...)        -> unchanged, hashes identical
exported JNI       Java_com_hiby_music_*           -> unchanged (must match classes)
resource files     hiby* drawables/layouts/raw     -> auraudio* (30 files)
resource names     hiby* strings/ids/styles        -> auraudio*
                   Theme.Hibymusicandroid          -> Theme.AurAudiomusicandroid
UI strings         HiByMusic / HiBy Music          -> AurAudio
                   HiByLink / HiByLink ...         -> AurAudioLink
                   hiby / HIBY                     -> auraudio / AURAUDIO
URLs               *.hiby.com (dataserver, pay, ota,
                   advert, googleorder, track, www) -> *.auraudio.com
                   hiby3server                     -> auraudioserver
assets             hibymusic_*.html (privacy/terms/
                   sdk info/user agreement)         -> auraudiomusic_*.html
                   easygo.json client/activity      -> com.auraudio.music.*
MSAL redirect      msauth://com.hiby.music/<hash>   -> msauth://com.auraudio.music/<hash>
res/raw cert       hibymusic.cer                   -> auraudiomusic.cer
accounts/emails    @hibymusic.com, service@hiby.com -> @auraudio.com

Unchanged by design: JNI-facing class names above and binary skin APKs /
audio-plugin .so blobs, because the native engines resolve them by exact name.

Build: java -jar apktool_2.12.1.jar b /root/Apks/hibs_rebranded -o auraudio_music.apk
