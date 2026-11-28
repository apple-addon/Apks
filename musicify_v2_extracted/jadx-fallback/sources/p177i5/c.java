package p177i5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements p316p5.c, androidx.room.InterfaceC2970d {
    public c() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
            r1 = this;
            monitor-enter(r1)
            r0 = 0
            throw r0     // Catch: java.lang.Throwable -> L3
        L3:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3
            throw r0
    }

    @Override // p316p5.c
    public final java.lang.String getDatabaseName() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // androidx.room.InterfaceC2970d
    public final p316p5.c getDelegate() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p316p5.c
    public final p316p5.b getWritableDatabase() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p316p5.c
    public final void setWriteAheadLoggingEnabled(boolean r1) {
            r0 = this;
            r0 = 0
            throw r0
    }
}
