package wk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements wk.G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.OutputStream f82453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wk.J f82454b;

    public y(java.io.OutputStream r1, wk.J r2) {
            r0 = this;
            r0.<init>()
            r0.f82453a = r1
            r0.f82454b = r2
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
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 <= 0) goto L4b
            wk.J r0 = r7.f82454b
            r0.f()
            wk.D r0 = r8.f82413a
            kotlin.jvm.internal.l.d(r0)
            int r1 = r0.f82382c
            int r2 = r0.f82381b
            int r1 = r1 - r2
            long r1 = (long) r1
            long r1 = java.lang.Math.min(r9, r1)
            int r1 = (int) r1
            byte[] r2 = r0.f82380a
            int r3 = r0.f82381b
            java.io.OutputStream r4 = r7.f82453a
            r4.write(r2, r3, r1)
            int r2 = r0.f82381b
            int r2 = r2 + r1
            r0.f82381b = r2
            long r3 = (long) r1
            long r9 = r9 - r3
            long r5 = r8.f82414b
            long r5 = r5 - r3
            r8.f82414b = r5
            int r1 = r0.f82382c
            if (r2 != r1) goto Ld
            wk.D r1 = r0.a()
            r8.f82413a = r1
            wk.E.a(r0)
            goto Ld
        L4b:
            return
    }

    @Override // wk.G, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r0 = this;
            java.io.OutputStream r0 = r0.f82453a
            r0.close()
            return
    }

    @Override // wk.G, java.io.Flushable
    public final void flush() {
            r0 = this;
            java.io.OutputStream r0 = r0.f82453a
            r0.flush()
            return
    }

    @Override // wk.G
    public final wk.J q() {
            r0 = this;
            wk.J r0 = r0.f82454b
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "sink("
            r0.<init>(r1)
            java.io.OutputStream r2 = r2.f82453a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
