package wk;

/* JADX INFO: renamed from: wk.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6713c implements wk.G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wk.H f82409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ wk.y f82410b;

    public C6713c(wk.H r1, wk.y r2) {
            r0 = this;
            r0.<init>()
            r0.f82409a = r1
            r0.f82410b = r2
            return
    }

    @Override // wk.G
    public final void a0(wk.C6716f r8, long r9) {
            r7 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r8, r0)
            long r1 = r8.f82414b
            r3 = 0
            r5 = r9
            E0.x.l(r1, r3, r5)
        Ld:
            r0 = 0
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 <= 0) goto L61
            wk.D r2 = r8.f82413a
            kotlin.jvm.internal.l.d(r2)
        L18:
            r3 = 65536(0x10000, double:3.2379E-319)
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 >= 0) goto L32
            int r3 = r2.f82382c
            int r4 = r2.f82381b
            int r3 = r3 - r4
            long r3 = (long) r3
            long r0 = r0 + r3
            int r3 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r3 < 0) goto L2c
            r0 = r9
            goto L32
        L2c:
            wk.D r2 = r2.f82385f
            kotlin.jvm.internal.l.d(r2)
            goto L18
        L32:
            wk.y r2 = r7.f82410b
            wk.H r3 = r7.f82409a
            r3.h()
            r2.a0(r8, r0)     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4f
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4f
            boolean r2 = r3.i()
            if (r2 != 0) goto L46
            long r9 = r9 - r0
            goto Ld
        L46:
            r7 = 0
            java.io.IOException r7 = r3.k(r7)
            throw r7
        L4c:
            r0 = move-exception
            r7 = r0
            goto L5d
        L4f:
            r0 = move-exception
            r7 = r0
            boolean r8 = r3.i()     // Catch: java.lang.Throwable -> L4c
            if (r8 != 0) goto L58
            goto L5c
        L58:
            java.io.IOException r7 = r3.k(r7)     // Catch: java.lang.Throwable -> L4c
        L5c:
            throw r7     // Catch: java.lang.Throwable -> L4c
        L5d:
            r3.i()
            throw r7
        L61:
            return
    }

    @Override // wk.G, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r2 = this;
            wk.y r0 = r2.f82410b
            wk.H r2 = r2.f82409a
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

    @Override // wk.G, java.io.Flushable
    public final void flush() {
            r2 = this;
            wk.y r0 = r2.f82410b
            wk.H r2 = r2.f82409a
            r2.h()
            r0.flush()     // Catch: java.lang.Throwable -> L19 java.io.IOException -> L1b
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

    @Override // wk.G
    public final wk.J q() {
            r0 = this;
            wk.H r0 = r0.f82409a
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AsyncTimeout.sink("
            r0.<init>(r1)
            wk.y r2 = r2.f82410b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
