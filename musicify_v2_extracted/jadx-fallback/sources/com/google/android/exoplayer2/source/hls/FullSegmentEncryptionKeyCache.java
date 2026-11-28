package com.google.android.exoplayer2.source.hls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class FullSegmentEncryptionKeyCache {
    private final java.util.LinkedHashMap<android.net.Uri, byte[]> backingMap;


    public FullSegmentEncryptionKeyCache(int r7) {
            r6 = this;
            r6.<init>()
            com.google.android.exoplayer2.source.hls.FullSegmentEncryptionKeyCache$1 r0 = new com.google.android.exoplayer2.source.hls.FullSegmentEncryptionKeyCache$1
            int r2 = r7 + 1
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            r1 = r6
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r1.backingMap = r0
            return
    }

    public boolean containsUri(android.net.Uri r1) {
            r0 = this;
            java.util.LinkedHashMap<android.net.Uri, byte[]> r0 = r0.backingMap
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            boolean r0 = r0.containsKey(r1)
            return r0
    }

    public byte[] get(android.net.Uri r1) {
            r0 = this;
            if (r1 != 0) goto L4
            r0 = 0
            return r0
        L4:
            java.util.LinkedHashMap<android.net.Uri, byte[]> r0 = r0.backingMap
            java.lang.Object r0 = r0.get(r1)
            byte[] r0 = (byte[]) r0
            return r0
    }

    public byte[] put(android.net.Uri r1, byte[] r2) {
            r0 = this;
            java.util.LinkedHashMap<android.net.Uri, byte[]> r0 = r0.backingMap
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            android.net.Uri r1 = (android.net.Uri) r1
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            byte[] r2 = (byte[]) r2
            java.lang.Object r0 = r0.put(r1, r2)
            byte[] r0 = (byte[]) r0
            return r0
    }

    public byte[] remove(android.net.Uri r1) {
            r0 = this;
            java.util.LinkedHashMap<android.net.Uri, byte[]> r0 = r0.backingMap
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            java.lang.Object r0 = r0.remove(r1)
            byte[] r0 = (byte[]) r0
            return r0
    }
}
