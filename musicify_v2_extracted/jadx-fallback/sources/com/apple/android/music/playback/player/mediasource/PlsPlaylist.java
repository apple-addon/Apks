package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlsPlaylist implements com.apple.android.music.playback.player.mediasource.IPlaylist {
    private java.util.ArrayList<java.lang.String> mStreamUrls;

    public PlsPlaylist() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mStreamUrls = r0
            return
    }

    public void addStreamUrl(java.lang.String r1) {
            r0 = this;
            java.util.ArrayList<java.lang.String> r0 = r0.mStreamUrls
            r0.add(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.IPlaylist
    public java.lang.String getStreamUrl(int r2) {
            r1 = this;
            java.util.ArrayList<java.lang.String> r0 = r1.mStreamUrls
            int r0 = r0.size()
            if (r2 >= r0) goto L11
            java.util.ArrayList<java.lang.String> r1 = r1.mStreamUrls
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            return r1
        L11:
            r1 = 0
            return r1
    }
}
