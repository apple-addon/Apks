package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlsPlaylistParser implements com.google.android.exoplayer2.upstream.ParsingLoadable.Parser {
    private static final java.lang.String TAG = "PlsPlaylistParser";

    public PlsPlaylistParser() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
    public java.lang.Object parse(android.net.Uri r7, java.io.InputStream r8) {
            r6 = this;
            java.lang.String r6 = "playlist"
            com.apple.android.music.playback.player.mediasource.PlsPlaylist r7 = new com.apple.android.music.playback.player.mediasource.PlsPlaylist
            r7.<init>()
            com.apple.android.music.playback.player.mediasource.IniParser r0 = new com.apple.android.music.playback.player.mediasource.IniParser     // Catch: java.lang.Exception -> L30
            r0.<init>(r8)     // Catch: java.lang.Exception -> L30
            java.lang.String[] r8 = r0.getSectionKeys(r6)     // Catch: java.lang.Exception -> L30
            int r1 = r8.length     // Catch: java.lang.Exception -> L30
            r2 = 0
        L12:
            if (r2 >= r1) goto L30
            r3 = r8[r2]     // Catch: java.lang.Exception -> L30
            java.lang.String r4 = r3.trim()     // Catch: java.lang.Exception -> L30
            java.lang.String r4 = r4.toLowerCase()     // Catch: java.lang.Exception -> L30
            java.lang.String r5 = "file"
            boolean r4 = r4.startsWith(r5)     // Catch: java.lang.Exception -> L30
            if (r4 == 0) goto L2d
            java.lang.String r3 = r0.getSectionKeyValue(r6, r3)     // Catch: java.lang.Exception -> L30
            r7.addStreamUrl(r3)     // Catch: java.lang.Exception -> L30
        L2d:
            int r2 = r2 + 1
            goto L12
        L30:
            return r7
    }
}
