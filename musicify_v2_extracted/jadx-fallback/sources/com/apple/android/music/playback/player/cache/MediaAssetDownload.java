package com.apple.android.music.playback.player.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaAssetDownload {
    private volatile long bytesTotal;
    private volatile long bytesWritten;
    private volatile boolean cancelled;
    private volatile boolean completed;
    private final android.os.ConditionVariable dataCondition;
    private volatile java.io.IOException error;

    public MediaAssetDownload() {
            r4 = this;
            r4.<init>()
            android.os.ConditionVariable r0 = new android.os.ConditionVariable
            r1 = 0
            r0.<init>(r1)
            r4.dataCondition = r0
            r2 = -1
            r4.bytesTotal = r2
            r2 = 0
            r4.bytesWritten = r2
            r4.completed = r1
            r0 = 0
            r4.error = r0
            return
    }

    public void appendBytes(long r3) {
            r2 = this;
            long r0 = r2.bytesWritten
            long r0 = r0 + r3
            r2.bytesWritten = r0
            android.os.ConditionVariable r2 = r2.dataCondition
            r2.open()
            return
    }

    public long getBytesTotal() {
            r2 = this;
            long r0 = r2.bytesTotal
            return r0
    }

    public java.io.IOException getError() {
            r0 = this;
            java.io.IOException r0 = r0.error
            return r0
    }

    public boolean hasBytesAvailable(long r3) {
            r2 = this;
            boolean r0 = r2.completed
            if (r0 != 0) goto L14
            boolean r0 = r2.cancelled
            if (r0 != 0) goto L14
            long r0 = r2.bytesWritten
            long r0 = r0 - r3
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto L12
            goto L14
        L12:
            r2 = 0
            return r2
        L14:
            r2 = 1
            return r2
    }

    public boolean hasError() {
            r0 = this;
            java.io.IOException r0 = r0.error
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public boolean isCancelled() {
            r0 = this;
            boolean r0 = r0.cancelled
            return r0
    }

    public boolean isCompleted() {
            r0 = this;
            boolean r0 = r0.completed
            return r0
    }

    public void setBytesTotal(long r1) {
            r0 = this;
            r0.bytesTotal = r1
            android.os.ConditionVariable r0 = r0.dataCondition
            r0.open()
            return
    }

    public void setCancelled() {
            r1 = this;
            r0 = 1
            r1.cancelled = r0
            android.os.ConditionVariable r1 = r1.dataCondition
            r1.open()
            return
    }

    public void setCompleted() {
            r4 = this;
            long r0 = r4.bytesTotal
            r2 = -1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Lc
            long r0 = r4.bytesWritten
            r4.bytesTotal = r0
        Lc:
            r0 = 1
            r4.completed = r0
            android.os.ConditionVariable r4 = r4.dataCondition
            r4.open()
            return
    }

    public void setError(java.io.IOException r1) {
            r0 = this;
            r0.error = r1
            r1 = 1
            r0.completed = r1
            android.os.ConditionVariable r0 = r0.dataCondition
            r0.open()
            return
    }

    public void waitForData() {
            r1 = this;
            android.os.ConditionVariable r0 = r1.dataCondition
            r0.close()
            android.os.ConditionVariable r1 = r1.dataCondition
            r1.block()
            return
    }
}
