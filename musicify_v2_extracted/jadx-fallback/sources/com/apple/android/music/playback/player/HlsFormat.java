package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0010\u001a\u00020\u0011J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/playback/player/HlsFormat;", "", "audioGroupId", "", "codecs", "bitrate", "", "sampleRate", "<init>", "(Ljava/lang/String;Ljava/lang/String;II)V", "getAudioGroupId", "()Ljava/lang/String;", "getCodecs", "getBitrate", "()I", "getSampleRate", "isDolbyCodec", "", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HlsFormat {
    private final java.lang.String audioGroupId;
    private final int bitrate;
    private final java.lang.String codecs;
    private final int sampleRate;

    public HlsFormat() {
            r7 = this;
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public HlsFormat(java.lang.String r2, java.lang.String r3, int r4, int r5) {
            r1 = this;
            java.lang.String r0 = "audioGroupId"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "codecs"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.audioGroupId = r2
            r1.codecs = r3
            r1.bitrate = r4
            r1.sampleRate = r5
            return
    }

    public /* synthetic */ HlsFormat(java.lang.String r2, java.lang.String r3, int r4, int r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r1 = this;
            r7 = r6 & 1
            java.lang.String r0 = ""
            if (r7 == 0) goto L7
            r2 = r0
        L7:
            r7 = r6 & 2
            if (r7 == 0) goto Lc
            r3 = r0
        Lc:
            r7 = r6 & 4
            r0 = 0
            if (r7 == 0) goto L12
            r4 = r0
        L12:
            r6 = r6 & 8
            if (r6 == 0) goto L17
            r5 = r0
        L17:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ com.apple.android.music.playback.player.HlsFormat copy$default(com.apple.android.music.playback.player.HlsFormat r0, java.lang.String r1, java.lang.String r2, int r3, int r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            java.lang.String r1 = r0.audioGroupId
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            java.lang.String r2 = r0.codecs
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            int r3 = r0.bitrate
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            int r4 = r0.sampleRate
        L18:
            com.apple.android.music.playback.player.HlsFormat r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.audioGroupId
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.codecs
            return r0
    }

    public final int component3() {
            r0 = this;
            int r0 = r0.bitrate
            return r0
    }

    public final int component4() {
            r0 = this;
            int r0 = r0.sampleRate
            return r0
    }

    public final com.apple.android.music.playback.player.HlsFormat copy(java.lang.String r1, java.lang.String r2, int r3, int r4) {
            r0 = this;
            java.lang.String r0 = "audioGroupId"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "codecs"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.playback.player.HlsFormat r0 = new com.apple.android.music.playback.player.HlsFormat
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.playback.player.HlsFormat
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.playback.player.HlsFormat r5 = (com.apple.android.music.playback.player.HlsFormat) r5
            java.lang.String r1 = r4.audioGroupId
            java.lang.String r3 = r5.audioGroupId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.codecs
            java.lang.String r3 = r5.codecs
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            int r1 = r4.bitrate
            int r3 = r5.bitrate
            if (r1 == r3) goto L29
            return r2
        L29:
            int r4 = r4.sampleRate
            int r5 = r5.sampleRate
            if (r4 == r5) goto L30
            return r2
        L30:
            return r0
    }

    public final java.lang.String getAudioGroupId() {
            r0 = this;
            java.lang.String r0 = r0.audioGroupId
            return r0
    }

    public final int getBitrate() {
            r0 = this;
            int r0 = r0.bitrate
            return r0
    }

    public final java.lang.String getCodecs() {
            r0 = this;
            java.lang.String r0 = r0.codecs
            return r0
    }

    public final int getSampleRate() {
            r0 = this;
            int r0 = r0.sampleRate
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.audioGroupId
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.codecs
            int r0 = J3.C.a(r0, r1, r2)
            int r2 = r3.bitrate
            int r0 = I.W.a(r2, r0, r1)
            int r3 = r3.sampleRate
            int r3 = java.lang.Integer.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final boolean isDolbyCodec() {
            r2 = this;
            java.lang.String r0 = r2.codecs
            java.lang.String r1 = "ec+3"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L21
            java.lang.String r0 = r2.codecs
            java.lang.String r1 = "ec-3"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L21
            java.lang.String r2 = r2.codecs
            java.lang.String r0 = "ac-3"
            boolean r2 = kotlin.jvm.internal.l.c(r2, r0)
            if (r2 == 0) goto L1f
            goto L21
        L1f:
            r2 = 0
            return r2
        L21:
            r2 = 1
            return r2
    }

    public java.lang.String toString() {
            r6 = this;
            java.lang.String r0 = r6.audioGroupId
            java.lang.String r1 = r6.codecs
            int r2 = r6.bitrate
            int r6 = r6.sampleRate
            java.lang.String r3 = "HlsFormat(audioGroupId="
            java.lang.String r4 = ", codecs="
            java.lang.String r5 = ", bitrate="
            java.lang.StringBuilder r0 = A6.m.b(r3, r0, r4, r1, r5)
            r0.append(r2)
            java.lang.String r1 = ", sampleRate="
            r0.append(r1)
            r0.append(r6)
            java.lang.String r6 = ")"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
    }
}
