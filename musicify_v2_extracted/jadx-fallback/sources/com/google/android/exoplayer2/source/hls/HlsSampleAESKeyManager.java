package com.google.android.exoplayer2.source.hls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class HlsSampleAESKeyManager {
    private int currentKeyHashCode;
    private java.util.LinkedList<com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager.HlsSampleAESKey> sampleAESKeys;

    /* JADX INFO: compiled from: MusicApp */
    public static class HlsSampleAESKey {
        public final byte[] aesSampleKey;
        public final int encryptionMethodType;
        public final boolean persistentKey;
        public final int sourceId;

        public HlsSampleAESKey(int r1, byte[] r2, int r3, boolean r4) {
                r0 = this;
                r0.<init>()
                r0.sourceId = r1
                r0.aesSampleKey = r2
                r0.encryptionMethodType = r3
                r0.persistentKey = r4
                return
        }
    }

    public HlsSampleAESKeyManager() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.currentKeyHashCode = r0
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            r1.sampleAESKeys = r0
            return
    }

    public void addSampleKey(int r3, byte[] r4, int r5, boolean r6) {
            r2 = this;
            java.util.LinkedList<com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager$HlsSampleAESKey> r0 = r2.sampleAESKeys
            com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager$HlsSampleAESKey r1 = new com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager$HlsSampleAESKey
            r1.<init>(r3, r4, r5, r6)
            r0.add(r1)
            if (r4 != 0) goto Ld
            goto L10
        Ld:
            r4.hashCode()
        L10:
            java.util.LinkedList<com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager$HlsSampleAESKey> r2 = r2.sampleAESKeys
            r2.size()
            return
    }

    public void clear() {
            r0 = this;
            java.util.LinkedList<com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager$HlsSampleAESKey> r0 = r0.sampleAESKeys
            r0.clear()
            return
    }

    public com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager.HlsSampleAESKey getSampleKey(int r4) {
            r3 = this;
            java.util.LinkedList<com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager$HlsSampleAESKey> r0 = r3.sampleAESKeys
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L17
            java.lang.Object r1 = r0.next()
            com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager$HlsSampleAESKey r1 = (com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager.HlsSampleAESKey) r1
            int r2 = r1.sourceId
            if (r2 != r4) goto L6
            goto L18
        L17:
            r1 = 0
        L18:
            byte[] r4 = r1.aesSampleKey
            if (r4 == 0) goto L33
            int r0 = r3.currentKeyHashCode
            if (r0 == 0) goto L26
            int r4 = r4.hashCode()
            if (r0 == r4) goto L33
        L26:
            byte[] r4 = r1.aesSampleKey
            r4.hashCode()
            byte[] r4 = r1.aesSampleKey
            int r4 = r4.hashCode()
            r3.currentKeyHashCode = r4
        L33:
            return r1
    }

    public boolean isEmpty() {
            r0 = this;
            java.util.LinkedList<com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager$HlsSampleAESKey> r0 = r0.sampleAESKeys
            boolean r0 = r0.isEmpty()
            return r0
    }

    public com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager.HlsSampleAESKey peekLastSampleKey() {
            r0 = this;
            java.util.LinkedList<com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager$HlsSampleAESKey> r0 = r0.sampleAESKeys
            java.lang.Object r0 = r0.peekLast()
            com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager$HlsSampleAESKey r0 = (com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager.HlsSampleAESKey) r0
            return r0
    }

    public void removeSampleKey(int r3) {
            r2 = this;
            java.util.LinkedList<com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager$HlsSampleAESKey> r2 = r2.sampleAESKeys
            java.util.Iterator r2 = r2.iterator()
        L6:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1e
            java.lang.Object r0 = r2.next()
            com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager$HlsSampleAESKey r0 = (com.google.android.exoplayer2.source.hls.HlsSampleAESKeyManager.HlsSampleAESKey) r0
            int r1 = r0.sourceId
            if (r1 != r3) goto L6
            byte[] r3 = r0.aesSampleKey
            r3.hashCode()
            r2.remove()
        L1e:
            return
    }
}
