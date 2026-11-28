package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CastPlaybackData {
    private CastError castError;
    private int currentIndex;
    private long currentPosition;
    private boolean playWhenReady;
    private int queueSize;
    private int queueStartIndex;
    private String repeateMode;
    private String shuffleMode;
    private int state;
    private boolean canSeek = false;
    private int queueHash = 0;

    public CastError getCastError() {
        return this.castError;
    }

    public long getCurrentPosition() {
        return this.currentPosition;
    }

    public int getCurrentQueueIndex() {
        return this.currentIndex;
    }

    public int getQueueHash() {
        return this.queueHash;
    }

    public int getQueueSize() {
        return this.queueSize;
    }

    public int getQueueStartIndex() {
        return this.queueStartIndex;
    }

    public int getState() {
        return this.state;
    }

    public boolean isCanSeek() {
        return this.canSeek;
    }

    public boolean isFirstConnection() {
        return this.queueHash == 0;
    }

    public void setQueueSize(int i10) {
        this.queueSize = i10;
    }

    public void setQueueStartIndex(int i10) {
        this.queueStartIndex = i10;
    }
}
