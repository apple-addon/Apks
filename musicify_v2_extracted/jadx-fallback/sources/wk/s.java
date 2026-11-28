package wk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends wk.AbstractC6720j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.io.RandomAccessFile f82449d;

    public s(java.io.RandomAccessFile r1) {
            r0 = this;
            r0.<init>()
            r0.f82449d = r1
            return
    }

    @Override // wk.AbstractC6720j
    public final synchronized void a() {
            r1 = this;
            monitor-enter(r1)
            java.io.RandomAccessFile r0 = r1.f82449d     // Catch: java.lang.Throwable -> L8
            r0.close()     // Catch: java.lang.Throwable -> L8
            monitor-exit(r1)
            return
        L8:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            throw r0
    }

    @Override // wk.AbstractC6720j
    public final synchronized int b(long r2, byte[] r4, int r5, int r6) {
            r1 = this;
            monitor-enter(r1)
            java.lang.String r0 = "array"
            kotlin.jvm.internal.l.g(r4, r0)     // Catch: java.lang.Throwable -> L1f
            java.io.RandomAccessFile r0 = r1.f82449d     // Catch: java.lang.Throwable -> L1f
            r0.seek(r2)     // Catch: java.lang.Throwable -> L1f
            r2 = 0
        Lc:
            if (r2 >= r6) goto L21
            java.io.RandomAccessFile r3 = r1.f82449d     // Catch: java.lang.Throwable -> L1f
            int r0 = r6 - r2
            int r3 = r3.read(r4, r5, r0)     // Catch: java.lang.Throwable -> L1f
            r0 = -1
            if (r3 != r0) goto L1d
            if (r2 != 0) goto L21
            monitor-exit(r1)
            return r0
        L1d:
            int r2 = r2 + r3
            goto Lc
        L1f:
            r2 = move-exception
            goto L23
        L21:
            monitor-exit(r1)
            return r2
        L23:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1f
            throw r2
    }

    @Override // wk.AbstractC6720j
    public final synchronized long c() {
            r2 = this;
            monitor-enter(r2)
            java.io.RandomAccessFile r0 = r2.f82449d     // Catch: java.lang.Throwable -> L9
            long r0 = r0.length()     // Catch: java.lang.Throwable -> L9
            monitor-exit(r2)
            return r0
        L9:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L9
            throw r0
    }
}
