package com.apple.android.music.playback.foothill.sinfs;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;", "", "version", "", "size", "fetchUrl", "", "<init>", "(IILjava/lang/String;)V", "getVersion", "()I", "getSize", "getFetchUrl", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MiniSinfsMetadata {
    private final java.lang.String fetchUrl;
    private final int size;
    private final int version;

    public MiniSinfsMetadata() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public MiniSinfsMetadata(int r2, int r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "fetchUrl"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.version = r2
            r1.size = r3
            r1.fetchUrl = r4
            return
    }

    public /* synthetic */ MiniSinfsMetadata(int r1, int r2, java.lang.String r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r0 = this;
            r5 = r4 & 1
            if (r5 == 0) goto L5
            r1 = -1
        L5:
            r5 = r4 & 2
            if (r5 == 0) goto La
            r2 = 0
        La:
            r4 = r4 & 4
            if (r4 == 0) goto L13
            java.lang.String r3 = new java.lang.String
            r3.<init>()
        L13:
            r0.<init>(r1, r2, r3)
            return
    }

    public static /* synthetic */ com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata copy$default(com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r0, int r1, int r2, java.lang.String r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            int r1 = r0.version
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            int r2 = r0.size
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            java.lang.String r3 = r0.fetchUrl
        L12:
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final int component1() {
            r0 = this;
            int r0 = r0.version
            return r0
    }

    public final int component2() {
            r0 = this;
            int r0 = r0.size
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.fetchUrl
            return r0
    }

    public final com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata copy(int r1, int r2, java.lang.String r3) {
            r0 = this;
            java.lang.String r0 = "fetchUrl"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r0 = new com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata
            r0.<init>(r1, r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r5 = (com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata) r5
            int r1 = r4.version
            int r3 = r5.version
            if (r1 == r3) goto L13
            return r2
        L13:
            int r1 = r4.size
            int r3 = r5.size
            if (r1 == r3) goto L1a
            return r2
        L1a:
            java.lang.String r4 = r4.fetchUrl
            java.lang.String r5 = r5.fetchUrl
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L25
            return r2
        L25:
            return r0
    }

    public final java.lang.String getFetchUrl() {
            r0 = this;
            java.lang.String r0 = r0.fetchUrl
            return r0
    }

    public final int getSize() {
            r0 = this;
            int r0 = r0.size
            return r0
    }

    public final int getVersion() {
            r0 = this;
            int r0 = r0.version
            return r0
    }

    public int hashCode() {
            r3 = this;
            int r0 = r3.version
            int r0 = java.lang.Integer.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.size
            int r0 = I.W.a(r2, r0, r1)
            java.lang.String r3 = r3.fetchUrl
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public java.lang.String toString() {
            r5 = this;
            int r0 = r5.version
            int r1 = r5.size
            java.lang.String r5 = r5.fetchUrl
            java.lang.String r2 = "MiniSinfsMetadata(version="
            java.lang.String r3 = ", size="
            java.lang.String r4 = ", fetchUrl="
            java.lang.StringBuilder r0 = A.e.d(r2, r0, r3, r1, r4)
            java.lang.String r1 = ")"
            java.lang.String r5 = J3.B.a(r0, r5, r1)
            return r5
    }
}
