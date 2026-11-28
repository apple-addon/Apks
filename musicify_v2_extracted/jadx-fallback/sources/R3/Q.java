package R3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q implements R3.InterfaceC1870u, R3.InterfaceC1870u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R3.InterfaceC1870u f16687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f16688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public R3.InterfaceC1870u.a f16689c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements R3.J {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final R3.J f16690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f16691b;

        public a(R3.J r1, long r2) {
                r0 = this;
                r0.<init>()
                r0.f16690a = r1
                r0.f16691b = r2
                return
        }

        @Override // R3.J
        public final int a(I3.C1281b0 r5, H3.f r6, int r7) {
                r4 = this;
                R3.J r0 = r4.f16690a
                int r5 = r0.a(r5, r6, r7)
                r7 = -4
                if (r5 != r7) goto L10
                long r0 = r6.f6070f
                long r2 = r4.f16691b
                long r0 = r0 + r2
                r6.f6070f = r0
            L10:
                return r5
        }

        @Override // R3.J
        public final boolean isReady() {
                r0 = this;
                R3.J r0 = r0.f16690a
                boolean r0 = r0.isReady()
                return r0
        }

        @Override // R3.J
        public final void maybeThrowError() throws java.io.IOException {
                r0 = this;
                R3.J r0 = r0.f16690a
                r0.maybeThrowError()
                return
        }

        @Override // R3.J
        public final int skipData(long r3) {
                r2 = this;
                long r0 = r2.f16691b
                long r3 = r3 - r0
                R3.J r2 = r2.f16690a
                int r2 = r2.skipData(r3)
                return r2
        }
    }

    public Q(R3.InterfaceC1870u r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f16687a = r1
            r0.f16688b = r2
            return
    }

    @Override // R3.K
    public final boolean a(androidx.media3.exoplayer.f r6) {
            r5 = this;
            androidx.media3.exoplayer.f$a r0 = new androidx.media3.exoplayer.f$a
            r0.<init>()
            float r1 = r6.f31986b
            r0.f31989b = r1
            long r1 = r6.f31987c
            r0.f31990c = r1
            long r1 = r5.f16688b
            long r3 = r6.f31985a
            long r3 = r3 - r1
            r0.f31988a = r3
            androidx.media3.exoplayer.f r6 = new androidx.media3.exoplayer.f
            r6.<init>(r0)
            R3.u r5 = r5.f16687a
            boolean r5 = r5.a(r6)
            return r5
    }

    @Override // R3.InterfaceC1870u.a
    public final void b(R3.InterfaceC1870u r1) {
            r0 = this;
            R3.u$a r1 = r0.f16689c
            r1.getClass()
            r1.b(r0)
            return
    }

    @Override // R3.K.a
    public final void c(R3.K r1) {
            r0 = this;
            R3.u r1 = (R3.InterfaceC1870u) r1
            R3.u$a r1 = r0.f16689c
            r1.getClass()
            r1.c(r0)
            return
    }

    @Override // R3.InterfaceC1870u
    public final void d(R3.InterfaceC1870u.a r3, long r4) {
            r2 = this;
            r2.f16689c = r3
            long r0 = r2.f16688b
            long r4 = r4 - r0
            R3.u r3 = r2.f16687a
            r3.d(r2, r4)
            return
    }

    @Override // R3.InterfaceC1870u
    public final void discardBuffer(long r3, boolean r5) {
            r2 = this;
            long r0 = r2.f16688b
            long r3 = r3 - r0
            R3.u r2 = r2.f16687a
            r2.discardBuffer(r3, r5)
            return
    }

    @Override // R3.InterfaceC1870u
    public final long g(U3.q[] r12, boolean[] r13, R3.J[] r14, boolean[] r15, long r16) {
            r11 = this;
            int r0 = r14.length
            R3.J[] r4 = new R3.J[r0]
            r0 = 0
            r1 = r0
        L5:
            int r2 = r14.length
            r8 = 0
            if (r1 >= r2) goto L16
            r2 = r14[r1]
            R3.Q$a r2 = (R3.Q.a) r2
            if (r2 == 0) goto L11
            R3.J r8 = r2.f16690a
        L11:
            r4[r1] = r8
            int r1 = r1 + 1
            goto L5
        L16:
            long r9 = r11.f16688b
            long r6 = r16 - r9
            R3.u r1 = r11.f16687a
            r2 = r12
            r3 = r13
            r5 = r15
            long r11 = r1.g(r2, r3, r4, r5, r6)
        L23:
            int r13 = r14.length
            if (r0 >= r13) goto L41
            r13 = r4[r0]
            if (r13 != 0) goto L2d
            r14[r0] = r8
            goto L3e
        L2d:
            r1 = r14[r0]
            if (r1 == 0) goto L37
            R3.Q$a r1 = (R3.Q.a) r1
            R3.J r1 = r1.f16690a
            if (r1 == r13) goto L3e
        L37:
            R3.Q$a r1 = new R3.Q$a
            r1.<init>(r13, r9)
            r14[r0] = r1
        L3e:
            int r0 = r0 + 1
            goto L23
        L41:
            long r11 = r11 + r9
            return r11
    }

    @Override // R3.K
    public final long getBufferedPositionUs() {
            r5 = this;
            R3.u r0 = r5.f16687a
            long r0 = r0.getBufferedPositionUs()
            r2 = -9223372036854775808
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto Ld
            return r2
        Ld:
            long r2 = r5.f16688b
            long r0 = r0 + r2
            return r0
    }

    @Override // R3.K
    public final long getNextLoadPositionUs() {
            r5 = this;
            R3.u r0 = r5.f16687a
            long r0 = r0.getNextLoadPositionUs()
            r2 = -9223372036854775808
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto Ld
            return r2
        Ld:
            long r2 = r5.f16688b
            long r0 = r0 + r2
            return r0
    }

    @Override // R3.InterfaceC1870u
    public final R3.T getTrackGroups() {
            r0 = this;
            R3.u r0 = r0.f16687a
            R3.T r0 = r0.getTrackGroups()
            return r0
    }

    @Override // R3.InterfaceC1870u
    public final long i(long r3, I3.A0 r5) {
            r2 = this;
            long r0 = r2.f16688b
            long r3 = r3 - r0
            R3.u r2 = r2.f16687a
            long r2 = r2.i(r3, r5)
            long r2 = r2 + r0
            return r2
    }

    @Override // R3.K
    public final boolean isLoading() {
            r0 = this;
            R3.u r0 = r0.f16687a
            boolean r0 = r0.isLoading()
            return r0
    }

    @Override // R3.InterfaceC1870u
    public final void maybeThrowPrepareError() throws java.io.IOException {
            r0 = this;
            R3.u r0 = r0.f16687a
            r0.maybeThrowPrepareError()
            return
    }

    @Override // R3.InterfaceC1870u
    public final long readDiscontinuity() {
            r5 = this;
            R3.u r0 = r5.f16687a
            long r0 = r0.readDiscontinuity()
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L10
            return r2
        L10:
            long r2 = r5.f16688b
            long r0 = r0 + r2
            return r0
    }

    @Override // R3.K
    public final void reevaluateBuffer(long r3) {
            r2 = this;
            long r0 = r2.f16688b
            long r3 = r3 - r0
            R3.u r2 = r2.f16687a
            r2.reevaluateBuffer(r3)
            return
    }

    @Override // R3.InterfaceC1870u
    public final long seekToUs(long r3) {
            r2 = this;
            long r0 = r2.f16688b
            long r3 = r3 - r0
            R3.u r2 = r2.f16687a
            long r2 = r2.seekToUs(r3)
            long r2 = r2 + r0
            return r2
    }
}
