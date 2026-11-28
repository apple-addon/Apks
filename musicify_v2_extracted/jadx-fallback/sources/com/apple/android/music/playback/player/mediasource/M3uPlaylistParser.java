package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class M3uPlaylistParser implements com.google.android.exoplayer2.upstream.ParsingLoadable.Parser {
    private static final java.lang.String TAG = "M3uPlaylistParser";

    public M3uPlaylistParser() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
    public java.lang.Object parse(android.net.Uri r2, java.io.InputStream r3) {
            r1 = this;
            com.apple.android.music.playback.player.mediasource.M3uPlaylist r1 = new com.apple.android.music.playback.player.mediasource.M3uPlaylist
            r1.<init>()
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L19
            java.io.InputStreamReader r0 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> L19
            r0.<init>(r3)     // Catch: java.lang.Exception -> L19
            r2.<init>(r0)     // Catch: java.lang.Exception -> L19
        Lf:
            java.lang.String r3 = r2.readLine()     // Catch: java.lang.Exception -> L19
            if (r3 == 0) goto L19
            r1.addStreamUrl(r3)     // Catch: java.lang.Exception -> L19
            goto Lf
        L19:
            return r1
    }
}
