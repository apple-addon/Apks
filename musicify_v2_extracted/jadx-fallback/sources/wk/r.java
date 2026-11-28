package wk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements wk.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.InputStream f82447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wk.J f82448b;

    public r(java.io.InputStream r2, wk.J r3) {
            r1 = this;
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "timeout"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f82447a = r2
            r1.f82448b = r3
            return
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r0 = this;
            java.io.InputStream r0 = r0.f82447a
            r0.close()
            return
    }

    @Override // wk.I
    public final long m0(wk.C6716f r4, long r5) {
            r3 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 != 0) goto Lc
            return r0
        Lc:
            if (r2 < 0) goto L5b
            wk.J r0 = r3.f82448b     // Catch: java.lang.AssertionError -> L4d
            r0.f()     // Catch: java.lang.AssertionError -> L4d
            r0 = 1
            wk.D r0 = r4.S(r0)     // Catch: java.lang.AssertionError -> L4d
            int r1 = r0.f82382c     // Catch: java.lang.AssertionError -> L4d
            int r1 = 8192 - r1
            long r1 = (long) r1     // Catch: java.lang.AssertionError -> L4d
            long r5 = java.lang.Math.min(r5, r1)     // Catch: java.lang.AssertionError -> L4d
            int r5 = (int) r5     // Catch: java.lang.AssertionError -> L4d
            java.io.InputStream r3 = r3.f82447a     // Catch: java.lang.AssertionError -> L4d
            byte[] r6 = r0.f82380a     // Catch: java.lang.AssertionError -> L4d
            int r1 = r0.f82382c     // Catch: java.lang.AssertionError -> L4d
            int r3 = r3.read(r6, r1, r5)     // Catch: java.lang.AssertionError -> L4d
            r5 = -1
            if (r3 != r5) goto L41
            int r3 = r0.f82381b     // Catch: java.lang.AssertionError -> L4d
            int r5 = r0.f82382c     // Catch: java.lang.AssertionError -> L4d
            if (r3 != r5) goto L3e
            wk.D r3 = r0.a()     // Catch: java.lang.AssertionError -> L4d
            r4.f82413a = r3     // Catch: java.lang.AssertionError -> L4d
            wk.E.a(r0)     // Catch: java.lang.AssertionError -> L4d
        L3e:
            r3 = -1
            return r3
        L41:
            int r5 = r0.f82382c     // Catch: java.lang.AssertionError -> L4d
            int r5 = r5 + r3
            r0.f82382c = r5     // Catch: java.lang.AssertionError -> L4d
            long r5 = r4.f82414b     // Catch: java.lang.AssertionError -> L4d
            long r0 = (long) r3     // Catch: java.lang.AssertionError -> L4d
            long r5 = r5 + r0
            r4.f82414b = r5     // Catch: java.lang.AssertionError -> L4d
            return r0
        L4d:
            r3 = move-exception
            boolean r4 = wk.v.c(r3)
            if (r4 == 0) goto L5a
            java.io.IOException r4 = new java.io.IOException
            r4.<init>(r3)
            throw r4
        L5a:
            throw r3
        L5b:
            java.lang.String r3 = "byteCount < 0: "
            java.lang.String r3 = C3.J.b(r5, r3)
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    @Override // wk.I
    public final wk.J q() {
            r0 = this;
            wk.J r0 = r0.f82448b
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "source("
            r0.<init>(r1)
            java.io.InputStream r2 = r2.f82447a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
