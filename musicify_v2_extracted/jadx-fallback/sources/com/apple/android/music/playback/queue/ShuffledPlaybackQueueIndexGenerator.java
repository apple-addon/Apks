package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class ShuffledPlaybackQueueIndexGenerator implements com.apple.android.music.playback.queue.PlaybackQueueIndexGenerator {
    private final int count;
    private final java.util.BitSet createdIndices;
    private final int firstIndex;
    private final java.util.Random random;

    public ShuffledPlaybackQueueIndexGenerator(int r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.firstIndex = r1
            r0.count = r2
            java.util.Random r1 = new java.util.Random
            r1.<init>()
            r0.random = r1
            java.util.BitSet r1 = new java.util.BitSet
            r1.<init>(r2)
            r0.createdIndices = r1
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueIndexGenerator
    public int nextIndex() {
            r3 = this;
            int r0 = r3.firstIndex
            r1 = -1
            if (r0 == r1) goto L17
            java.util.BitSet r2 = r3.createdIndices
            boolean r0 = r2.get(r0)
            if (r0 != 0) goto L17
            java.util.BitSet r0 = r3.createdIndices
            int r1 = r3.firstIndex
            r0.set(r1)
            int r3 = r3.firstIndex
            return r3
        L17:
            java.util.BitSet r0 = r3.createdIndices
            int r0 = r0.cardinality()
            int r2 = r3.count
            if (r0 != r2) goto L22
            return r1
        L22:
            java.util.Random r0 = r3.random
            int r0 = r0.nextInt(r2)
        L28:
            java.util.BitSet r1 = r3.createdIndices
            boolean r1 = r1.get(r0)
            if (r1 == 0) goto L39
            java.util.Random r0 = r3.random
            int r1 = r3.count
            int r0 = r0.nextInt(r1)
            goto L28
        L39:
            java.util.BitSet r3 = r3.createdIndices
            r3.set(r0)
            return r0
    }
}
