package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class SequentialPlaybackQueueIndexGenerator implements com.apple.android.music.playback.queue.PlaybackQueueIndexGenerator {
    private int count;
    private int index;

    public SequentialPlaybackQueueIndexGenerator(int r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0, r2)
            return
    }

    public SequentialPlaybackQueueIndexGenerator(int r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.index = r1
            r0.count = r2
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueIndexGenerator
    public int nextIndex() {
            r2 = this;
            int r0 = r2.count
            if (r0 > 0) goto L6
            r2 = -1
            return r2
        L6:
            int r0 = r0 + (-1)
            r2.count = r0
            int r0 = r2.index
            int r1 = r0 + 1
            r2.index = r1
            return r0
    }
}
