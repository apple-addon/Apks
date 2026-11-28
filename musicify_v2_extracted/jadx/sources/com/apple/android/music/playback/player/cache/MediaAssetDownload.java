package com.apple.android.music.playback.player.cache;

import android.os.ConditionVariable;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaAssetDownload {
    private volatile boolean cancelled;
    private final ConditionVariable dataCondition = new ConditionVariable(false);
    private volatile long bytesTotal = -1;
    private volatile long bytesWritten = 0;
    private volatile boolean completed = false;
    private volatile IOException error = null;

    public void appendBytes(long j10) {
        this.bytesWritten += j10;
        this.dataCondition.open();
    }

    public long getBytesTotal() {
        return this.bytesTotal;
    }

    public IOException getError() {
        return this.error;
    }

    public boolean hasBytesAvailable(long j10) {
        return this.completed || this.cancelled || this.bytesWritten - j10 > 0;
    }

    public boolean hasError() {
        return this.error != null;
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    public boolean isCompleted() {
        return this.completed;
    }

    public void setBytesTotal(long j10) {
        this.bytesTotal = j10;
        this.dataCondition.open();
    }

    public void setCancelled() {
        this.cancelled = true;
        this.dataCondition.open();
    }

    public void setCompleted() {
        if (this.bytesTotal == -1) {
            this.bytesTotal = this.bytesWritten;
        }
        this.completed = true;
        this.dataCondition.open();
    }

    public void setError(IOException iOException) {
        this.error = iOException;
        this.completed = true;
        this.dataCondition.open();
    }

    public void waitForData() {
        this.dataCondition.close();
        this.dataCondition.block();
    }
}
