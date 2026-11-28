package R3;

/* JADX INFO: renamed from: R3.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1854d implements R3.InterfaceC1870u, R3.InterfaceC1870u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R3.InterfaceC1870u f16711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public R3.InterfaceC1870u.a f16712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public R3.C1854d.a[] f16713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f16714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f16715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f16716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f16717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public R3.C1855e.c f16718h;

    /* JADX INFO: renamed from: R3.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements R3.J {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final R3.J f16719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f16720b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ R3.C1854d f16721c;

        public a(R3.C1854d r1, R3.J r2) {
                r0 = this;
                r0.<init>()
                r0.f16721c = r1
                r0.f16719a = r2
                return
        }

        @Override // R3.J
        public final int a(I3.C1281b0 r17, H3.f r18, int r19) {
                r16 = this;
                r0 = r16
                r1 = r17
                r2 = r18
                R3.d r3 = r0.f16721c
                boolean r4 = r3.e()
                r5 = -3
                if (r4 == 0) goto L10
                return r5
            L10:
                R3.J r4 = r0.f16719a
                r6 = -5
                boolean r7 = r0.f16720b
                r8 = 4
                r9 = -4
                if (r7 == 0) goto L1c
                r2.f6053a = r8
                return r9
            L1c:
                long r10 = r3.getBufferedPositionUs()
                r7 = r19
                int r4 = r4.a(r1, r2, r7)
                long r12 = r3.f16715e
                r14 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r7 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                if (r7 == 0) goto L35
                if (r4 == r5) goto L35
                r3.f16715e = r14
            L35:
                if (r4 != r6) goto L69
                long r4 = r3.f16716f
                long r2 = r3.f16717g
                java.lang.Object r0 = r1.f7018b
                z3.r r0 = (p509z3.r) r0
                r0.getClass()
                int r7 = r0.f86889K
                int r8 = r0.f86888J
                if (r8 != 0) goto L4a
                if (r7 == 0) goto L68
            L4a:
                r9 = 0
                int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
                r5 = 0
                if (r4 == 0) goto L52
                r8 = r5
            L52:
                r9 = -9223372036854775808
                int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
                if (r2 == 0) goto L59
                r7 = r5
            L59:
                z3.r$a r0 = r0.a()
                r0.f86934I = r8
                r0.f86935J = r7
                z3.r r2 = new z3.r
                r2.<init>(r0)
                r1.f7018b = r2
            L68:
                return r6
            L69:
                long r6 = r3.f16717g
                r12 = -9223372036854775808
                int r1 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
                if (r1 == 0) goto L8c
                if (r4 != r9) goto L79
                long r14 = r2.f6070f
                int r1 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
                if (r1 >= 0) goto L83
            L79:
                if (r4 != r5) goto L8c
                int r1 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                if (r1 != 0) goto L8c
                boolean r1 = r2.f6069e
                if (r1 != 0) goto L8c
            L83:
                r2.g()
                r2.f6053a = r8
                r1 = 1
                r0.f16720b = r1
                return r9
            L8c:
                return r4
        }

        @Override // R3.J
        public final boolean isReady() {
                r1 = this;
                R3.d r0 = r1.f16721c
                boolean r0 = r0.e()
                if (r0 != 0) goto L12
                R3.J r1 = r1.f16719a
                boolean r1 = r1.isReady()
                if (r1 == 0) goto L12
                r1 = 1
                return r1
            L12:
                r1 = 0
                return r1
        }

        @Override // R3.J
        public final void maybeThrowError() throws java.io.IOException {
                r0 = this;
                R3.J r0 = r0.f16719a
                r0.maybeThrowError()
                return
        }

        @Override // R3.J
        public final int skipData(long r2) {
                r1 = this;
                R3.d r0 = r1.f16721c
                boolean r0 = r0.e()
                if (r0 == 0) goto La
                r1 = -3
                return r1
            La:
                R3.J r1 = r1.f16719a
                int r1 = r1.skipData(r2)
                return r1
        }
    }

    public C1854d(R3.InterfaceC1870u r3, boolean r4, long r5, long r7) {
            r2 = this;
            r2.<init>()
            r2.f16711a = r3
            r3 = 0
            R3.d$a[] r3 = new R3.C1854d.a[r3]
            r2.f16713c = r3
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 == 0) goto L13
            r3 = r5
            goto L14
        L13:
            r3 = r0
        L14:
            r2.f16714d = r3
            r2.f16715e = r0
            r2.f16716f = r5
            r2.f16717g = r7
            return
    }

    @Override // R3.K
    public final boolean a(androidx.media3.exoplayer.f r1) {
            r0 = this;
            R3.u r0 = r0.f16711a
            boolean r0 = r0.a(r1)
            return r0
    }

    @Override // R3.InterfaceC1870u.a
    public final void b(R3.InterfaceC1870u r1) {
            r0 = this;
            R3.e$c r1 = r0.f16718h
            if (r1 == 0) goto L5
            return
        L5:
            R3.u$a r1 = r0.f16712b
            r1.getClass()
            r1.b(r0)
            return
    }

    @Override // R3.K.a
    public final void c(R3.K r1) {
            r0 = this;
            R3.u r1 = (R3.InterfaceC1870u) r1
            R3.u$a r1 = r0.f16712b
            r1.getClass()
            r1.c(r0)
            return
    }

    @Override // R3.InterfaceC1870u
    public final void d(R3.InterfaceC1870u.a r1, long r2) {
            r0 = this;
            r0.f16712b = r1
            R3.u r1 = r0.f16711a
            r1.d(r0, r2)
            return
    }

    @Override // R3.InterfaceC1870u
    public final void discardBuffer(long r1, boolean r3) {
            r0 = this;
            R3.u r0 = r0.f16711a
            r0.discardBuffer(r1, r3)
            return
    }

    public final boolean e() {
            r4 = this;
            long r0 = r4.f16714d
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Ld
            r4 = 1
            return r4
        Ld:
            r4 = 0
            return r4
    }

    @Override // R3.InterfaceC1870u
    public final long g(U3.q[] r18, boolean[] r19, R3.J[] r20, boolean[] r21, long r22) {
            r17 = this;
            r0 = r17
            r8 = r20
            int r1 = r8.length
            R3.d$a[] r1 = new R3.C1854d.a[r1]
            r0.f16713c = r1
            int r1 = r8.length
            R3.J[] r4 = new R3.J[r1]
            r1 = 0
        Ld:
            int r2 = r8.length
            if (r1 >= r2) goto L23
            R3.d$a[] r2 = r0.f16713c
            r3 = r8[r1]
            R3.d$a r3 = (R3.C1854d.a) r3
            r2[r1] = r3
            if (r3 == 0) goto L1d
            R3.J r10 = r3.f16719a
            goto L1e
        L1d:
            r10 = 0
        L1e:
            r4[r1] = r10
            int r1 = r1 + 1
            goto Ld
        L23:
            R3.u r1 = r0.f16711a
            r2 = r18
            r3 = r19
            r5 = r21
            r6 = r22
            long r11 = r1.g(r2, r3, r4, r5, r6)
            long r13 = r0.f16717g
            r3 = 0
            long r9 = java.lang.Math.max(r11, r6)
            r15 = -9223372036854775808
            int r5 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r5 == 0) goto L42
            long r9 = java.lang.Math.min(r9, r13)
        L42:
            boolean r5 = r0.e()
            if (r5 == 0) goto L6e
            int r5 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r5 >= 0) goto L4d
            goto L69
        L4d:
            r5 = 0
            int r5 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r5 == 0) goto L6e
            int r5 = r2.length
            r6 = 0
        L55:
            if (r6 >= r5) goto L6e
            r7 = r2[r6]
            if (r7 == 0) goto L6b
            z3.r r7 = r7.getSelectedFormat()
            java.lang.String r11 = r7.f86915o
            java.lang.String r7 = r7.f86912k
            boolean r7 = p509z3.A.a(r11, r7)
            if (r7 != 0) goto L6b
        L69:
            r5 = r9
            goto L73
        L6b:
            int r6 = r6 + 1
            goto L55
        L6e:
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L73:
            r0.f16714d = r5
            r1 = 0
        L76:
            int r2 = r8.length
            if (r1 >= r2) goto L9c
            r2 = r4[r1]
            if (r2 != 0) goto L82
            R3.d$a[] r2 = r0.f16713c
            r2[r1] = r3
            goto L93
        L82:
            R3.d$a[] r5 = r0.f16713c
            r6 = r5[r1]
            if (r6 == 0) goto L8c
            R3.J r6 = r6.f16719a
            if (r6 == r2) goto L93
        L8c:
            R3.d$a r6 = new R3.d$a
            r6.<init>(r0, r2)
            r5[r1] = r6
        L93:
            R3.d$a[] r2 = r0.f16713c
            r2 = r2[r1]
            r8[r1] = r2
            int r1 = r1 + 1
            goto L76
        L9c:
            return r9
    }

    @Override // R3.K
    public final long getBufferedPositionUs() {
            r6 = this;
            R3.u r0 = r6.f16711a
            long r0 = r0.getBufferedPositionUs()
            r2 = -9223372036854775808
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L18
            long r4 = r6.f16717g
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 == 0) goto L17
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 < 0) goto L17
            goto L18
        L17:
            return r0
        L18:
            return r2
    }

    @Override // R3.K
    public final long getNextLoadPositionUs() {
            r6 = this;
            R3.u r0 = r6.f16711a
            long r0 = r0.getNextLoadPositionUs()
            r2 = -9223372036854775808
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L18
            long r4 = r6.f16717g
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 == 0) goto L17
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 < 0) goto L17
            goto L18
        L17:
            return r0
        L18:
            return r2
    }

    @Override // R3.InterfaceC1870u
    public final R3.T getTrackGroups() {
            r0 = this;
            R3.u r0 = r0.f16711a
            R3.T r0 = r0.getTrackGroups()
            return r0
    }

    @Override // R3.InterfaceC1870u
    public final long i(long r11, I3.A0 r13) {
            r10 = this;
            long r0 = r10.f16716f
            int r2 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r2 != 0) goto L7
            return r0
        L7:
            long r3 = r13.f6967a
            long r7 = r11 - r0
            r5 = 0
            long r0 = C3.d0.k(r3, r5, r7)
            long r2 = r10.f16717g
            r4 = -9223372036854775808
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 != 0) goto L20
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L1e:
            r8 = r2
            goto L22
        L20:
            long r2 = r2 - r11
            goto L1e
        L22:
            long r4 = r13.f6968b
            r6 = 0
            long r2 = C3.d0.k(r4, r6, r8)
            long r4 = r13.f6967a
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L37
            long r4 = r13.f6968b
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 != 0) goto L37
            goto L3c
        L37:
            I3.A0 r13 = new I3.A0
            r13.<init>(r0, r2)
        L3c:
            R3.u r10 = r10.f16711a
            long r10 = r10.i(r11, r13)
            return r10
    }

    @Override // R3.K
    public final boolean isLoading() {
            r0 = this;
            R3.u r0 = r0.f16711a
            boolean r0 = r0.isLoading()
            return r0
    }

    @Override // R3.InterfaceC1870u
    public final void maybeThrowPrepareError() throws java.io.IOException {
            r1 = this;
            R3.e$c r0 = r1.f16718h
            if (r0 != 0) goto La
            R3.u r1 = r1.f16711a
            r1.maybeThrowPrepareError()
            return
        La:
            throw r0
    }

    @Override // R3.InterfaceC1870u
    public final long readDiscontinuity() {
            r9 = this;
            boolean r0 = r9.e()
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 == 0) goto L1b
            long r3 = r9.f16714d
            r9.f16714d = r1
            r9.f16715e = r3
            long r5 = r9.readDiscontinuity()
            int r9 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r9 == 0) goto L1a
            return r5
        L1a:
            return r3
        L1b:
            R3.u r0 = r9.f16711a
            long r3 = r0.readDiscontinuity()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L26
            goto L3e
        L26:
            long r5 = r9.f16716f
            long r7 = r9.f16717g
            long r3 = java.lang.Math.max(r3, r5)
            r5 = -9223372036854775808
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 == 0) goto L38
            long r3 = java.lang.Math.min(r3, r7)
        L38:
            long r5 = r9.f16715e
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 != 0) goto L3f
        L3e:
            return r1
        L3f:
            r9.f16715e = r3
            return r3
    }

    @Override // R3.K
    public final void reevaluateBuffer(long r1) {
            r0 = this;
            R3.u r0 = r0.f16711a
            r0.reevaluateBuffer(r1)
            return
    }

    @Override // R3.InterfaceC1870u
    public final long seekToUs(long r6) {
            r5 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.f16714d = r0
            R3.d$a[] r0 = r5.f16713c
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r1) goto L17
            r4 = r0[r3]
            if (r4 == 0) goto L14
            r4.f16720b = r2
        L14:
            int r3 = r3 + 1
            goto Lc
        L17:
            R3.u r0 = r5.f16711a
            long r6 = r0.seekToUs(r6)
            long r0 = r5.f16716f
            long r2 = r5.f16717g
            long r5 = java.lang.Math.max(r6, r0)
            r0 = -9223372036854775808
            int r7 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r7 == 0) goto L2f
            long r5 = java.lang.Math.min(r5, r2)
        L2f:
            return r5
    }
}
