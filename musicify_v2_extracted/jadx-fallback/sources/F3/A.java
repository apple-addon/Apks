package F3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A implements F3.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F3.f f3704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f3705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.net.Uri f3706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.Map<java.lang.String, java.util.List<java.lang.String>> f3707d;

    public A(F3.f r1) {
            r0 = this;
            r0.<init>()
            r1.getClass()
            r0.f3704a = r1
            android.net.Uri r1 = android.net.Uri.EMPTY
            r0.f3706c = r1
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            r0.f3707d = r1
            return
    }

    @Override // F3.f
    public final void a(F3.C r1) {
            r0 = this;
            r1.getClass()
            F3.f r0 = r0.f3704a
            r0.a(r1)
            return
    }

    @Override // F3.f
    public final long b(F3.n r4) throws java.io.IOException {
            r3 = this;
            F3.f r0 = r3.f3704a
            android.net.Uri r1 = r4.f3759a
            r3.f3706c = r1
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            r3.f3707d = r1
            long r1 = r0.b(r4)     // Catch: java.lang.Throwable -> L1d
            android.net.Uri r4 = r0.getUri()
            if (r4 == 0) goto L16
            r3.f3706c = r4
        L16:
            java.util.Map r4 = r0.getResponseHeaders()
            r3.f3707d = r4
            return r1
        L1d:
            r4 = move-exception
            android.net.Uri r1 = r0.getUri()
            if (r1 == 0) goto L26
            r3.f3706c = r1
        L26:
            java.util.Map r0 = r0.getResponseHeaders()
            r3.f3707d = r0
            throw r4
    }

    @Override // F3.f
    public final void close() throws java.io.IOException {
            r0 = this;
            F3.f r0 = r0.f3704a
            r0.close()
            return
    }

    @Override // F3.f
    public final java.util.Map<java.lang.String, java.util.List<java.lang.String>> getResponseHeaders() {
            r0 = this;
            F3.f r0 = r0.f3704a
            java.util.Map r0 = r0.getResponseHeaders()
            return r0
    }

    @Override // F3.f
    public final android.net.Uri getUri() {
            r0 = this;
            F3.f r0 = r0.f3704a
            android.net.Uri r0 = r0.getUri()
            return r0
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] r3, int r4, int r5) throws java.io.IOException {
            r2 = this;
            F3.f r0 = r2.f3704a
            int r3 = r0.read(r3, r4, r5)
            r4 = -1
            if (r3 == r4) goto Lf
            long r4 = r2.f3705b
            long r0 = (long) r3
            long r4 = r4 + r0
            r2.f3705b = r4
        Lf:
            return r3
    }
}
