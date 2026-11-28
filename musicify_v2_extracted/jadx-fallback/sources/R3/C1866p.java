package R3;

/* JADX INFO: renamed from: R3.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1866p implements F3.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F3.f f16787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final R3.F.b f16789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f16790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16791e;

    public C1866p(F3.f r3, int r4, R3.F.b r5) {
            r2 = this;
            r2.<init>()
            r0 = 1
            if (r4 <= 0) goto L8
            r1 = r0
            goto L9
        L8:
            r1 = 0
        L9:
            F3.m.n(r1)
            r2.f16787a = r3
            r2.f16788b = r4
            r2.f16789c = r5
            byte[] r3 = new byte[r0]
            r2.f16790d = r3
            r2.f16791e = r4
            return
    }

    @Override // F3.f
    public final void a(F3.C r1) {
            r0 = this;
            r1.getClass()
            F3.f r0 = r0.f16787a
            r0.a(r1)
            return
    }

    @Override // F3.f
    public final long b(F3.n r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // F3.f
    public final void close() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // F3.f
    public final java.util.Map<java.lang.String, java.util.List<java.lang.String>> getResponseHeaders() {
            r0 = this;
            F3.f r0 = r0.f16787a
            java.util.Map r0 = r0.getResponseHeaders()
            return r0
    }

    @Override // F3.f
    public final android.net.Uri getUri() {
            r0 = this;
            F3.f r0 = r0.f16787a
            android.net.Uri r0 = r0.getUri()
            return r0
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] r15, int r16, int r17) throws java.io.IOException {
            r14 = this;
            r0 = 1
            int r1 = r14.f16791e
            F3.f r2 = r14.f16787a
            r3 = -1
            if (r1 != 0) goto L6c
            byte[] r1 = r14.f16790d
            r4 = 0
            int r5 = r2.read(r1, r4, r0)
            if (r5 != r3) goto L12
            goto L26
        L12:
            r1 = r1[r4]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 4
            if (r1 != 0) goto L1b
            goto L68
        L1b:
            byte[] r5 = new byte[r1]
            r6 = r1
        L1e:
            if (r6 <= 0) goto L2a
            int r7 = r2.read(r5, r4, r6)
            if (r7 != r3) goto L27
        L26:
            return r3
        L27:
            int r4 = r4 + r7
            int r6 = r6 - r7
            goto L1e
        L2a:
            if (r1 <= 0) goto L34
            int r4 = r1 + (-1)
            r4 = r5[r4]
            if (r4 != 0) goto L34
            int r1 = r1 + r3
            goto L2a
        L34:
            if (r1 <= 0) goto L68
            C3.K r4 = new C3.K
            r4.<init>(r5, r1)
            R3.F$b r1 = r14.f16789c
            boolean r5 = r1.l
            if (r5 != 0) goto L45
            long r5 = r1.f16562i
        L43:
            r8 = r5
            goto L54
        L45:
            java.util.Map<java.lang.String, java.lang.String> r5 = R3.F.f16506u0
            R3.F r5 = r1.f16565m
            long r5 = r5.n(r0)
            long r7 = r1.f16562i
            long r5 = java.lang.Math.max(r5, r7)
            goto L43
        L54:
            int r11 = r4.a()
            Z3.M r7 = r1.f16564k
            r7.getClass()
            r7.b(r11, r4)
            r12 = 0
            r13 = 0
            r10 = 1
            r7.e(r8, r10, r11, r12, r13)
            r1.l = r0
        L68:
            int r0 = r14.f16788b
            r14.f16791e = r0
        L6c:
            int r0 = r14.f16791e
            r1 = r17
            int r0 = java.lang.Math.min(r0, r1)
            r1 = r16
            int r15 = r2.read(r15, r1, r0)
            if (r15 == r3) goto L81
            int r0 = r14.f16791e
            int r0 = r0 - r15
            r14.f16791e = r0
        L81:
            return r15
    }
}
