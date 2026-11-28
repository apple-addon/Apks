package wk;

/* JADX INFO: renamed from: wk.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6714d implements wk.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wk.H f82411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ wk.r f82412b;

    public C6714d(wk.H r1, wk.r r2) {
            r0 = this;
            r0.<init>()
            r0.f82411a = r1
            r0.f82412b = r2
            return
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r2 = this;
            wk.r r0 = r2.f82412b
            wk.H r2 = r2.f82411a
            r2.h()
            r0.close()     // Catch: java.lang.Throwable -> L19 java.io.IOException -> L1b
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L19 java.io.IOException -> L1b
            boolean r0 = r2.i()
            if (r0 != 0) goto L13
            return
        L13:
            r0 = 0
            java.io.IOException r2 = r2.k(r0)
            throw r2
        L19:
            r0 = move-exception
            goto L28
        L1b:
            r0 = move-exception
            boolean r1 = r2.i()     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto L23
            goto L27
        L23:
            java.io.IOException r0 = r2.k(r0)     // Catch: java.lang.Throwable -> L19
        L27:
            throw r0     // Catch: java.lang.Throwable -> L19
        L28:
            r2.i()
            throw r0
    }

    @Override // wk.I
    public final long m0(wk.C6716f r2, long r3) {
            r1 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.l.g(r2, r0)
            wk.r r0 = r1.f82412b
            wk.H r1 = r1.f82411a
            r1.h()
            long r2 = r0.m0(r2, r3)     // Catch: java.lang.Throwable -> L1d java.io.IOException -> L1f
            boolean r4 = r1.i()
            if (r4 != 0) goto L17
            return r2
        L17:
            r2 = 0
            java.io.IOException r1 = r1.k(r2)
            throw r1
        L1d:
            r2 = move-exception
            goto L2c
        L1f:
            r2 = move-exception
            boolean r3 = r1.i()     // Catch: java.lang.Throwable -> L1d
            if (r3 != 0) goto L27
            goto L2b
        L27:
            java.io.IOException r2 = r1.k(r2)     // Catch: java.lang.Throwable -> L1d
        L2b:
            throw r2     // Catch: java.lang.Throwable -> L1d
        L2c:
            r1.i()
            throw r2
    }

    @Override // wk.I
    public final wk.J q() {
            r0 = this;
            wk.H r0 = r0.f82411a
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AsyncTimeout.source("
            r0.<init>(r1)
            wk.r r2 = r2.f82412b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
