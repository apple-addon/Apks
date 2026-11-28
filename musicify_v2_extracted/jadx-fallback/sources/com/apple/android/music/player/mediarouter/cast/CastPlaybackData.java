package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CastPlaybackData {
    private boolean canSeek;
    private com.apple.android.music.player.mediarouter.cast.CastError castError;
    private int currentIndex;
    private long currentPosition;
    private boolean playWhenReady;
    private int queueHash;
    private int queueSize;
    private int queueStartIndex;
    private java.lang.String repeateMode;
    private java.lang.String shuffleMode;
    private int state;

    public CastPlaybackData() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.canSeek = r0
            r1.queueHash = r0
            return
    }

    public com.apple.android.music.player.mediarouter.cast.CastError getCastError() {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastError r0 = r0.castError
            return r0
    }

    public long getCurrentPosition() {
            r2 = this;
            long r0 = r2.currentPosition
            return r0
    }

    public int getCurrentQueueIndex() {
            r0 = this;
            int r0 = r0.currentIndex
            return r0
    }

    public int getQueueHash() {
            r0 = this;
            int r0 = r0.queueHash
            return r0
    }

    public int getQueueSize() {
            r0 = this;
            int r0 = r0.queueSize
            return r0
    }

    public int getQueueStartIndex() {
            r0 = this;
            int r0 = r0.queueStartIndex
            return r0
    }

    public int getState() {
            r0 = this;
            int r0 = r0.state
            return r0
    }

    public boolean isCanSeek() {
            r0 = this;
            boolean r0 = r0.canSeek
            return r0
    }

    public boolean isFirstConnection() {
            r0 = this;
            int r0 = r0.queueHash
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public void setQueueSize(int r1) {
            r0 = this;
            r0.queueSize = r1
            return
    }

    public void setQueueStartIndex(int r1) {
            r0 = this;
            r0.queueStartIndex = r1
            return
    }
}
