package androidx.media3.exoplayer.hls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class HlsMediaSource extends R3.AbstractC1851a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final L3.d f32029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final L3.c f32030i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.apple.android.music.library3.W f32031j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.k f32032k;
    public final V3.h l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f32033m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f32034n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f32035o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final M3.b f32036p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final long f32037q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f32038r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p509z3.C7059w.f f32039s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public F3.C f32040t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public p509z3.C7059w f32041u;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Factory implements R3.InterfaceC1871v.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final L3.c f32042a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public L3.d f32043b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p450w4.e f32044c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f32045d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f32046e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final M3.a f32047f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final F9.g f32048g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final com.apple.android.music.library3.W f32049h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final androidx.media3.exoplayer.drm.d f32050i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final V3.h f32051j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f32052k;
        public boolean l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f32053m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final long f32054n;

        public Factory(F3.f.a r3) {
                r2 = this;
                L3.c r0 = new L3.c
                r0.<init>(r3)
                r2.<init>()
                r2.f32042a = r0
                androidx.media3.exoplayer.drm.d r3 = new androidx.media3.exoplayer.drm.d
                r3.<init>()
                r2.f32050i = r3
                M3.a r3 = new M3.a
                r3.<init>()
                r2.f32047f = r3
                F9.g r3 = M3.b.f11978V
                r2.f32048g = r3
                V3.h r3 = new V3.h
                r0 = -1
                r3.<init>(r0)
                r2.f32051j = r3
                com.apple.android.music.library3.W r3 = new com.apple.android.music.library3.W
                r3.<init>()
                r2.f32049h = r3
                r3 = 1
                r2.f32053m = r3
                r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r2.f32054n = r0
                r2.f32052k = r3
                r2.l = r3
                r0 = 3
                r2.f32046e = r0
                r2.f32045d = r3
                return
        }

        @Override // R3.InterfaceC1871v.a
        public final void a(p450w4.e r1) {
                r0 = this;
                r0.f32044c = r1
                return
        }

        @Override // R3.InterfaceC1871v.a
        public final R3.InterfaceC1871v b(p509z3.C7059w r14) {
                r13 = this;
                z3.w$g r2 = r14.f86990b
                r2.getClass()
                L3.d r2 = r13.f32043b
                if (r2 != 0) goto L1a
                L3.d r2 = new L3.d
                r2.<init>()
                w4.e r3 = new w4.e
                r3.<init>()
                r2.f11392a = r3
                r3 = 3
                r2.f11394c = r3
                r13.f32043b = r2
            L1a:
                w4.e r2 = r13.f32044c
                if (r2 == 0) goto L22
                L3.d r3 = r13.f32043b
                r3.f11392a = r2
            L22:
                L3.d r3 = r13.f32043b
                boolean r2 = r13.f32045d
                r3.f11393b = r2
                int r2 = r13.f32046e
                r3.f11394c = r2
                M3.a r2 = r13.f32047f
                z3.w$g r4 = r14.f86990b
                java.util.List<z3.I> r4 = r4.f87086e
                boolean r5 = r4.isEmpty()
                if (r5 != 0) goto L3e
                M3.c r5 = new M3.c
                r5.<init>(r2, r4)
                r2 = r5
            L3e:
                androidx.media3.exoplayer.hls.HlsMediaSource r4 = new androidx.media3.exoplayer.hls.HlsMediaSource
                androidx.media3.exoplayer.drm.d r5 = r13.f32050i
                androidx.media3.exoplayer.drm.k r5 = r5.get(r14)
                V3.h r6 = r13.f32051j
                F9.g r7 = r13.f32048g
                r7.getClass()
                M3.b r7 = new M3.b
                L3.c r8 = r13.f32042a
                r7.<init>(r8, r6, r2)
                boolean r11 = r13.l
                r2 = r4
                com.apple.android.music.library3.W r4 = r13.f32049h
                r10 = r2
                r2 = r8
                long r8 = r13.f32054n
                r12 = r10
                boolean r10 = r13.f32052k
                int r0 = r13.f32053m
                r1 = r12
                r12 = r0
                r0 = r1
                r1 = r14
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r10, r11, r12)
                return r0
        }

        @Override // R3.InterfaceC1871v.a
        @java.lang.Deprecated
        public final void c(boolean r1) {
                r0 = this;
                r0.f32045d = r1
                return
        }

        @Override // R3.InterfaceC1871v.a
        public final void d() {
                r1 = this;
                r0 = 0
                r1.l = r0
                return
        }

        @Override // R3.InterfaceC1871v.a
        public final void e(int r1) {
                r0 = this;
                r0.f32046e = r1
                return
        }
    }

    static {
            java.lang.String r0 = "media3.exoplayer.hls"
            p509z3.x.a(r0)
            return
    }

    public HlsMediaSource() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public HlsMediaSource(p509z3.C7059w r1, L3.c r2, L3.d r3, com.apple.android.music.library3.W r4, androidx.media3.exoplayer.drm.k r5, V3.h r6, M3.b r7, long r8, boolean r10, boolean r11, int r12) {
            r0 = this;
            r0.<init>()
            r0.f32041u = r1
            z3.w$f r1 = r1.f86991c
            r0.f32039s = r1
            r0.f32030i = r2
            r0.f32029h = r3
            r0.f32031j = r4
            r0.f32032k = r5
            r0.l = r6
            r0.f32036p = r7
            r0.f32037q = r8
            r0.f32033m = r10
            r0.f32034n = r11
            r0.f32035o = r12
            r1 = 1
            r0.f32038r = r1
            return
    }

    public static M3.d.c u(Uf.E r5, long r6) {
            r0 = 0
            r1 = 0
        L2:
            int r2 = r5.size()
            if (r1 >= r2) goto L20
            java.lang.Object r2 = r5.get(r1)
            M3.d$c r2 = (M3.d.c) r2
            long r3 = r2.f12088e
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 > 0) goto L1a
            boolean r4 = r2.f12077x
            if (r4 == 0) goto L1a
            r0 = r2
            goto L1d
        L1a:
            if (r3 <= 0) goto L1d
            goto L20
        L1d:
            int r1 = r1 + 1
            goto L2
        L20:
            return r0
    }

    @Override // R3.InterfaceC1871v
    public final synchronized p509z3.C7059w b() {
            r1 = this;
            monitor-enter(r1)
            z3.w r0 = r1.f32041u     // Catch: java.lang.Throwable -> L5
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
            z3.w$g r0 = r4.f86990b
            r0.getClass()
            z3.w$g r1 = r5.f86990b
            if (r1 == 0) goto L37
            android.net.Uri r2 = r1.f87082a
            android.net.Uri r3 = r0.f87082a
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L37
            java.util.List<z3.I> r2 = r1.f87086e
            java.util.List<z3.I> r3 = r0.f87086e
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L37
            z3.w$e r1 = r1.f87084c
            z3.w$e r0 = r0.f87084c
            boolean r0 = java.util.Objects.equals(r1, r0)
            if (r0 == 0) goto L37
            z3.w$f r4 = r4.f86991c
            z3.w$f r5 = r5.f86991c
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L37
            r4 = 1
            return r4
        L37:
            r4 = 0
            return r4
    }

    @Override // R3.InterfaceC1871v
    public final R3.InterfaceC1870u h(R3.InterfaceC1871v.b r16, V3.b r17, long r18) {
            r15 = this;
            r0 = r16
            R3.z$a r8 = new R3.z$a
            R3.z$a r1 = r15.f16703c
            java.util.concurrent.CopyOnWriteArrayList<R3.z$a$a> r1 = r1.f16844c
            r2 = 0
            r8.<init>(r1, r2, r0)
            androidx.media3.exoplayer.drm.j$a r6 = new androidx.media3.exoplayer.drm.j$a
            androidx.media3.exoplayer.drm.j$a r1 = r15.f16704d
            java.util.concurrent.CopyOnWriteArrayList<androidx.media3.exoplayer.drm.j$a$a> r1 = r1.f31943c
            r6.<init>(r1, r2, r0)
            L3.i r0 = new L3.i
            F3.C r4 = r15.f32040t
            J3.R0 r14 = r15.f16707g
            r14.getClass()
            boolean r12 = r15.f32034n
            int r13 = r15.f32035o
            L3.d r1 = r15.f32029h
            M3.b r2 = r15.f32036p
            L3.c r3 = r15.f32030i
            androidx.media3.exoplayer.drm.k r5 = r15.f32032k
            V3.h r7 = r15.l
            com.apple.android.music.library3.W r10 = r15.f32031j
            boolean r11 = r15.f32033m
            r9 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r0
    }

    @Override // R3.InterfaceC1871v
    public final synchronized void i(p509z3.C7059w r1) {
            r0 = this;
            monitor-enter(r0)
            r0.f32041u = r1     // Catch: java.lang.Throwable -> L5
            monitor-exit(r0)
            return
        L5:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            throw r1
    }

    @Override // R3.InterfaceC1871v
    public final void j(R3.InterfaceC1870u r12) {
            r11 = this;
            L3.i r12 = (L3.i) r12
            M3.b r11 = r12.f11464b
            java.util.concurrent.CopyOnWriteArrayList<M3.j> r11 = r11.f11989e
            r11.remove(r12)
            L3.m[] r11 = r12.f11458W
            int r0 = r11.length
            r1 = 0
            r2 = r1
        Le:
            r3 = 0
            if (r2 >= r0) goto L5e
            r4 = r11[r2]
            boolean r5 = r4.f11509g0
            if (r5 == 0) goto L32
            L3.m$b[] r5 = r4.f11494Y
            int r6 = r5.length
            r7 = r1
        L1b:
            if (r7 >= r6) goto L32
            r8 = r5[r7]
            r8.j()
            androidx.media3.exoplayer.drm.f r9 = r8.f16618h
            if (r9 == 0) goto L2f
            androidx.media3.exoplayer.drm.j$a r10 = r8.f16615e
            r9.d(r10)
            r8.f16618h = r3
            r8.f16617g = r3
        L2f:
            int r7 = r7 + 1
            goto L1b
        L32:
            L3.f r5 = r4.f11502d
            U3.q r6 = r5.f11411r
            int r6 = r6.getSelectedIndexInTrackGroup()
            M3.m[] r7 = r5.f11399e
            r6 = r7[r6]
            android.net.Uri r6 = r6.c()
            M3.b r7 = r5.f11401g
            r7.b(r6)
            r5.f11407n = r3
            V3.j r5 = r4.l
            r5.c(r4)
            android.os.Handler r5 = r4.f11490U
            r5.removeCallbacksAndMessages(r3)
            r3 = 1
            r4.f11516k0 = r3
            java.util.ArrayList<L3.j> r3 = r4.f11491V
            r3.clear()
            int r2 = r2 + 1
            goto Le
        L5e:
            r12.f11465b0 = r1
            r12.f11455T = r3
            return
    }

    @Override // R3.InterfaceC1871v
    public final void maybeThrowSourceInfoRefreshError() throws java.io.IOException {
            r3 = this;
            M3.b r3 = r3.f32036p
            V3.j r0 = r3.f11991g
            if (r0 == 0) goto L1b
            java.io.IOException r1 = r0.f23422c
            if (r1 != 0) goto L1a
            V3.j$c<? extends V3.j$d> r0 = r0.f23421b
            if (r0 == 0) goto L1b
            java.io.IOException r1 = r0.f23429e
            if (r1 == 0) goto L1b
            int r2 = r0.f23430f
            int r0 = r0.f23425a
            if (r2 > r0) goto L19
            goto L1b
        L19:
            throw r1
        L1a:
            throw r1
        L1b:
            z3.B r0 = r3.l
            if (r0 != 0) goto L27
            android.net.Uri r0 = r3.f11981M
            if (r0 == 0) goto L26
            r3.p(r0)
        L26:
            return
        L27:
            throw r0
    }

    @Override // R3.AbstractC1851a
    public final void r(F3.C r20) {
            r19 = this;
            r0 = r19
            r1 = r20
            r0.f32040t = r1
            android.os.Looper r1 = android.os.Looper.myLooper()
            r1.getClass()
            J3.R0 r2 = r0.f16707g
            r2.getClass()
            androidx.media3.exoplayer.drm.k r3 = r0.f32032k
            r3.d(r1, r2)
            r3.prepare()
            R3.z$a r1 = new R3.z$a
            R3.z$a r2 = r0.f16703c
            java.util.concurrent.CopyOnWriteArrayList<R3.z$a$a> r2 = r2.f16844c
            r3 = 0
            r4 = 0
            r1.<init>(r2, r3, r4)
            z3.w r2 = r0.b()
            z3.w$g r2 = r2.f86990b
            r2.getClass()
            M3.b r5 = r0.f32036p
            r5.getClass()
            android.os.Handler r4 = C3.d0.p(r4)
            r5.f11992h = r4
            r5.f11990f = r1
            r5.f11993j = r0
            java.util.Map r18 = java.util.Collections.EMPTY_MAP
            java.lang.String r0 = "The uri must be set."
            android.net.Uri r7 = r2.f87082a
            F3.m.u(r7, r0)
            F3.n r6 = new F3.n
            r12 = 0
            r14 = -1
            r10 = 0
            r8 = 1
            r9 = 0
            r16 = 0
            r17 = 1
            r6.<init>(r7, r8, r9, r10, r12, r14, r16, r17, r18)
            V3.k r0 = new V3.k
            L3.c r1 = r5.f11985a
            F3.f$a r1 = r1.f11390a
            F3.f r1 = r1.createDataSource()
            M3.i r2 = r5.f11986b
            V3.k$a r2 = r2.createPlaylistParser()
            r0.<init>(r1, r6, r2)
            V3.j r1 = r5.f11991g
            if (r1 != 0) goto L6f
            r3 = 1
        L6f:
            F3.m.y(r3)
            V3.j r1 = new V3.j
            java.lang.String r2 = "DefaultHlsPlaylistTracker:MultivariantPlaylist"
            r1.<init>(r2)
            r5.f11991g = r1
            V3.h r2 = r5.f11987c
            int r3 = r0.f23438c
            int r2 = r2.getMinimumLoadableRetryCount(r3)
            r1.d(r0, r5, r2)
            return
    }

    @Override // R3.AbstractC1851a
    public final void t() {
            r6 = this;
            M3.b r0 = r6.f32036p
            r1 = 0
            r0.f11981M = r1
            r0.f11982Q = r1
            r0.f11994k = r1
            r0.f11995x = r1
            r0.f11996y = r1
            r0.f11979H = r1
            r0.f11980L = r1
            r0.l = r1
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.f11984U = r2
            V3.j r2 = r0.f11991g
            r2.c(r1)
            r0.f11991g = r1
            java.util.HashMap<android.net.Uri, M3.b$c> r2 = r0.f11988d
            java.util.Collection r3 = r2.values()
            java.util.Iterator r3 = r3.iterator()
        L2b:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L53
            java.lang.Object r4 = r3.next()
            M3.b$c r4 = (M3.b.c) r4
            java.util.HashMap r4 = r4.f12011b
            java.util.Collection r4 = r4.values()
            java.util.Iterator r4 = r4.iterator()
        L41:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L2b
            java.lang.Object r5 = r4.next()
            M3.b$b r5 = (M3.b.C0112b) r5
            V3.j r5 = r5.f12000c
            r5.c(r1)
            goto L41
        L53:
            android.os.Handler r3 = r0.f11992h
            r3.removeCallbacksAndMessages(r1)
            r0.f11992h = r1
            r2.clear()
            androidx.media3.exoplayer.drm.k r6 = r6.f32032k
            r6.release()
            return
    }

    public final void v(M3.d r41) {
            r40 = this;
            r0 = r40
            r1 = r41
            boolean r2 = r1.f12026p
            long r5 = r1.f12019h
            if (r2 == 0) goto L10
            long r7 = C3.d0.e0(r5)
            r12 = r7
            goto L15
        L10:
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L15:
            r7 = 1
            r8 = 2
            int r9 = r1.f12015d
            if (r9 == r8) goto L24
            if (r9 != r7) goto L1e
            goto L24
        L1e:
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L25
        L24:
            r10 = r12
        L25:
            Bd.c r14 = new Bd.c
            M3.b r15 = r0.f32036p
            r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            M3.f r3 = r15.f11994k
            r3.getClass()
            r4 = 2
            r14.<init>(r4)
            boolean r4 = r15.f11983T
            r19 = r9
            long r8 = r1.f12031u
            r20 = 0
            Uf.E<z3.n> r7 = r1.f12033x
            r22 = r2
            Uf.E r2 = r1.f12028r
            r23 = r4
            boolean r4 = r1.f12018g
            r24 = r5
            r6 = r4
            long r4 = r1.f12016e
            if (r23 == 0) goto L1c0
            r26 = r4
            long r4 = r15.f11984U
            long r4 = r24 - r4
            boolean r15 = r1.f12025o
            if (r15 == 0) goto L5d
            long r30 = r4 + r8
            goto L5f
        L5d:
            r30 = r16
        L5f:
            if (r22 == 0) goto L74
            r22 = r4
            long r4 = r0.f32037q
            long r4 = C3.d0.z(r4)
            long r4 = C3.d0.N(r4)
            long r24 = r24 + r8
            long r4 = r4 - r24
            r34 = r4
            goto L78
        L74:
            r22 = r4
            r34 = r20
        L78:
            z3.w$f r4 = r0.f32039s
            long r4 = r4.f87065a
            int r24 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            r32 = r4
            M3.d$g r4 = r1.f12032v
            if (r24 == 0) goto L8d
            long r24 = C3.d0.N(r32)
            r32 = r24
            r24 = r6
            goto Lbe
        L8d:
            int r5 = (r26 > r16 ? 1 : (r26 == r16 ? 0 : -1))
            if (r5 == 0) goto L9a
            long r24 = r8 - r26
            r38 = r24
            r24 = r6
            r5 = r38
            goto Lba
        L9a:
            r24 = r6
            long r5 = r4.f12097d
            int r25 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r25 == 0) goto Lad
            r32 = r5
            long r5 = r1.f12024n
            int r5 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r5 == 0) goto Lad
            r5 = r32
            goto Lba
        Lad:
            long r5 = r4.f12096c
            int r25 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r25 == 0) goto Lb4
            goto Lba
        Lb4:
            r32 = 3
            long r5 = r1.f12023m
            long r5 = r5 * r32
        Lba:
            long r5 = r5 + r34
            r32 = r5
        Lbe:
            long r36 = r8 + r34
            long r5 = C3.d0.k(r32, r34, r36)
            z3.w r8 = r0.b()
            z3.w$f r8 = r8.f86991c
            float r9 = r8.f87068d
            r25 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r9 = (r9 > r25 ? 1 : (r9 == r25 ? 0 : -1))
            if (r9 != 0) goto Le7
            float r8 = r8.f87069e
            int r8 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
            if (r8 != 0) goto Le7
            long r8 = r4.f12096c
            int r8 = (r8 > r16 ? 1 : (r8 == r16 ? 0 : -1))
            if (r8 != 0) goto Le7
            long r8 = r4.f12097d
            int r4 = (r8 > r16 ? 1 : (r8 == r16 ? 0 : -1))
            if (r4 != 0) goto Le7
            r4 = 1
            goto Le8
        Le7:
            r4 = 0
        Le8:
            z3.w$f r8 = r0.f32039s
            z3.w$f$a r8 = r8.a()
            r32 = r5
            r6 = r4
            long r4 = C3.d0.e0(r32)
            r8.f87070a = r4
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r6 == 0) goto Lfd
            r5 = r4
            goto L101
        Lfd:
            z3.w$f r5 = r0.f32039s
            float r5 = r5.f87068d
        L101:
            r8.f87073d = r5
            if (r6 == 0) goto L106
            goto L10a
        L106:
            z3.w$f r4 = r0.f32039s
            float r4 = r4.f87069e
        L10a:
            r8.f87074e = r4
            z3.w$f r4 = new z3.w$f
            r4.<init>(r8)
            r0.f32039s = r4
            z3.w r4 = r0.f32041u
            if (r4 != 0) goto L11d
            java.lang.String r4 = "updateLiveConfiguration() ERROR invalid mediaItem"
            C3.C1005x.b(r4)
            goto L13a
        L11d:
            z3.y r4 = r4.f86992d
            if (r4 != 0) goto L127
            java.lang.String r4 = "updateLiveConfiguration() ERROR invalid mediaMetadata"
            C3.C1005x.b(r4)
            goto L13a
        L127:
            android.os.Bundle r4 = r4.f87167J
            if (r4 != 0) goto L131
            java.lang.String r4 = "updateLiveConfiguration() ERROR invalid extras"
            C3.C1005x.b(r4)
            goto L13a
        L131:
            java.lang.String r5 = "targetLiveOffset"
            long r8 = C3.d0.e0(r32)
            r4.putLong(r5, r8)
        L13a:
            int r4 = (r26 > r16 ? 1 : (r26 == r16 ? 0 : -1))
            if (r4 == 0) goto L141
            r4 = r26
            goto L14b
        L141:
            z3.w$f r4 = r0.f32039s
            long r4 = r4.f87065a
            long r4 = C3.d0.N(r4)
            long r4 = r36 - r4
        L14b:
            if (r24 == 0) goto L150
        L14d:
            r20 = r4
            goto L17f
        L150:
            Uf.E r6 = r1.f12029s
            M3.d$c r6 = u(r6, r4)
            if (r6 == 0) goto L15b
            long r4 = r6.f12088e
            goto L14d
        L15b:
            boolean r6 = r2.isEmpty()
            if (r6 == 0) goto L162
            goto L17f
        L162:
            java.lang.Long r6 = java.lang.Long.valueOf(r4)
            r8 = 1
            int r6 = C3.d0.d(r2, r6, r8)
            java.lang.Object r2 = r2.get(r6)
            M3.d$e r2 = (M3.d.e) r2
            Uf.E r6 = r2.f12083y
            M3.d$c r4 = u(r6, r4)
            if (r4 == 0) goto L17c
            long r4 = r4.f12088e
            goto L14d
        L17c:
            long r4 = r2.f12088e
            goto L14d
        L17f:
            boolean r2 = r0.f32038r
            r4 = 0
            if (r2 == 0) goto L18e
            r0.f32038r = r4
            long r5 = r3.f12110o
            int r2 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r2 == 0) goto L18e
            r20 = r5
        L18e:
            r5 = r19
            r2 = 2
            if (r5 != r2) goto L19a
            boolean r2 = r1.f12017f
            if (r2 == 0) goto L19a
            r24 = 1
            goto L19c
        L19a:
            r24 = r4
        L19c:
            R3.M r9 = new R3.M
            r29 = 1
            r2 = r15 ^ 1
            z3.w r26 = r0.b()
            z3.w$f r5 = r0.f32039s
            Uf.E r28 = Uf.E.y(r7)
            long r6 = r1.f12031u
            r18 = r22
            r22 = 1
            r23 = r2
            r27 = r5
            r16 = r6
            r25 = r14
            r14 = r30
            r9.<init>(r10, r12, r14, r16, r18, r20, r22, r23, r24, r25, r26, r27, r28)
            goto L20a
        L1c0:
            r26 = r4
            r24 = r6
            r25 = r14
            r4 = 0
            int r5 = (r26 > r16 ? 1 : (r26 == r16 ? 0 : -1))
            if (r5 == 0) goto L1ef
            boolean r5 = r2.isEmpty()
            if (r5 == 0) goto L1d2
            goto L1ef
        L1d2:
            if (r24 != 0) goto L1ed
            int r5 = (r26 > r8 ? 1 : (r26 == r8 ? 0 : -1))
            if (r5 != 0) goto L1d9
            goto L1ed
        L1d9:
            java.lang.Long r5 = java.lang.Long.valueOf(r26)
            r8 = 1
            int r5 = C3.d0.d(r2, r5, r8)
            java.lang.Object r2 = r2.get(r5)
            M3.d$e r2 = (M3.d.e) r2
            long r5 = r2.f12088e
            r20 = r5
            goto L1ef
        L1ed:
            r20 = r26
        L1ef:
            R3.M r9 = new R3.M
            z3.w r26 = r0.b()
            Uf.E r28 = Uf.E.y(r7)
            r22 = 1
            r23 = 0
            long r14 = r1.f12031u
            r18 = 0
            r24 = 1
            r27 = 0
            r16 = r14
            r9.<init>(r10, r12, r14, r16, r18, r20, r22, r23, r24, r25, r26, r27, r28)
        L20a:
            java.lang.String r1 = "onPrimaryPlaylistRefreshed() refreshing playlist..."
            C3.C1005x.b(r1)
            z3.w r1 = r0.f32041u
            if (r1 != 0) goto L21a
            java.lang.String r1 = "addSessionDataToMediaItem() ERROR invalid mediaItem"
            C3.C1005x.b(r1)
            goto L299
        L21a:
            z3.y r1 = r1.f86992d
            if (r1 != 0) goto L225
            java.lang.String r1 = "addSessionDataToMediaItem() ERROR invalid mediaMetadata"
            C3.C1005x.b(r1)
            goto L299
        L225:
            android.os.Bundle r1 = r1.f87167J
            if (r1 != 0) goto L22f
            java.lang.String r1 = "addSessionDataToMediaItem() ERROR invalid extras"
            C3.C1005x.b(r1)
            goto L299
        L22f:
            java.util.List<M3.f$b> r2 = r3.f12109n
            if (r2 == 0) goto L294
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L23a
            goto L294
        L23a:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "addSessionDataToMediaItem() numOfElements: "
            r3.<init>(r5)
            int r5 = r2.size()
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            C3.C1005x.b(r3)
            android.util.SparseArray r3 = new android.util.SparseArray
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
            r7 = r4
        L259:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L28e
            java.lang.Object r4 = r2.next()
            M3.f$b r4 = (M3.f.b) r4
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.lang.String r6 = r4.f12115a
            java.lang.String r8 = "data-id"
            r5.putString(r8, r6)
            java.lang.String r6 = "language"
            java.lang.String r8 = r4.f12117c
            r5.putString(r6, r8)
            java.lang.String r6 = "uri"
            java.lang.String r8 = r4.f12118d
            r5.putString(r6, r8)
            java.lang.String r6 = "value"
            java.lang.String r4 = r4.f12116b
            r5.putString(r6, r4)
            r3.append(r7, r5)
            r29 = 1
            int r7 = r7 + 1
            goto L259
        L28e:
            java.lang.String r2 = "session-data"
            r1.putSparseParcelableArray(r2, r3)
            goto L299
        L294:
            java.lang.String r1 = "addSessionDataToMediaItem() ERROR invalid sessionData from MVP"
            C3.C1005x.b(r1)
        L299:
            r0.s(r9)
            return
    }
}
