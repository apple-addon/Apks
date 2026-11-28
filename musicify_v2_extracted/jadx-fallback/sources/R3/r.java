package R3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements R3.InterfaceC1870u, R3.InterfaceC1870u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R3.InterfaceC1871v.b f16799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f16800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V3.b f16801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public R3.InterfaceC1871v f16802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public R3.InterfaceC1870u f16803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public R3.InterfaceC1870u.a f16804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16805g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f16806h;

    public r(R3.InterfaceC1871v.b r1, V3.b r2, long r3) {
            r0 = this;
            r0.<init>()
            r0.f16799a = r1
            r0.f16801c = r2
            r0.f16800b = r3
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.f16806h = r1
            return
    }

    @Override // R3.K
    public final boolean a(androidx.media3.exoplayer.f r1) {
            r0 = this;
            R3.u r0 = r0.f16803e
            if (r0 == 0) goto Lc
            boolean r0 = r0.a(r1)
            if (r0 == 0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    @Override // R3.InterfaceC1870u.a
    public final void b(R3.InterfaceC1870u r2) {
            r1 = this;
            R3.u$a r2 = r1.f16804f
            int r0 = C3.d0.f1720a
            r2.b(r1)
            return
    }

    @Override // R3.K.a
    public final void c(R3.K r2) {
            r1 = this;
            R3.u r2 = (R3.InterfaceC1870u) r2
            R3.u$a r2 = r1.f16804f
            int r0 = C3.d0.f1720a
            r2.c(r1)
            return
    }

    @Override // R3.InterfaceC1870u
    public final void d(R3.InterfaceC1870u.a r3, long r4) {
            r2 = this;
            r2.f16804f = r3
            R3.u r3 = r2.f16803e
            if (r3 == 0) goto L17
            long r4 = r2.f16806h
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 == 0) goto L12
            goto L14
        L12:
            long r4 = r2.f16800b
        L14:
            r3.d(r2, r4)
        L17:
            return
    }

    @Override // R3.InterfaceC1870u
    public final void discardBuffer(long r2, boolean r4) {
            r1 = this;
            R3.u r1 = r1.f16803e
            int r0 = C3.d0.f1720a
            r1.discardBuffer(r2, r4)
            return
    }

    public final void e(R3.InterfaceC1871v.b r5) {
            r4 = this;
            long r0 = r4.f16806h
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto Lc
            goto Le
        Lc:
            long r0 = r4.f16800b
        Le:
            R3.v r2 = r4.f16802d
            r2.getClass()
            V3.b r3 = r4.f16801c
            R3.u r5 = r2.h(r5, r3, r0)
            r4.f16803e = r5
            R3.u$a r2 = r4.f16804f
            if (r2 == 0) goto L22
            r5.d(r4, r0)
        L22:
            return
    }

    @Override // R3.InterfaceC1870u
    public final long g(U3.q[] r7, boolean[] r8, R3.J[] r9, boolean[] r10, long r11) {
            r6 = this;
            long r0 = r6.f16806h
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L12
            long r4 = r6.f16800b
            int r4 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r4 != 0) goto L12
            r11 = r0
        L12:
            r6.f16806h = r2
            R3.u r6 = r6.f16803e
            int r0 = C3.d0.f1720a
            long r6 = r6.g(r7, r8, r9, r10, r11)
            return r6
    }

    @Override // R3.K
    public final long getBufferedPositionUs() {
            r2 = this;
            R3.u r2 = r2.f16803e
            int r0 = C3.d0.f1720a
            long r0 = r2.getBufferedPositionUs()
            return r0
    }

    @Override // R3.K
    public final long getNextLoadPositionUs() {
            r2 = this;
            R3.u r2 = r2.f16803e
            int r0 = C3.d0.f1720a
            long r0 = r2.getNextLoadPositionUs()
            return r0
    }

    @Override // R3.InterfaceC1870u
    public final R3.T getTrackGroups() {
            r1 = this;
            R3.u r1 = r1.f16803e
            int r0 = C3.d0.f1720a
            R3.T r1 = r1.getTrackGroups()
            return r1
    }

    @Override // R3.InterfaceC1870u
    public final void h() {
            r0 = this;
            R3.u r0 = r0.f16803e
            if (r0 == 0) goto L7
            r0.h()
        L7:
            return
    }

    @Override // R3.InterfaceC1870u
    public final long i(long r2, I3.A0 r4) {
            r1 = this;
            R3.u r1 = r1.f16803e
            int r0 = C3.d0.f1720a
            long r1 = r1.i(r2, r4)
            return r1
    }

    @Override // R3.K
    public final boolean isLoading() {
            r0 = this;
            R3.u r0 = r0.f16803e
            if (r0 == 0) goto Lc
            boolean r0 = r0.isLoading()
            if (r0 == 0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    @Override // R3.InterfaceC1870u
    public final void maybeThrowPrepareError() throws java.io.IOException {
            r1 = this;
            R3.u r0 = r1.f16803e     // Catch: java.io.IOException -> L10
            if (r0 == 0) goto L8
            r0.maybeThrowPrepareError()     // Catch: java.io.IOException -> L10
            return
        L8:
            R3.v r1 = r1.f16802d     // Catch: java.io.IOException -> L10
            if (r1 == 0) goto Lf
            r1.maybeThrowSourceInfoRefreshError()     // Catch: java.io.IOException -> L10
        Lf:
            return
        L10:
            r1 = move-exception
            throw r1
    }

    @Override // R3.InterfaceC1870u
    public final long readDiscontinuity() {
            r2 = this;
            R3.u r2 = r2.f16803e
            int r0 = C3.d0.f1720a
            long r0 = r2.readDiscontinuity()
            return r0
    }

    @Override // R3.K
    public final void reevaluateBuffer(long r2) {
            r1 = this;
            R3.u r1 = r1.f16803e
            int r0 = C3.d0.f1720a
            r1.reevaluateBuffer(r2)
            return
    }

    @Override // R3.InterfaceC1870u
    public final long seekToUs(long r2) {
            r1 = this;
            R3.u r1 = r1.f16803e
            int r0 = C3.d0.f1720a
            long r1 = r1.seekToUs(r2)
            return r1
    }
}
