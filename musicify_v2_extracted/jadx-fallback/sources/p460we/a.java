package p460we;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends java.lang.Thread {
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
            r1 = this;
            r0 = 19
            android.os.Process.setThreadPriority(r0)
            monitor-enter(r1)
        L6:
            r1.wait()     // Catch: java.lang.Throwable -> La java.lang.InterruptedException -> Lc
            goto L6
        La:
            r0 = move-exception
            goto Le
        Lc:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            return
        Le:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
