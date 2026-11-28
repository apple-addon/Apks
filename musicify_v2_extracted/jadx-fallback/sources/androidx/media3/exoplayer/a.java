package androidx.media3.exoplayer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements androidx.media3.exoplayer.j, androidx.media3.exoplayer.k {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f31643H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f31644L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p509z3.M f31645M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public R3.InterfaceC1871v.b f31646Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public androidx.media3.exoplayer.k.a f31647T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f31648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I3.C1281b0 f31650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public I3.w0 f31651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public J3.R0 f31653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C3.Q f31654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f31655h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public R3.J f31656j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p509z3.r[] f31657k;
    public long l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f31658x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f31659y;

    public a(int r3) {
            r2 = this;
            r2.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.f31648a = r0
            r2.f31649b = r3
            I3.b0 r3 = new I3.b0
            r3.<init>()
            r2.f31650c = r3
            r0 = -9223372036854775808
            r2.f31659y = r0
            z3.M$a r3 = p509z3.M.f86495a
            r2.f31645M = r3
            return
    }

    @Override // androidx.media3.exoplayer.j
    public final void disable() {
            r3 = this;
            int r0 = r3.f31655h
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L7
            goto L8
        L7:
            r2 = r1
        L8:
            F3.m.y(r2)
            I3.b0 r0 = r3.f31650c
            r0.a()
            r3.f31655h = r1
            r0 = 0
            r3.f31656j = r0
            r3.f31657k = r0
            r3.f31643H = r1
            r3.p()
            r3.f31646Q = r0
            return
    }

    @Override // androidx.media3.exoplayer.j
    public final void f(p509z3.r[] r8, R3.J r9, long r10, long r12, R3.InterfaceC1871v.b r14) throws I3.C1290k {
            r7 = this;
            boolean r0 = r7.f31643H
            r0 = r0 ^ 1
            F3.m.y(r0)
            r7.f31656j = r9
            r7.f31646Q = r14
            long r0 = r7.f31659y
            r2 = -9223372036854775808
            int r9 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r9 != 0) goto L15
            r7.f31659y = r10
        L15:
            r7.f31657k = r8
            r7.l = r12
            r0 = r7
            r1 = r8
            r2 = r10
            r4 = r12
            r6 = r14
            r0.w(r1, r2, r4, r6)
            return
    }

    @Override // androidx.media3.exoplayer.j
    public final androidx.media3.exoplayer.a getCapabilities() {
            r0 = this;
            return r0
    }

    @Override // androidx.media3.exoplayer.j
    public I3.c0 getMediaClock() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.media3.exoplayer.j
    public final long getReadingPositionUs() {
            r2 = this;
            long r0 = r2.f31659y
            return r0
    }

    @Override // androidx.media3.exoplayer.j
    public final int getState() {
            r0 = this;
            int r0 = r0.f31655h
            return r0
    }

    @Override // androidx.media3.exoplayer.j
    public final R3.J getStream() {
            r0 = this;
            R3.J r0 = r0.f31656j
            return r0
    }

    @Override // androidx.media3.exoplayer.j
    public final int getTrackType() {
            r0 = this;
            int r0 = r0.f31649b
            return r0
    }

    @Override // androidx.media3.exoplayer.j
    public final void h(I3.w0 r11, p509z3.r[] r12, R3.J r13, boolean r14, boolean r15, long r16, long r18, R3.InterfaceC1871v.b r20) throws I3.C1290k {
            r10 = this;
            int r0 = r10.f31655h
            r8 = 0
            r9 = 1
            if (r0 != 0) goto L8
            r0 = r9
            goto L9
        L8:
            r0 = r8
        L9:
            F3.m.y(r0)
            r10.f31651d = r11
            r7 = r20
            r10.f31646Q = r7
            r10.f31655h = r9
            r10.q(r14, r15)
            r0 = r10
            r1 = r12
            r2 = r13
            r3 = r16
            r5 = r18
            r0.f(r1, r2, r3, r5, r7)
            r10.f31643H = r8
            r10.f31658x = r3
            r10.f31659y = r3
            r10.r(r3, r14, r9)
            return
    }

    @Override // androidx.media3.exoplayer.i.b
    public void handleMessage(int r1, java.lang.Object r2) throws I3.C1290k {
            r0 = this;
            return
    }

    @Override // androidx.media3.exoplayer.j
    public final boolean hasReadStreamToEnd() {
            r4 = this;
            long r0 = r4.f31659y
            r2 = -9223372036854775808
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto La
            r4 = 1
            return r4
        La:
            r4 = 0
            return r4
    }

    @Override // androidx.media3.exoplayer.j
    public final boolean isCurrentStreamFinal() {
            r0 = this;
            boolean r0 = r0.f31643H
            return r0
    }

    @Override // androidx.media3.exoplayer.j
    public boolean isEnded() {
            r0 = this;
            boolean r0 = r0.hasReadStreamToEnd()
            return r0
    }

    @Override // androidx.media3.exoplayer.j
    public final void k(long r4, boolean r6) throws I3.C1290k {
            r3 = this;
            r0 = 0
            r3.f31643H = r0
            r3.f31658x = r4
            r3.f31659y = r4
            if (r6 != 0) goto L1b
            R3.J r6 = r3.f31656j
            r6.getClass()
            long r1 = r3.l
            long r1 = r4 - r1
            int r6 = r6.skipData(r1)
            if (r6 == 0) goto L1a
            r6 = 1
            goto L1b
        L1a:
            r6 = r0
        L1b:
            r3.r(r4, r0, r6)
            return
    }

    @Override // androidx.media3.exoplayer.j
    public final void m(int r1, J3.R0 r2, C3.Q r3) {
            r0 = this;
            r0.f31652e = r1
            r0.f31653f = r2
            r0.f31654g = r3
            return
    }

    @Override // androidx.media3.exoplayer.j
    public final void maybeThrowStreamError() throws java.io.IOException {
            r0 = this;
            R3.J r0 = r0.f31656j
            r0.getClass()
            r0.maybeThrowError()
            return
    }

    @Override // androidx.media3.exoplayer.j
    public final void n(p509z3.M r2) {
            r1 = this;
            z3.M r0 = r1.f31645M
            boolean r0 = java.util.Objects.equals(r0, r2)
            if (r0 != 0) goto Ld
            r1.f31645M = r2
            r1.x()
        Ld:
            return
    }

    public final I3.C1290k o(java.lang.Exception r11, p509z3.r r12, boolean r13, int r14) {
            r10 = this;
            r0 = 4
            if (r12 == 0) goto L1a
            boolean r2 = r10.f31644L
            if (r2 != 0) goto L1a
            r2 = 1
            r10.f31644L = r2
            r2 = 0
            int r3 = r10.a(r12)     // Catch: java.lang.Throwable -> L14 I3.C1290k -> L18
            r3 = r3 & 7
            r10.f31644L = r2
            goto L1b
        L14:
            r0 = move-exception
            r10.f31644L = r2
            throw r0
        L18:
            r10.f31644L = r2
        L1a:
            r3 = r0
        L1b:
            java.lang.String r4 = r10.getName()
            int r5 = r10.f31652e
            R3.v$b r8 = r10.f31646Q
            r1 = r0
            I3.k r0 = new I3.k
            if (r12 != 0) goto L2a
            r7 = r1
            goto L2b
        L2a:
            r7 = r3
        L2b:
            r1 = 1
            r2 = r11
            r6 = r12
            r9 = r13
            r3 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    public abstract void p();

    public void q(boolean r1, boolean r2) throws I3.C1290k {
            r0 = this;
            return
    }

    public abstract void r(long r1, boolean r3, boolean r4) throws I3.C1290k;

    @Override // androidx.media3.exoplayer.j
    public final void release() {
            r1 = this;
            int r0 = r1.f31655h
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            F3.m.y(r0)
            r1.s()
            return
    }

    @Override // androidx.media3.exoplayer.j
    public final void reset() {
            r1 = this;
            int r0 = r1.f31655h
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            F3.m.y(r0)
            I3.b0 r0 = r1.f31650c
            r0.a()
            r1.t()
            return
    }

    public void s() {
            r0 = this;
            return
    }

    @Override // androidx.media3.exoplayer.j
    public final void setCurrentStreamFinal() {
            r1 = this;
            r0 = 1
            r1.f31643H = r0
            return
    }

    @Override // androidx.media3.exoplayer.j
    public final void start() throws I3.C1290k {
            r2 = this;
            int r0 = r2.f31655h
            r1 = 1
            if (r0 != r1) goto L6
            goto L7
        L6:
            r1 = 0
        L7:
            F3.m.y(r1)
            r0 = 2
            r2.f31655h = r0
            r2.u()
            return
    }

    @Override // androidx.media3.exoplayer.j
    public final void stop() {
            r3 = this;
            int r0 = r3.f31655h
            r1 = 2
            r2 = 1
            if (r0 != r1) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = 0
        L9:
            F3.m.y(r0)
            r3.f31655h = r2
            r3.v()
            return
    }

    public int supportsMixedMimeTypeAdaptation() throws I3.C1290k {
            r0 = this;
            r0 = 0
            return r0
    }

    public void t() {
            r0 = this;
            return
    }

    public void u() throws I3.C1290k {
            r0 = this;
            return
    }

    public void v() {
            r0 = this;
            return
    }

    public void w(p509z3.r[] r1, long r2, long r4, R3.InterfaceC1871v.b r6) throws I3.C1290k {
            r0 = this;
            return
    }

    public void x() {
            r0 = this;
            return
    }

    public final int y(I3.C1281b0 r5, H3.f r6, int r7) {
            r4 = this;
            R3.J r0 = r4.f31656j
            r0.getClass()
            int r7 = r0.a(r5, r6, r7)
            r0 = -4
            if (r7 != r0) goto L2e
            r5 = 4
            boolean r5 = r6.e(r5)
            if (r5 == 0) goto L1e
            r5 = -9223372036854775808
            r4.f31659y = r5
            boolean r4 = r4.f31643H
            if (r4 == 0) goto L1c
            return r0
        L1c:
            r4 = -3
            return r4
        L1e:
            long r0 = r6.f6070f
            long r2 = r4.l
            long r0 = r0 + r2
            r6.f6070f = r0
            long r5 = r4.f31659y
            long r5 = java.lang.Math.max(r5, r0)
            r4.f31659y = r5
            return r7
        L2e:
            r6 = -5
            if (r7 != r6) goto L53
            java.lang.Object r6 = r5.f7018b
            z3.r r6 = (p509z3.r) r6
            r6.getClass()
            long r0 = r6.f86920t
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L53
            z3.r$a r6 = r6.a()
            long r2 = r4.l
            long r0 = r0 + r2
            r6.f86964s = r0
            z3.r r4 = new z3.r
            r4.<init>(r6)
            r5.f7018b = r4
        L53:
            return r7
    }
}
