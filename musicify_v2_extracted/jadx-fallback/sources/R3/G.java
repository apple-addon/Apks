package R3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G extends R3.AbstractC1851a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final F3.f.a f16574h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final A6.k f16575i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.k f16576j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final V3.i f16577k;
    public final int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p509z3.r f16578m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f16579n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f16580o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f16581p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f16582q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f16583r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public F3.C f16584s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public p509z3.C7059w f16585t;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends R3.AbstractC1865o {
        @Override // R3.AbstractC1865o, p509z3.M
        public final z3.M.b f(int r1, z3.M.b r2, boolean r3) {
                r0 = this;
                super.f(r1, r2, r3)
                r0 = 1
                r2.f86509f = r0
                return r2
        }

        @Override // R3.AbstractC1865o, p509z3.M
        public final z3.M.d m(int r1, z3.M.d r2, long r3) {
                r0 = this;
                super.m(r1, r2, r3)
                r0 = 1
                r2.l = r0
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements R3.InterfaceC1871v.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final F3.f.a f16586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final A6.k f16587b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.media3.exoplayer.drm.d f16588c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final V3.h f16589d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f16590e;

        public b(F3.f.a r4, Z3.C2803k r5) {
                r3 = this;
                A6.k r0 = new A6.k
                r0.<init>(r5)
                androidx.media3.exoplayer.drm.d r5 = new androidx.media3.exoplayer.drm.d
                r5.<init>()
                V3.h r1 = new V3.h
                r2 = -1
                r1.<init>(r2)
                r3.<init>()
                r3.f16586a = r4
                r3.f16587b = r0
                r3.f16588c = r5
                r3.f16589d = r1
                r4 = 1048576(0x100000, float:1.469368E-39)
                r3.f16590e = r4
                return
        }

        @Override // R3.InterfaceC1871v.a
        public final R3.InterfaceC1871v b(p509z3.C7059w r10) {
                r9 = this;
                z3.w$g r0 = r10.f86990b
                r0.getClass()
                R3.G r1 = new R3.G
                androidx.media3.exoplayer.drm.d r0 = r9.f16588c
                androidx.media3.exoplayer.drm.k r5 = r0.get(r10)
                V3.h r6 = r9.f16589d
                A6.k r4 = r9.f16587b
                int r7 = r9.f16590e
                F3.f$a r3 = r9.f16586a
                r8 = 0
                r2 = r10
                r1.<init>(r2, r3, r4, r5, r6, r7, r8)
                return r1
        }
    }

    public G(p509z3.C7059w r1, F3.f.a r2, A6.k r3, androidx.media3.exoplayer.drm.k r4, V3.i r5, int r6, p509z3.r r7) {
            r0 = this;
            r0.<init>()
            r0.f16585t = r1
            r0.f16574h = r2
            r0.f16575i = r3
            r0.f16576j = r4
            r0.f16577k = r5
            r0.l = r6
            r0.f16578m = r7
            r1 = 1
            r0.f16579n = r1
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.f16580o = r1
            return
    }

    @Override // R3.InterfaceC1871v
    public final synchronized p509z3.C7059w b() {
            r1 = this;
            monitor-enter(r1)
            z3.w r0 = r1.f16585t     // Catch: java.lang.Throwable -> L5
            monitor-exit(r1)
            return r0
        L5:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5
            throw r0
    }

    @Override // R3.InterfaceC1871v
    public final boolean g(p509z3.C7059w r5) {
            r4 = this;
            z3.w r4 = r4.b()
            z3.w$g r4 = r4.f86990b
            r4.getClass()
            z3.w$g r5 = r5.f86990b
            if (r5 == 0) goto L2b
            android.net.Uri r0 = r5.f87082a
            android.net.Uri r1 = r4.f87082a
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L2b
            long r0 = r5.f87089h
            long r2 = r4.f87089h
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L2b
            java.lang.String r5 = r5.f87087f
            java.lang.String r4 = r4.f87087f
            boolean r4 = java.util.Objects.equals(r5, r4)
            if (r4 == 0) goto L2b
            r4 = 1
            return r4
        L2b:
            r4 = 0
            return r4
    }

    @Override // R3.InterfaceC1871v
    public final R3.InterfaceC1870u h(R3.InterfaceC1871v.b r17, V3.b r18, long r19) {
            r16 = this;
            r8 = r16
            r0 = r17
            F3.f$a r1 = r8.f16574h
            F3.f r2 = r1.createDataSource()
            F3.C r1 = r8.f16584s
            if (r1 == 0) goto L11
            r2.a(r1)
        L11:
            z3.w r1 = r8.b()
            z3.w$g r1 = r1.f86990b
            r1.getClass()
            R3.F r3 = new R3.F
            J3.R0 r4 = r8.f16707g
            r4.getClass()
            r4 = r3
            R3.c r3 = new R3.c
            A6.k r5 = r8.f16575i
            java.lang.Object r5 = r5.f344a
            Z3.r r5 = (Z3.r) r5
            r3.<init>(r5)
            androidx.media3.exoplayer.drm.j$a r5 = new androidx.media3.exoplayer.drm.j$a
            androidx.media3.exoplayer.drm.j$a r6 = r8.f16704d
            java.util.concurrent.CopyOnWriteArrayList<androidx.media3.exoplayer.drm.j$a$a> r6 = r6.f31943c
            r7 = 0
            r5.<init>(r6, r7, r0)
            R3.z$a r6 = new R3.z$a
            R3.z$a r9 = r8.f16703c
            java.util.concurrent.CopyOnWriteArrayList<R3.z$a$a> r9 = r9.f16844c
            r6.<init>(r9, r7, r0)
            long r9 = r1.f87089h
            long r13 = C3.d0.N(r9)
            int r11 = r8.l
            z3.r r12 = r8.f16578m
            android.net.Uri r0 = r1.f87082a
            r7 = r0
            r0 = r4
            androidx.media3.exoplayer.drm.k r4 = r8.f16576j
            r9 = r7
            r7 = r6
            V3.i r6 = r8.f16577k
            java.lang.String r10 = r1.f87087f
            r15 = 0
            r1 = r9
            r9 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15)
            return r0
    }

    @Override // R3.InterfaceC1871v
    public final synchronized void i(p509z3.C7059w r1) {
            r0 = this;
            monitor-enter(r0)
            r0.f16585t = r1     // Catch: java.lang.Throwable -> L5
            monitor-exit(r0)
            return
        L5:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            throw r1
    }

    @Override // R3.InterfaceC1871v
    public final void j(R3.InterfaceC1870u r7) {
            r6 = this;
            R3.F r7 = (R3.F) r7
            boolean r6 = r7.f16520a0
            r0 = 0
            if (r6 == 0) goto L22
            R3.I[] r6 = r7.f16516X
            int r1 = r6.length
            r2 = 0
        Lb:
            if (r2 >= r1) goto L22
            r3 = r6[r2]
            r3.j()
            androidx.media3.exoplayer.drm.f r4 = r3.f16618h
            if (r4 == 0) goto L1f
            androidx.media3.exoplayer.drm.j$a r5 = r3.f16615e
            r4.d(r5)
            r3.f16618h = r0
            r3.f16617g = r0
        L1f:
            int r2 = r2 + 1
            goto Lb
        L22:
            V3.j r6 = r7.f16550y
            r6.c(r7)
            android.os.Handler r6 = r7.f16512T
            r6.removeCallbacksAndMessages(r0)
            r7.f16513U = r0
            r6 = 1
            r7.f16548t0 = r6
            return
    }

    @Override // R3.InterfaceC1871v
    public final void maybeThrowSourceInfoRefreshError() {
            r0 = this;
            return
    }

    @Override // R3.AbstractC1851a
    public final void r(F3.C r3) {
            r2 = this;
            r2.f16584s = r3
            android.os.Looper r3 = android.os.Looper.myLooper()
            r3.getClass()
            J3.R0 r0 = r2.f16707g
            r0.getClass()
            androidx.media3.exoplayer.drm.k r1 = r2.f16576j
            r1.d(r3, r0)
            r1.prepare()
            r2.u()
            return
    }

    @Override // R3.AbstractC1851a
    public final void t() {
            r0 = this;
            androidx.media3.exoplayer.drm.k r0 = r0.f16576j
            r0.release()
            return
    }

    public final void u() {
            r6 = this;
            R3.M r0 = new R3.M
            long r1 = r6.f16580o
            boolean r3 = r6.f16581p
            boolean r4 = r6.f16582q
            z3.w r5 = r6.b()
            r0.<init>(r1, r3, r4, r5)
            boolean r1 = r6.f16579n
            if (r1 == 0) goto L19
            R3.G$a r1 = new R3.G$a
            r1.<init>(r0)
            r0 = r1
        L19:
            r6.s(r0)
            return
    }

    public final void v(long r3, Z3.F r5, boolean r6) {
            r2 = this;
            boolean r0 = r2.f16583r
            if (r0 == 0) goto Lb
            boolean r0 = r5.a()
            if (r0 == 0) goto Lb
            goto L34
        Lb:
            boolean r0 = r5.a()
            r0 = r0 ^ 1
            r2.f16583r = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 != 0) goto L1e
            long r3 = r2.f16580o
        L1e:
            boolean r5 = r5.isSeekable()
            boolean r0 = r2.f16579n
            if (r0 != 0) goto L35
            long r0 = r2.f16580o
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L35
            boolean r0 = r2.f16581p
            if (r0 != r5) goto L35
            boolean r0 = r2.f16582q
            if (r0 != r6) goto L35
        L34:
            return
        L35:
            r2.f16580o = r3
            r2.f16581p = r5
            r2.f16582q = r6
            r3 = 0
            r2.f16579n = r3
            r2.u()
            return
    }
}
