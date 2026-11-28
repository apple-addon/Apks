package lk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements wk.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f64552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ wk.InterfaceC6718h f64553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ jk.C5164c.d f64554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wk.B f64555d;

    public b(wk.InterfaceC6718h r1, jk.C5164c.d r2, wk.B r3) {
            r0 = this;
            r0.<init>()
            r0.f64553b = r1
            r0.f64554c = r2
            r0.f64555d = r3
            return
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws java.io.IOException {
            r1 = this;
            boolean r0 = r1.f64552a
            if (r0 != 0) goto L14
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            boolean r0 = kk.b.h(r1)
            if (r0 != 0) goto L14
            r0 = 1
            r1.f64552a = r0
            jk.c$d r0 = r1.f64554c
            r0.a()
        L14:
            wk.h r1 = r1.f64553b
            r1.close()
            return
    }

    @Override // wk.I
    public final long m0(wk.C6716f r10, long r11) throws java.io.IOException {
            r9 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.l.g(r10, r0)
            r1 = 1
            wk.h r0 = r9.f64553b     // Catch: java.io.IOException -> L2c
            long r6 = r0.m0(r10, r11)     // Catch: java.io.IOException -> L2c
            r11 = -1
            int r0 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            wk.B r8 = r9.f64555d
            if (r0 != 0) goto L1e
            boolean r10 = r9.f64552a
            if (r10 != 0) goto L1d
            r9.f64552a = r1
            r8.close()
        L1d:
            return r11
        L1e:
            long r11 = r10.f82414b
            long r4 = r11 - r6
            wk.f r3 = r8.f82374b
            r2 = r10
            r2.c(r3, r4, r6)
            r8.a()
            return r6
        L2c:
            r0 = move-exception
            r10 = r0
            boolean r11 = r9.f64552a
            if (r11 != 0) goto L39
            r9.f64552a = r1
            jk.c$d r9 = r9.f64554c
            r9.a()
        L39:
            throw r10
    }

    @Override // wk.I
    public final wk.J q() {
            r0 = this;
            wk.h r0 = r0.f64553b
            wk.J r0 = r0.q()
            return r0
    }
}
