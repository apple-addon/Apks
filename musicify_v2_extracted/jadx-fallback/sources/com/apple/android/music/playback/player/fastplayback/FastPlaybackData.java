package com.apple.android.music.playback.player.fastplayback;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0013\u001a\u00020\u0014J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackData;", "", "assetUrl", "", "miniSinf", "size", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getAssetUrl", "()Ljava/lang/String;", "setAssetUrl", "(Ljava/lang/String;)V", "getMiniSinf", "setMiniSinf", "getSize", "()J", "setSize", "(J)V", "isValid", "", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FastPlaybackData {
    private java.lang.String assetUrl;
    private java.lang.String miniSinf;
    private long size;

    public FastPlaybackData() {
            r7 = this;
            r5 = 7
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r5, r6)
            return
    }

    public FastPlaybackData(java.lang.String r2, java.lang.String r3, long r4) {
            r1 = this;
            java.lang.String r0 = "assetUrl"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "miniSinf"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.assetUrl = r2
            r1.miniSinf = r3
            r1.size = r4
            return
    }

    public /* synthetic */ FastPlaybackData(java.lang.String r1, java.lang.String r2, long r3, int r5, kotlin.jvm.internal.C5263g r6) {
            r0 = this;
            r6 = r5 & 1
            if (r6 == 0) goto L9
            java.lang.String r1 = new java.lang.String
            r1.<init>()
        L9:
            r6 = r5 & 2
            if (r6 == 0) goto L12
            java.lang.String r2 = new java.lang.String
            r2.<init>()
        L12:
            r5 = r5 & 4
            if (r5 == 0) goto L18
            r3 = -1
        L18:
            r0.<init>(r1, r2, r3)
            return
    }

    public static /* synthetic */ com.apple.android.music.playback.player.fastplayback.FastPlaybackData copy$default(com.apple.android.music.playback.player.fastplayback.FastPlaybackData r0, java.lang.String r1, java.lang.String r2, long r3, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            java.lang.String r1 = r0.assetUrl
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            java.lang.String r2 = r0.miniSinf
        Lc:
            r5 = r5 & 4
            if (r5 == 0) goto L12
            long r3 = r0.size
        L12:
            com.apple.android.music.playback.player.fastplayback.FastPlaybackData r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.assetUrl
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.miniSinf
            return r0
    }

    public final long component3() {
            r2 = this;
            long r0 = r2.size
            return r0
    }

    public final com.apple.android.music.playback.player.fastplayback.FastPlaybackData copy(java.lang.String r1, java.lang.String r2, long r3) {
            r0 = this;
            java.lang.String r0 = "assetUrl"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "miniSinf"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.playback.player.fastplayback.FastPlaybackData r0 = new com.apple.android.music.playback.player.fastplayback.FastPlaybackData
            r0.<init>(r1, r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof com.apple.android.music.playback.player.fastplayback.FastPlaybackData
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.playback.player.fastplayback.FastPlaybackData r6 = (com.apple.android.music.playback.player.fastplayback.FastPlaybackData) r6
            java.lang.String r1 = r5.assetUrl
            java.lang.String r3 = r6.assetUrl
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r5.miniSinf
            java.lang.String r3 = r6.miniSinf
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            long r3 = r5.size
            long r5 = r6.size
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 == 0) goto L2b
            return r2
        L2b:
            return r0
    }

    public final java.lang.String getAssetUrl() {
            r0 = this;
            java.lang.String r0 = r0.assetUrl
            return r0
    }

    public final java.lang.String getMiniSinf() {
            r0 = this;
            java.lang.String r0 = r0.miniSinf
            return r0
    }

    public final long getSize() {
            r2 = this;
            long r0 = r2.size
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.assetUrl
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.miniSinf
            int r0 = J3.C.a(r0, r1, r2)
            long r1 = r3.size
            int r3 = java.lang.Long.hashCode(r1)
            int r3 = r3 + r0
            return r3
    }

    public final boolean isValid() {
            r1 = this;
            java.lang.String r0 = r1.assetUrl
            int r0 = r0.length()
            if (r0 <= 0) goto L12
            java.lang.String r1 = r1.miniSinf
            int r1 = r1.length()
            if (r1 <= 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final void setAssetUrl(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.assetUrl = r2
            return
    }

    public final void setMiniSinf(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.miniSinf = r2
            return
    }

    public final void setSize(long r1) {
            r0 = this;
            r0.size = r1
            return
    }

    public java.lang.String toString() {
            r6 = this;
            java.lang.String r0 = r6.assetUrl
            java.lang.String r1 = r6.miniSinf
            long r2 = r6.size
            java.lang.String r6 = "FastPlaybackData(assetUrl="
            java.lang.String r4 = ", miniSinf="
            java.lang.String r5 = ", size="
            java.lang.StringBuilder r6 = A6.m.b(r6, r0, r4, r1, r5)
            java.lang.String r0 = ")"
            java.lang.String r6 = F9.k.b(r2, r0, r6)
            return r6
    }
}
