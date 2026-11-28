package com.google.android.exoplayer2.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ConditionVariable {
    private boolean isOpen;

    public ConditionVariable() {
            r0 = this;
            r0.<init>()
            return
    }

    public synchronized void block() throws java.lang.InterruptedException {
            r1 = this;
            monitor-enter(r1)
        L1:
            boolean r0 = r1.isOpen     // Catch: java.lang.Throwable -> L9
            if (r0 != 0) goto Lb
            r1.wait()     // Catch: java.lang.Throwable -> L9
            goto L1
        L9:
            r0 = move-exception
            goto Ld
        Lb:
            monitor-exit(r1)
            return
        Ld:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
            throw r0
    }

    public synchronized boolean block(long r5) throws java.lang.InterruptedException {
            r4 = this;
            monitor-enter(r4)
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L18
            long r5 = r5 + r0
        L6:
            boolean r2 = r4.isOpen     // Catch: java.lang.Throwable -> L18
            if (r2 != 0) goto L1a
            int r3 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r3 >= 0) goto L1a
            long r0 = r5 - r0
            r4.wait(r0)     // Catch: java.lang.Throwable -> L18
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L18
            goto L6
        L18:
            r5 = move-exception
            goto L1c
        L1a:
            monitor-exit(r4)
            return r2
        L1c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    public synchronized boolean close() {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.isOpen     // Catch: java.lang.Throwable -> L8
            r1 = 0
            r2.isOpen = r1     // Catch: java.lang.Throwable -> L8
            monitor-exit(r2)
            return r0
        L8:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L8
            throw r0
    }

    public synchronized boolean isOpen() {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.isOpen     // Catch: java.lang.Throwable -> L5
            monitor-exit(r1)
            return r0
        L5:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5
            throw r0
    }

    public synchronized boolean open() {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.isOpen     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto L8
            monitor-exit(r1)
            r1 = 0
            return r1
        L8:
            r0 = 1
            r1.isOpen = r0     // Catch: java.lang.Throwable -> L10
            r1.notifyAll()     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)
            return r0
        L10:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r0
    }
}
