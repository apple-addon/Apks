package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PartialShufflePlaybackQueueIndexGenerator implements com.apple.android.music.playback.queue.PlaybackQueueIndexGenerator {
    private int currentPosition;
    private java.util.ArrayList<com.apple.android.music.playback.queue.PlaybackQueueIndexGenerator> generators;
    private int shuffleWindowSize;

    public PartialShufflePlaybackQueueIndexGenerator(int r3, int r4, int r5) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.currentPosition = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.generators = r0
            r2.shuffleWindowSize = r5
            com.apple.android.music.playback.queue.ShuffledPlaybackQueueIndexGenerator r1 = new com.apple.android.music.playback.queue.ShuffledPlaybackQueueIndexGenerator
            r1.<init>(r3, r5)
            r0.add(r1)
            java.util.ArrayList<com.apple.android.music.playback.queue.PlaybackQueueIndexGenerator> r2 = r2.generators
            com.apple.android.music.playback.queue.SequentialPlaybackQueueIndexGenerator r3 = new com.apple.android.music.playback.queue.SequentialPlaybackQueueIndexGenerator
            int r4 = r4 - r5
            r3.<init>(r5, r4)
            r2.add(r3)
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueIndexGenerator
    public int nextIndex() {
            r3 = this;
            int r0 = r3.currentPosition
            int r1 = r3.shuffleWindowSize
            r2 = 1
            if (r0 >= r1) goto L15
            java.util.ArrayList<com.apple.android.music.playback.queue.PlaybackQueueIndexGenerator> r0 = r3.generators
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.playback.queue.PlaybackQueueIndexGenerator r0 = (com.apple.android.music.playback.queue.PlaybackQueueIndexGenerator) r0
            int r0 = r0.nextIndex()
            goto L21
        L15:
            java.util.ArrayList<com.apple.android.music.playback.queue.PlaybackQueueIndexGenerator> r0 = r3.generators
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.playback.queue.PlaybackQueueIndexGenerator r0 = (com.apple.android.music.playback.queue.PlaybackQueueIndexGenerator) r0
            int r0 = r0.nextIndex()
        L21:
            int r1 = r3.currentPosition
            int r1 = r1 + r2
            r3.currentPosition = r1
            return r0
    }
}
