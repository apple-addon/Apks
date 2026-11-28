package com.apple.android.music.playback.foothill.sinfs;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fJ\u001c\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\bJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bJ*\u0010\u0012\u001a\u00020\u00132\"\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\t0\tj\u0002`\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RB\u0010\u0006\u001a6\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\t0\u0007j\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;", "", "metadata", "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;", "<init>", "(Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;)V", "sinfsData", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "getMiniSinfsVersion", "", "getMiniSinfsSize", "getMiniSinfsByAdamId", "adamId", "getMiniSinfsByAdamIdAndFlavor", "flavor", "addMiniSinfsResponseData", "", "data", "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsResponseData;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MiniSinfsData {
    private final com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata metadata;
    private final java.util.HashMap<java.lang.String, java.util.Map<java.lang.String, java.lang.String>> sinfsData;

    public MiniSinfsData(com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r2) {
            r1 = this;
            java.lang.String r0 = "metadata"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.metadata = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r1.sinfsData = r2
            return
    }

    public final void addMiniSinfsResponseData(java.util.Map<java.lang.String, ? extends java.util.Map<java.lang.String, java.lang.String>> r4) {
            r3 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        Ld:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L27
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.util.HashMap<java.lang.String, java.util.Map<java.lang.String, java.lang.String>> r1 = r3.sinfsData
            java.lang.Object r2 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            r1.put(r2, r0)
            goto Ld
        L27:
            return
    }

    public final java.util.Map<java.lang.String, java.lang.String> getMiniSinfsByAdamId(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "adamId"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.HashMap<java.lang.String, java.util.Map<java.lang.String, java.lang.String>> r1 = r1.sinfsData
            java.lang.Object r1 = r1.get(r2)
            java.util.Map r1 = (java.util.Map) r1
            return r1
    }

    public final java.lang.String getMiniSinfsByAdamIdAndFlavor(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "adamId"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "flavor"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.HashMap<java.lang.String, java.util.Map<java.lang.String, java.lang.String>> r1 = r1.sinfsData
            java.lang.Object r1 = r1.get(r2)
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r1.get(r3)
            java.lang.String r1 = (java.lang.String) r1
            return r1
        L1b:
            r1 = 0
            return r1
    }

    public final int getMiniSinfsSize() {
            r0 = this;
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r0 = r0.metadata
            int r0 = r0.getSize()
            return r0
    }

    public final int getMiniSinfsVersion() {
            r0 = this;
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r0 = r0.metadata
            int r0 = r0.getVersion()
            return r0
    }
}
