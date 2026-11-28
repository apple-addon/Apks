package M3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements V3.j.a<V3.k<M3.g>> {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final F9.g f11978V = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Uf.E<M3.m> f11979H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Uf.E<M3.m> f11980L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public android.net.Uri f11981M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public M3.d f11982Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f11983T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public long f11984U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L3.c f11985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final M3.i f11986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V3.h f11987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.HashMap<android.net.Uri, M3.b.c> f11988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList<M3.j> f11989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public R3.z.a f11990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public V3.j f11991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.os.Handler f11992h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.media3.exoplayer.hls.HlsMediaSource f11993j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public M3.f f11994k;
    public p509z3.B l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Uf.E<M3.m> f11995x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Uf.E<M3.m> f11996y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements M3.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ M3.b f11997a;

        public a(M3.b r1) {
                r0 = this;
                r0.<init>()
                r0.f11997a = r1
                return
        }

        @Override // M3.j
        public final boolean b(android.net.Uri r10, V3.i.c r11, boolean r12) {
                r9 = this;
                M3.b r9 = r9.f11997a
                M3.d r12 = r9.f11982Q
                r0 = 0
                if (r12 != 0) goto L80
                long r1 = android.os.SystemClock.elapsedRealtime()
                java.util.HashMap<android.net.Uri, M3.b$c> r12 = r9.f11988d
                java.lang.Object r3 = r12.get(r10)
                M3.b$c r3 = (M3.b.c) r3
                r3.getClass()
                M3.m r3 = r3.f12010a
                java.util.HashMap<java.lang.String, android.net.Uri> r4 = r3.f12219b
                int r4 = r4.size()
                java.util.HashMap<java.lang.String, android.net.Uri> r3 = r3.f12219b
                java.util.Collection r3 = r3.values()
                Uf.L r3 = Uf.L.y(r3)
                Uf.z0 r3 = r3.r()
                r5 = r0
            L2d:
                boolean r6 = r3.hasNext()
                if (r6 == 0) goto L42
                java.lang.Object r6 = r3.next()
                android.net.Uri r6 = (android.net.Uri) r6
                boolean r6 = r9.m(r6, r1)
                if (r6 == 0) goto L2d
                int r5 = r5 + 1
                goto L2d
            L42:
                Uf.E<M3.m> r3 = r9.f11995x
                int r3 = r3.size()
                Uf.E<M3.m> r6 = r9.f11995x
                Uf.E$b r6 = r6.B(r0)
                r7 = r0
            L4f:
                boolean r8 = r6.hasNext()
                if (r8 == 0) goto L64
                java.lang.Object r8 = r6.next()
                M3.m r8 = (M3.m) r8
                boolean r8 = r9.l(r8, r1)
                if (r8 == 0) goto L4f
                int r7 = r7 + 1
                goto L4f
            L64:
                V3.i$a r1 = new V3.i$a
                r1.<init>(r4, r5, r3, r7)
                V3.h r9 = r9.f11987c
                V3.i$b r9 = r9.b(r1, r11)
                if (r9 == 0) goto L80
                java.lang.Object r11 = r12.get(r10)
                M3.b$c r11 = (M3.b.c) r11
                if (r11 == 0) goto L80
                long r0 = r9.f23414b
                boolean r9 = M3.b.c.c(r11, r10, r0)
                return r9
            L80:
                return r0
        }

        @Override // M3.j
        public final void onPlaylistChanged() {
                r1 = this;
                M3.b r0 = r1.f11997a
                java.util.concurrent.CopyOnWriteArrayList<M3.j> r0 = r0.f11989e
                r0.remove(r1)
                return
        }
    }

    /* JADX INFO: renamed from: M3.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class C0112b implements V3.j.a<V3.k<M3.g>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.net.Uri f11998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f11999b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final V3.j f12000c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final F3.f f12001d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public M3.d f12002e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f12003f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f12004g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f12005h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f12006j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f12007k;
        public java.io.IOException l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f12008x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final /* synthetic */ M3.b f12009y;

        public C0112b(M3.b r1, android.net.Uri r2, java.lang.String r3) {
                r0 = this;
                r0.<init>()
                r0.f12009y = r1
                r0.f11998a = r2
                r0.f11999b = r3
                r1.getClass()
                V3.j r2 = new V3.j
                java.lang.String r3 = "DefaultHlsPlaylistTracker:MediaPlaylist"
                r2.<init>(r3)
                r0.f12000c = r2
                L3.c r1 = r1.f11985a
                F3.f$a r1 = r1.f11390a
                F3.f r1 = r1.createDataSource()
                r0.f12001d = r1
                return
        }

        public final android.net.Uri a() {
                r8 = this;
                M3.d r0 = r8.f12002e
                android.net.Uri r1 = r8.f11998a
                if (r0 == 0) goto L7d
                M3.d$g r0 = r0.f12032v
                long r2 = r0.f12094a
                r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 != 0) goto L18
                boolean r0 = r0.f12098e
                if (r0 != 0) goto L18
                goto L7d
            L18:
                android.net.Uri$Builder r0 = r1.buildUpon()
                M3.d r1 = r8.f12002e
                M3.d$g r2 = r1.f12032v
                boolean r2 = r2.f12098e
                if (r2 == 0) goto L60
                Uf.E r2 = r1.f12028r
                int r2 = r2.size()
                long r2 = (long) r2
                long r6 = r1.f12022k
                long r6 = r6 + r2
                java.lang.String r1 = "_HLS_msn"
                java.lang.String r2 = java.lang.String.valueOf(r6)
                r0.appendQueryParameter(r1, r2)
                M3.d r1 = r8.f12002e
                long r2 = r1.f12024n
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 == 0) goto L60
                Uf.E r1 = r1.f12029s
                int r2 = r1.size()
                boolean r3 = r1.isEmpty()
                if (r3 != 0) goto L57
                java.lang.Object r1 = Re.M.d(r1)
                M3.d$c r1 = (M3.d.c) r1
                boolean r1 = r1.f12078y
                if (r1 == 0) goto L57
                int r2 = r2 + (-1)
            L57:
                java.lang.String r1 = "_HLS_part"
                java.lang.String r2 = java.lang.String.valueOf(r2)
                r0.appendQueryParameter(r1, r2)
            L60:
                M3.d r8 = r8.f12002e
                M3.d$g r8 = r8.f12032v
                long r1 = r8.f12094a
                int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r1 == 0) goto L78
                boolean r8 = r8.f12095b
                if (r8 == 0) goto L71
                java.lang.String r8 = "v2"
                goto L73
            L71:
                java.lang.String r8 = "YES"
            L73:
                java.lang.String r1 = "_HLS_skip"
                r0.appendQueryParameter(r1, r8)
            L78:
                android.net.Uri r8 = r0.build()
                return r8
            L7d:
                return r1
        }

        public final void b(android.net.Uri r17) {
                r16 = this;
                r0 = r16
                M3.b r1 = r0.f12009y
                M3.i r2 = r1.f11986b
                M3.f r3 = r1.f11994k
                M3.d r4 = r0.f12002e
                V3.k$a r2 = r2.a(r3, r4)
                java.util.Map r15 = java.util.Collections.EMPTY_MAP
                java.lang.String r3 = "The uri must be set."
                r4 = r17
                F3.m.u(r4, r3)
                F3.n r3 = new F3.n
                r13 = 0
                r14 = 1
                r7 = 0
                r5 = 1
                r6 = 0
                r9 = 0
                r11 = -1
                r3.<init>(r4, r5, r6, r7, r9, r11, r13, r14, r15)
                V3.k r4 = new V3.k
                F3.f r5 = r0.f12001d
                r4.<init>(r5, r3, r2)
                int r2 = r4.f23438c
                V3.h r1 = r1.f11987c
                int r1 = r1.getMinimumLoadableRetryCount(r2)
                V3.j r2 = r0.f12000c
                r2.d(r4, r0, r1)
                return
        }

        @Override // V3.j.a
        public final void c(V3.j.d r12, long r13, long r15, boolean r17) {
                r11 = this;
                V3.k r12 = (V3.k) r12
                R3.q r0 = new R3.q
                long r1 = r12.f23436a
                F3.A r1 = r12.f23439d
                android.net.Uri r2 = r1.f3706c
                java.util.Map<java.lang.String, java.util.List<java.lang.String>> r3 = r1.f3707d
                long r8 = r1.f3705b
                F3.n r1 = r12.f23437b
                r4 = r13
                r6 = r15
                r0.<init>(r1, r2, r3, r4, r6, r8)
                M3.b r11 = r11.f12009y
                V3.h r12 = r11.f11987c
                r12.getClass()
                R3.z$a r11 = r11.f11990f
                r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r2 = 4
                r3 = -1
                r4 = 0
                r5 = 0
                r6 = 0
                r1 = r0
                r0 = r11
                r0.b(r1, r2, r3, r4, r5, r6, r7, r9)
                return
        }

        public final void d(android.net.Uri r8) {
                r7 = this;
                r0 = 0
                r7.f12006j = r0
                boolean r0 = r7.f12007k
                if (r0 != 0) goto L34
                V3.j r0 = r7.f12000c
                boolean r1 = r0.b()
                if (r1 != 0) goto L34
                java.io.IOException r0 = r0.f23422c
                if (r0 == 0) goto L15
                return
            L15:
                long r0 = android.os.SystemClock.elapsedRealtime()
                long r2 = r7.f12005h
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 >= 0) goto L31
                r4 = 1
                r7.f12007k = r4
                M3.b r4 = r7.f12009y
                android.os.Handler r4 = r4.f11992h
                C3.X r5 = new C3.X
                r6 = 1
                r5.<init>(r7, r6, r8)
                long r2 = r2 - r0
                r4.postDelayed(r5, r2)
                return
            L31:
                r7.b(r8)
            L34:
                return
        }

        @Override // V3.j.a
        public final void e(V3.j.d r17, long r18, long r20, int r22) {
                r16 = this;
                r0 = r17
                V3.k r0 = (V3.k) r0
                if (r22 != 0) goto L15
                R3.q r1 = new R3.q
                long r2 = r0.f23436a
                F3.n r2 = r0.f23437b
                r7 = r18
                r1.<init>(r2, r7)
                r5 = r1
            L12:
                r1 = r16
                goto L2c
            L15:
                r7 = r18
                R3.q r3 = new R3.q
                long r1 = r0.f23436a
                F3.A r1 = r0.f23439d
                android.net.Uri r5 = r1.f3706c
                java.util.Map<java.lang.String, java.util.List<java.lang.String>> r6 = r1.f3707d
                long r11 = r1.f3705b
                F3.n r4 = r0.f23437b
                r9 = r20
                r3.<init>(r4, r5, r6, r7, r9, r11)
                r5 = r3
                goto L12
            L2c:
                M3.b r1 = r1.f12009y
                R3.z$a r4 = r1.f11990f
                int r6 = r0.f23438c
                r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r7 = -1
                r8 = 0
                r9 = 0
                r10 = 0
                r15 = r22
                r4.e(r5, r6, r7, r8, r9, r10, r11, r13, r15)
                return
        }

        @Override // V3.j.a
        public final void f(V3.j.d r17, long r18, long r20) {
                r16 = this;
                r0 = r16
                r1 = r17
                V3.k r1 = (V3.k) r1
                T r2 = r1.f23441f
                M3.g r2 = (M3.g) r2
                R3.q r4 = new R3.q
                r3 = r4
                F3.n r4 = r1.f23437b
                F3.A r1 = r1.f23439d
                android.net.Uri r5 = r1.f3706c
                java.util.Map<java.lang.String, java.util.List<java.lang.String>> r6 = r1.f3707d
                long r11 = r1.f3705b
                r7 = r18
                r9 = r20
                r3.<init>(r4, r5, r6, r7, r9, r11)
                boolean r1 = r2 instanceof M3.d
                if (r1 == 0) goto L40
                M3.d r2 = (M3.d) r2
                r0.g(r2, r3)
                M3.b r1 = r0.f12009y
                R3.z$a r1 = r1.f11990f
                r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r5 = 4
                r6 = -1
                r7 = 0
                r8 = 0
                r9 = 0
                r4 = r3
                r3 = r1
                r3.c(r4, r5, r6, r7, r8, r9, r10, r12)
                goto L61
            L40:
                java.lang.String r1 = "Loaded playlist has unexpected type."
                z3.B r14 = p509z3.B.b(r1)
                r0.l = r14
                M3.b r1 = r0.f12009y
                R3.z$a r1 = r1.f11990f
                r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r5 = 4
                r6 = -1
                r7 = 0
                r8 = 0
                r9 = 0
                r15 = 1
                r4 = r3
                r3 = r1
                r3.d(r4, r5, r6, r7, r8, r9, r10, r12, r14, r15)
            L61:
                M3.b r0 = r0.f12009y
                V3.h r0 = r0.f11987c
                r0.getClass()
                return
        }

        public final void g(M3.d r71, R3.C1867q r72) {
                r70 = this;
                r0 = r70
                r1 = r71
                M3.d r2 = r0.f12002e
                long r3 = android.os.SystemClock.elapsedRealtime()
                r0.f12003f = r3
                M3.b r5 = r0.f12009y
                r5.getClass()
                if (r2 == 0) goto Laa
                long r10 = r1.f12022k
                long r12 = r2.f12022k
                int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                if (r10 <= 0) goto L1d
                goto Lad
            L1d:
                boolean r11 = r2.f12025o
                Uf.E r12 = r2.f12029s
                Uf.E r13 = r2.f12028r
                boolean r14 = r1.f12025o
                if (r10 >= 0) goto L28
                goto L4c
            L28:
                Uf.E r10 = r1.f12028r
                int r10 = r10.size()
                int r15 = r13.size()
                int r10 = r10 - r15
                if (r10 == 0) goto L39
                if (r10 <= 0) goto L4c
                goto Lad
            L39:
                Uf.E r10 = r1.f12029s
                int r10 = r10.size()
                int r15 = r12.size()
                if (r10 > r15) goto Lad
                if (r10 != r15) goto L4c
                if (r14 == 0) goto L4c
                if (r11 != 0) goto L4c
                goto Lad
            L4c:
                if (r14 == 0) goto L50
                if (r11 == 0) goto L53
            L50:
                r12 = r2
                goto L18c
            L53:
                r35 = r12
                M3.d r12 = new M3.d
                Uf.E<z3.n> r10 = r2.f12033x
                M3.d$e r11 = r2.f12034y
                r34 = r13
                int r13 = r2.f12015d
                java.lang.String r14 = r2.f12128a
                java.util.List<java.lang.String> r15 = r2.f12129b
                long r8 = r2.f12016e
                boolean r6 = r2.f12018g
                r16 = r8
                long r7 = r2.f12019h
                boolean r9 = r2.f12020i
                r18 = r6
                int r6 = r2.f12021j
                r22 = r6
                r19 = r7
                long r6 = r2.f12022k
                int r8 = r2.l
                r23 = r6
                long r6 = r2.f12023m
                r26 = r6
                long r6 = r2.f12024n
                r28 = r6
                boolean r6 = r2.f12130c
                r31 = 1
                boolean r7 = r2.f12026p
                r30 = r6
                z3.p r6 = r2.f12027q
                r33 = r6
                M3.d$g r6 = r2.f12032v
                r36 = r6
                Uf.G r6 = r2.f12030t
                r37 = r6
                Uf.E<M3.d$b> r6 = r2.w
                r38 = r6
                r32 = r7
                r25 = r8
                r21 = r9
                r39 = r10
                r40 = r11
                r12.<init>(r13, r14, r15, r16, r18, r19, r21, r22, r23, r25, r26, r28, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40)
                goto L18c
            Laa:
                r1.getClass()
            Lad:
                boolean r6 = r1.f12026p
                long r7 = r1.f12022k
                if (r6 == 0) goto Lba
                long r9 = r1.f12019h
            Lb5:
                r16 = r7
            Lb7:
                r48 = r9
                goto Lf5
            Lba:
                M3.d r6 = r5.f11982Q
                if (r6 == 0) goto Lc1
                long r9 = r6.f12019h
                goto Lc3
            Lc1:
                r9 = 0
            Lc3:
                if (r2 != 0) goto Lc6
                goto Lb5
            Lc6:
                Uf.E r6 = r2.f12028r
                int r11 = r6.size()
                long r12 = r2.f12022k
                long r14 = r7 - r12
                int r14 = (int) r14
                int r15 = r6.size()
                if (r14 >= r15) goto Lde
                java.lang.Object r6 = r6.get(r14)
                M3.d$e r6 = (M3.d.e) r6
                goto Ldf
            Lde:
                r6 = 0
            Ldf:
                long r14 = r2.f12019h
                if (r6 == 0) goto Le7
                long r9 = r6.f12088e
                long r9 = r9 + r14
                goto Lb5
            Le7:
                r16 = r7
                long r6 = (long) r11
                long r11 = r16 - r12
                int r6 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
                if (r6 != 0) goto Lb7
                long r6 = r2.f12031u
                long r9 = r14 + r6
                goto Lb7
            Lf5:
                boolean r6 = r1.f12020i
                Uf.E r7 = r1.f12028r
                if (r6 == 0) goto L101
                int r6 = r1.f12021j
                r51 = r6
                r8 = 0
                goto L135
            L101:
                M3.d r6 = r5.f11982Q
                if (r6 == 0) goto L108
                int r6 = r6.f12021j
                goto L109
            L108:
                r6 = 0
            L109:
                if (r2 != 0) goto L10d
            L10b:
                r8 = 0
                goto L133
            L10d:
                long r8 = r2.f12022k
                long r8 = r16 - r8
                int r8 = (int) r8
                Uf.E r9 = r2.f12028r
                int r10 = r9.size()
                if (r8 >= r10) goto L121
                java.lang.Object r8 = r9.get(r8)
                M3.d$e r8 = (M3.d.e) r8
                goto L122
            L121:
                r8 = 0
            L122:
                if (r8 == 0) goto L10b
                int r6 = r2.f12021j
                int r8 = r8.f12087d
                int r6 = r6 + r8
                r8 = 0
                java.lang.Object r9 = r7.get(r8)
                M3.d$e r9 = (M3.d.e) r9
                int r9 = r9.f12087d
                int r6 = r6 - r9
            L133:
                r51 = r6
            L135:
                M3.d r41 = new M3.d
                Uf.E<z3.n> r6 = r1.f12033x
                M3.d$e r9 = r1.f12034y
                int r10 = r1.f12015d
                java.lang.String r11 = r1.f12128a
                java.util.List<java.lang.String> r12 = r1.f12129b
                long r13 = r1.f12016e
                boolean r15 = r1.f12018g
                r50 = 1
                r69 = r9
                long r8 = r1.f12022k
                r68 = r6
                int r6 = r1.l
                r54 = r6
                r63 = r7
                long r6 = r1.f12023m
                r55 = r6
                long r6 = r1.f12024n
                r57 = r6
                boolean r6 = r1.f12130c
                boolean r7 = r1.f12025o
                r59 = r6
                boolean r6 = r1.f12026p
                r61 = r6
                z3.p r6 = r1.f12027q
                r62 = r6
                Uf.E r6 = r1.f12029s
                r64 = r6
                M3.d$g r6 = r1.f12032v
                r65 = r6
                Uf.G r6 = r1.f12030t
                r66 = r6
                Uf.E<M3.d$b> r6 = r1.w
                r67 = r6
                r60 = r7
                r52 = r8
                r42 = r10
                r43 = r11
                r44 = r12
                r45 = r13
                r47 = r15
                r41.<init>(r42, r43, r44, r45, r47, r48, r50, r51, r52, r54, r55, r57, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69)
                r12 = r41
            L18c:
                r0.f12002e = r12
                android.net.Uri r6 = r0.f11998a
                java.util.concurrent.CopyOnWriteArrayList<M3.j> r7 = r5.f11989e
                r8 = 1
                boolean r9 = r12.f12025o
                if (r12 == r2) goto L1cb
                r10 = 0
                r0.l = r10
                r0.f12004g = r3
                android.net.Uri r1 = r5.f11981M
                boolean r1 = r6.equals(r1)
                if (r1 == 0) goto L1b7
                M3.d r1 = r5.f11982Q
                if (r1 != 0) goto L1b0
                r1 = r9 ^ 1
                r5.f11983T = r1
                long r8 = r12.f12019h
                r5.f11984U = r8
            L1b0:
                r5.f11982Q = r12
                androidx.media3.exoplayer.hls.HlsMediaSource r1 = r5.f11993j
                r1.v(r12)
            L1b7:
                java.util.Iterator r1 = r7.iterator()
            L1bb:
                boolean r7 = r1.hasNext()
                if (r7 == 0) goto L220
                java.lang.Object r7 = r1.next()
                M3.j r7 = (M3.j) r7
                r7.onPlaylistChanged()
                goto L1bb
            L1cb:
                r10 = 0
                if (r9 != 0) goto L220
                Uf.E r9 = r1.f12028r
                int r9 = r9.size()
                long r11 = (long) r9
                long r13 = r1.f12022k
                long r13 = r13 + r11
                M3.d r1 = r0.f12002e
                long r11 = r1.f12022k
                int r9 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
                if (r9 >= 0) goto L1e7
                M3.k r1 = new M3.k
                r1.<init>()
                r9 = r8
                goto L203
            L1e7:
                long r11 = r0.f12004g
                long r11 = r3 - r11
                double r11 = (double) r11
                long r13 = r1.f12023m
                long r13 = C3.d0.e0(r13)
                double r13 = (double) r13
                r15 = 4615063718147915776(0x400c000000000000, double:3.5)
                double r13 = r13 * r15
                int r1 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                if (r1 <= 0) goto L201
                M3.l r1 = new M3.l
                r1.<init>()
            L1ff:
                r9 = 0
                goto L203
            L201:
                r1 = r10
                goto L1ff
            L203:
                if (r1 == 0) goto L220
                r0.l = r1
                V3.i$c r10 = new V3.i$c
                r10.<init>(r8, r1)
                java.util.Iterator r1 = r7.iterator()
            L210:
                boolean r7 = r1.hasNext()
                if (r7 == 0) goto L220
                java.lang.Object r7 = r1.next()
                M3.j r7 = (M3.j) r7
                r7.b(r6, r10, r9)
                goto L210
            L220:
                M3.d r1 = r0.f12002e
                M3.d$g r7 = r1.f12032v
                boolean r7 = r7.f12098e
                long r8 = r1.f12023m
                r10 = 2
                if (r7 != 0) goto L231
                if (r1 == r2) goto L22f
                goto L245
            L22f:
                long r8 = r8 / r10
                goto L245
            L231:
                if (r1 != r2) goto L243
                r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                long r1 = r1.f12024n
                int r7 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
                if (r7 == 0) goto L241
                long r1 = r1 / r10
                r8 = r1
                goto L245
            L241:
                long r8 = r8 / r10
                goto L245
            L243:
                r8 = 0
            L245:
                long r1 = C3.d0.e0(r8)
                long r1 = r1 + r3
                r3 = r72
                long r3 = r3.f16797e
                long r1 = r1 - r3
                r0.f12005h = r1
                M3.d r1 = r0.f12002e
                boolean r1 = r1.f12025o
                if (r1 != 0) goto L26a
                android.net.Uri r1 = r5.f11981M
                boolean r1 = r6.equals(r1)
                if (r1 != 0) goto L263
                boolean r1 = r0.f12008x
                if (r1 == 0) goto L26a
            L263:
                android.net.Uri r1 = r0.a()
                r0.d(r1)
            L26a:
                return
        }

        @Override // V3.j.a
        public final V3.j.b j(V3.j.d r23, long r24, long r26, java.io.IOException r28, int r29) {
                r22 = this;
                r0 = r22
                r11 = r28
                r1 = 1
                r2 = r23
                V3.k r2 = (V3.k) r2
                R3.q r12 = new R3.q
                long r3 = r2.f23436a
                F3.A r3 = r2.f23439d
                android.net.Uri r14 = r3.f3706c
                java.util.Map<java.lang.String, java.util.List<java.lang.String>> r15 = r3.f3707d
                long r3 = r3.f3705b
                F3.n r13 = r2.f23437b
                r16 = r24
                r18 = r26
                r20 = r3
                r12.<init>(r13, r14, r15, r16, r18, r20)
                java.lang.String r3 = "_HLS_msn"
                java.lang.String r3 = r14.getQueryParameter(r3)
                r4 = 0
                r5 = r12
                r12 = 1
                if (r3 == 0) goto L2d
                r3 = r12
                goto L2e
            L2d:
                r3 = r4
            L2e:
                boolean r6 = r11 instanceof M3.h.a
                V3.j$b r13 = V3.j.f23418e
                android.net.Uri r7 = r0.f11998a
                M3.b r8 = r0.f12009y
                int r2 = r2.f23438c
                if (r3 != 0) goto L3c
                if (r6 == 0) goto L56
            L3c:
                boolean r3 = r11 instanceof F3.w
                if (r3 == 0) goto L46
                r3 = r11
                F3.w r3 = (F3.w) r3
                int r3 = r3.f3811c
                goto L49
            L46:
                r3 = 2147483647(0x7fffffff, float:NaN)
            L49:
                if (r6 != 0) goto L53
                r6 = 400(0x190, float:5.6E-43)
                if (r3 == r6) goto L53
                r6 = 503(0x1f7, float:7.05E-43)
                if (r3 != r6) goto L56
            L53:
                r1 = r5
                goto Lb8
            L56:
                V3.i$c r0 = new V3.i$c
                r3 = r29
                r0.<init>(r3, r11)
                java.util.concurrent.CopyOnWriteArrayList<M3.j> r3 = r8.f11989e
                java.util.Iterator r3 = r3.iterator()
                r6 = r4
            L64:
                boolean r9 = r3.hasNext()
                if (r9 == 0) goto L77
                java.lang.Object r9 = r3.next()
                M3.j r9 = (M3.j) r9
                boolean r9 = r9.b(r7, r0, r4)
                r9 = r9 ^ r1
                r6 = r6 | r9
                goto L64
            L77:
                V3.h r14 = r8.f11987c
                if (r6 == 0) goto L92
                long r6 = r14.a(r0)
                r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r0 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
                if (r0 == 0) goto L8f
                V3.j$b r0 = new V3.j$b
                r0.<init>(r4, r6)
            L8d:
                r13 = r0
                goto L92
            L8f:
                V3.j$b r0 = V3.j.f23419f
                goto L8d
            L92:
                int r0 = r13.f23423a
                if (r0 == 0) goto L9b
                if (r0 != r1) goto L99
                goto L9b
            L99:
                r15 = r4
                goto L9c
            L9b:
                r15 = r1
            L9c:
                r12 = r15 ^ 1
                R3.z$a r0 = r8.f11990f
                r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r3 = -1
                r4 = 0
                r1 = r5
                r5 = 0
                r6 = 0
                r0.d(r1, r2, r3, r4, r5, r6, r7, r9, r11, r12)
                if (r15 != 0) goto Lb7
                r14.getClass()
            Lb7:
                return r13
            Lb8:
                long r3 = android.os.SystemClock.elapsedRealtime()
                r0.f12005h = r3
                r0.d(r7)
                R3.z$a r0 = r8.f11990f
                int r3 = C3.d0.f1720a
                r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r3 = -1
                r4 = 0
                r5 = 0
                r6 = 0
                r11 = r28
                r0.d(r1, r2, r3, r4, r5, r6, r7, r9, r11, r12)
                return r13
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final M3.m f12010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.HashMap f12011b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ M3.b f12012c;

        public c(M3.b r6, M3.m r7) {
                r5 = this;
                r5.<init>()
                r5.f12012c = r6
                r5.f12010a = r7
                java.util.HashMap r6 = new java.util.HashMap
                r6.<init>()
                java.util.HashMap<java.lang.String, android.net.Uri> r0 = r7.f12219b
                java.util.Set r0 = r0.keySet()
                Uf.L r0 = Uf.L.y(r0)
                Uf.z0 r0 = r0.r()
            L1a:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L3c
                java.lang.Object r1 = r0.next()
                java.lang.String r1 = (java.lang.String) r1
                java.util.HashMap<java.lang.String, android.net.Uri> r2 = r7.f12219b
                java.lang.Object r2 = r2.get(r1)
                android.net.Uri r2 = (android.net.Uri) r2
                r2.getClass()
                M3.b$b r3 = new M3.b$b
                M3.b r4 = r5.f12012c
                r3.<init>(r4, r2, r1)
                r6.put(r2, r3)
                goto L1a
            L3c:
                r5.f12011b = r6
                return
        }

        public static M3.d a(M3.b.c r1, android.net.Uri r2) {
                java.util.HashMap r1 = r1.f12011b
                boolean r0 = r1.containsKey(r2)
                F3.m.y(r0)
                java.lang.Object r1 = r1.get(r2)
                M3.b$b r1 = (M3.b.C0112b) r1
                r1.getClass()
                M3.d r1 = r1.f12002e
                return r1
        }

        public static void b(M3.b.c r1, android.net.Uri r2, boolean r3) {
                java.util.HashMap r1 = r1.f12011b
                boolean r0 = r1.containsKey(r2)
                F3.m.y(r0)
                java.lang.Object r1 = r1.get(r2)
                M3.b$b r1 = (M3.b.C0112b) r1
                r1.getClass()
                if (r3 == 0) goto L19
                android.net.Uri r2 = r1.a()
                goto L1b
            L19:
                android.net.Uri r2 = r1.f11998a
            L1b:
                r1.d(r2)
                return
        }

        public static boolean c(M3.b.c r10, android.net.Uri r11, long r12) {
                java.util.HashMap r0 = r10.f12011b
                boolean r1 = r0.containsKey(r11)
                F3.m.y(r1)
                java.lang.Object r1 = r0.get(r11)
                M3.b$b r1 = (M3.b.C0112b) r1
                r1.getClass()
                long r2 = android.os.SystemClock.elapsedRealtime()
                long r2 = r2 + r12
                r1.f12006j = r2
                long r12 = android.os.SystemClock.elapsedRealtime()
                java.util.Collection r1 = r0.values()
                java.util.Iterator r1 = r1.iterator()
            L25:
                boolean r2 = r1.hasNext()
                r3 = 1
                r4 = 0
                M3.b r5 = r10.f12012c
                if (r2 == 0) goto L75
                java.lang.Object r2 = r1.next()
                M3.b$b r2 = (M3.b.C0112b) r2
                java.lang.String r6 = r2.f11999b
                M3.m r7 = r10.f12010a
                java.lang.String r8 = r7.f12221d
                boolean r6 = r6.equals(r8)
                if (r6 != 0) goto L25
                long r8 = r2.f12006j
                int r6 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
                if (r6 <= 0) goto L25
                android.net.Uri r10 = r7.c()
                java.util.HashMap<java.lang.String, android.net.Uri> r11 = r7.f12219b
                java.lang.String r12 = r2.f11999b
                boolean r11 = r11.containsKey(r12)
                F3.m.y(r11)
                r7.f12221d = r12
                android.net.Uri r11 = r5.f11981M
                boolean r11 = r10.equals(r11)
                if (r11 == 0) goto L65
                android.net.Uri r11 = r2.f11998a
                r5.o(r11)
            L65:
                java.lang.Object r10 = r0.get(r10)
                M3.b$b r10 = (M3.b.C0112b) r10
                r10.getClass()
                boolean r11 = r10.f12008x
                r2.f12008x = r11
                r10.f12008x = r4
                return r3
            L75:
                android.net.Uri r10 = r5.f11981M
                if (r10 == 0) goto L7f
                boolean r10 = r11.equals(r10)
                if (r10 == 0) goto Ld9
            L7f:
                Uf.E<M3.m> r10 = r5.f11995x
                long r11 = android.os.SystemClock.elapsedRealtime()
                r13 = 0
                r0 = r13
            L87:
                int r1 = r10.size()
                if (r0 >= r1) goto Ld7
                java.lang.Object r1 = r10.get(r0)
                M3.m r1 = (M3.m) r1
                android.net.Uri r1 = r1.c()
                java.util.HashMap<android.net.Uri, M3.b$c> r2 = r5.f11988d
                java.lang.Object r2 = r2.get(r1)
                M3.b$c r2 = (M3.b.c) r2
                r2.getClass()
                java.util.HashMap r2 = r2.f12011b
                boolean r6 = r2.containsKey(r1)
                F3.m.y(r6)
                java.lang.Object r6 = r2.get(r1)
                M3.b$b r6 = (M3.b.C0112b) r6
                r6.getClass()
                long r6 = r6.f12006j
                int r6 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
                if (r6 > 0) goto Lbd
                int r0 = r0 + 1
                goto L87
            Lbd:
                r5.f11981M = r1
                android.net.Uri r10 = r5.k(r1)
                boolean r11 = r2.containsKey(r1)
                F3.m.y(r11)
                java.lang.Object r11 = r2.get(r1)
                M3.b$b r11 = (M3.b.C0112b) r11
                r11.getClass()
                r11.d(r10)
                r13 = 1
            Ld7:
                if (r13 == 0) goto Lda
            Ld9:
                return r3
            Lda:
                return r4
        }
    }

    static {
            F9.g r0 = new F9.g
            r1 = 8
            r0.<init>(r1)
            M3.b.f11978V = r0
            return
    }

    public b(L3.c r1, V3.h r2, M3.i r3) {
            r0 = this;
            r0.<init>()
            r0.f11985a = r1
            r0.f11986b = r3
            r0.f11987c = r2
            java.util.concurrent.CopyOnWriteArrayList r1 = new java.util.concurrent.CopyOnWriteArrayList
            r1.<init>()
            r0.f11989e = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f11988d = r1
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.f11984U = r1
            return
    }

    public final void a(java.util.List<M3.m> r6) {
            r5 = this;
            r0 = 0
        L1:
            int r1 = r6.size()
            if (r0 >= r1) goto L35
            java.lang.Object r1 = r6.get(r0)
            M3.m r1 = (M3.m) r1
            M3.b$c r2 = new M3.b$c
            r2.<init>(r5, r1)
            java.util.HashMap<java.lang.String, android.net.Uri> r1 = r1.f12219b
            java.util.Collection r1 = r1.values()
            Uf.L r1 = Uf.L.y(r1)
            Uf.z0 r1 = r1.r()
        L20:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L32
            java.lang.Object r3 = r1.next()
            android.net.Uri r3 = (android.net.Uri) r3
            java.util.HashMap<android.net.Uri, M3.b$c> r4 = r5.f11988d
            r4.put(r3, r2)
            goto L20
        L32:
            int r0 = r0 + 1
            goto L1
        L35:
            return
    }

    public final void b(android.net.Uri r2) {
            r1 = this;
            java.util.HashMap<android.net.Uri, M3.b$c> r1 = r1.f11988d
            java.lang.Object r1 = r1.get(r2)
            M3.b$c r1 = (M3.b.c) r1
            if (r1 == 0) goto L1f
            java.util.HashMap r1 = r1.f12011b
            boolean r0 = r1.containsKey(r2)
            F3.m.y(r0)
            java.lang.Object r1 = r1.get(r2)
            M3.b$b r1 = (M3.b.C0112b) r1
            r1.getClass()
            r2 = 0
            r1.f12008x = r2
        L1f:
            return
    }

    @Override // V3.j.a
    public final void c(V3.j.d r12, long r13, long r15, boolean r17) {
            r11 = this;
            V3.k r12 = (V3.k) r12
            R3.q r0 = new R3.q
            long r1 = r12.f23436a
            F3.A r1 = r12.f23439d
            android.net.Uri r2 = r1.f3706c
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r3 = r1.f3707d
            long r8 = r1.f3705b
            F3.n r1 = r12.f23437b
            r4 = r13
            r6 = r15
            r0.<init>(r1, r2, r3, r4, r6, r8)
            V3.h r12 = r11.f11987c
            r12.getClass()
            R3.z$a r11 = r11.f11990f
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2 = 4
            r3 = -1
            r4 = 0
            r5 = 0
            r6 = 0
            r1 = r0
            r0 = r11
            r0.b(r1, r2, r3, r4, r5, r6, r7, r9)
            return
    }

    public final boolean d(android.net.Uri r1, long r2) {
            r0 = this;
            java.util.HashMap<android.net.Uri, M3.b$c> r0 = r0.f11988d
            java.lang.Object r0 = r0.get(r1)
            M3.b$c r0 = (M3.b.c) r0
            if (r0 == 0) goto Lf
            boolean r0 = M3.b.c.c(r0, r1, r2)
            return r0
        Lf:
            r0 = 0
            return r0
    }

    @Override // V3.j.a
    public final void e(V3.j.d r17, long r18, long r20, int r22) {
            r16 = this;
            r0 = r17
            V3.k r0 = (V3.k) r0
            if (r22 != 0) goto L15
            R3.q r1 = new R3.q
            long r2 = r0.f23436a
            F3.n r2 = r0.f23437b
            r7 = r18
            r1.<init>(r2, r7)
            r5 = r1
        L12:
            r1 = r16
            goto L2c
        L15:
            r7 = r18
            R3.q r3 = new R3.q
            long r1 = r0.f23436a
            F3.A r1 = r0.f23439d
            android.net.Uri r5 = r1.f3706c
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r6 = r1.f3707d
            long r11 = r1.f3705b
            F3.n r4 = r0.f23437b
            r9 = r20
            r3.<init>(r4, r5, r6, r7, r9, r11)
            r5 = r3
            goto L12
        L2c:
            R3.z$a r4 = r1.f11990f
            int r6 = r0.f23438c
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = -1
            r8 = 0
            r9 = 0
            r10 = 0
            r15 = r22
            r4.e(r5, r6, r7, r8, r9, r10, r11, r13, r15)
            return
    }

    @Override // V3.j.a
    public final void f(V3.j.d r18, long r19, long r21) {
            r17 = this;
            r1 = r17
            r0 = r18
            V3.k r0 = (V3.k) r0
            T r2 = r0.f23441f
            M3.g r2 = (M3.g) r2
            boolean r3 = r2 instanceof M3.d
            if (r3 == 0) goto L47
            java.lang.String r4 = r2.f12128a
            M3.f r5 = M3.f.f12099p
            android.net.Uri r7 = android.net.Uri.parse(r4)
            z3.r$a r4 = new z3.r$a
            r4.<init>()
            java.lang.String r5 = "0"
            r4.f86947a = r5
            java.lang.String r5 = "application/x-mpegURL"
            java.lang.String r5 = p509z3.A.n(r5)
            r4.f86958m = r5
            z3.r r8 = new z3.r
            r8.<init>(r4)
            M3.f$c r6 = new M3.f$c
            r14 = 0
            r15 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15)
            java.util.List r4 = java.util.Collections.singletonList(r6)
            M3.f r5 = new M3.f
            java.util.List r6 = java.util.Collections.EMPTY_LIST
            java.util.Map r6 = java.util.Collections.EMPTY_MAP
            r6 = 0
            r5.<init>(r4, r6)
            goto L4a
        L47:
            r5 = r2
            M3.f r5 = (M3.f) r5
        L4a:
            r1.f11994k = r5
            java.util.List<M3.f$c> r4 = r5.f12101e     // Catch: p509z3.B -> L117
            Uf.E r4 = M3.m.b(r4)     // Catch: p509z3.B -> L117
            r1.f11995x = r4     // Catch: p509z3.B -> L117
            java.util.List<M3.f$a> r4 = r5.f12102f     // Catch: p509z3.B -> L117
            Uf.E r4 = M3.m.a(r4)     // Catch: p509z3.B -> L117
            r1.f11996y = r4     // Catch: p509z3.B -> L117
            java.util.List<M3.f$a> r4 = r5.f12103g     // Catch: p509z3.B -> L117
            Uf.E r4 = M3.m.a(r4)     // Catch: p509z3.B -> L117
            r1.f11979H = r4     // Catch: p509z3.B -> L117
            java.util.List<M3.f$a> r4 = r5.f12104h     // Catch: p509z3.B -> L117
            Uf.E r4 = M3.m.a(r4)     // Catch: p509z3.B -> L117
            r1.f11980L = r4     // Catch: p509z3.B -> L117
            Uf.E<M3.m> r4 = r1.f11995x
            r5 = 0
            java.lang.Object r4 = r4.get(r5)
            M3.m r4 = (M3.m) r4
            r6 = r5
        L76:
            Uf.E<M3.m> r7 = r1.f11995x
            int r7 = r7.size()
            if (r6 >= r7) goto L95
            Uf.E<M3.m> r7 = r1.f11995x
            java.lang.Object r7 = r7.get(r6)
            M3.m r7 = (M3.m) r7
            M3.m$a r8 = r7.f12218a
            z3.r r8 = r8.f12222a
            int r8 = r8.f86907f
            r8 = r8 & 16384(0x4000, float:2.2959E-41)
            if (r8 != 0) goto L92
            r4 = r7
            goto L95
        L92:
            int r6 = r6 + 1
            goto L76
        L95:
            android.net.Uri r4 = r4.c()
            r1.f11981M = r4
            java.util.concurrent.CopyOnWriteArrayList<M3.j> r4 = r1.f11989e
            M3.b$a r6 = new M3.b$a
            r6.<init>(r1)
            r4.add(r6)
            Uf.E<M3.m> r4 = r1.f11995x
            r1.a(r4)
            Uf.E<M3.m> r4 = r1.f11996y
            r1.a(r4)
            Uf.E<M3.m> r4 = r1.f11979H
            r1.a(r4)
            Uf.E<M3.m> r4 = r1.f11980L
            r1.a(r4)
            R3.q r6 = new R3.q
            F3.n r7 = r0.f23437b
            F3.A r4 = r0.f23439d
            android.net.Uri r8 = r4.f3706c
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r9 = r4.f3707d
            long r14 = r4.f3705b
            r10 = r19
            r12 = r21
            r6.<init>(r7, r8, r9, r10, r12, r14)
            java.util.HashMap<android.net.Uri, M3.b$c> r4 = r1.f11988d
            android.net.Uri r7 = r1.f11981M
            java.lang.Object r4 = r4.get(r7)
            M3.b$c r4 = (M3.b.c) r4
            r4.getClass()
            if (r3 == 0) goto Lf7
            F3.A r0 = r0.f23439d
            android.net.Uri r0 = r0.f3706c
            M3.d r2 = (M3.d) r2
            java.util.HashMap r3 = r4.f12011b
            boolean r4 = r3.containsKey(r0)
            F3.m.y(r4)
            java.lang.Object r0 = r3.get(r0)
            M3.b$b r0 = (M3.b.C0112b) r0
            r0.getClass()
            r0.g(r2, r6)
            goto Lfc
        Lf7:
            android.net.Uri r0 = r1.f11981M
            M3.b.c.b(r4, r0, r5)
        Lfc:
            V3.h r0 = r1.f11987c
            r0.getClass()
            r7 = r6
            R3.z$a r6 = r1.f11990f
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r15 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8 = 4
            r9 = -1
            r10 = 0
            r11 = 0
            r12 = 0
            r6.c(r7, r8, r9, r10, r11, r12, r13, r15)
            return
        L117:
            r0 = move-exception
            r1.l = r0
            return
    }

    public final M3.d g(android.net.Uri r3, boolean r4) {
            r2 = this;
            java.util.HashMap<android.net.Uri, M3.b$c> r0 = r2.f11988d
            java.lang.Object r1 = r0.get(r3)
            M3.b$c r1 = (M3.b.c) r1
            if (r1 != 0) goto Lc
            r2 = 0
            return r2
        Lc:
            M3.d r1 = M3.b.c.a(r1, r3)
            if (r1 == 0) goto L57
            if (r4 == 0) goto L57
            r2.o(r3)
            java.lang.Object r2 = r0.get(r3)
            M3.b$c r2 = (M3.b.c) r2
            r2.getClass()
            java.util.HashMap r4 = r2.f12011b
            boolean r0 = r4.containsKey(r3)
            F3.m.y(r0)
            java.lang.Object r0 = r4.get(r3)
            M3.b$b r0 = (M3.b.C0112b) r0
            r0.getClass()
            boolean r0 = r0.f12008x
            if (r0 == 0) goto L37
            goto L57
        L37:
            boolean r0 = r4.containsKey(r3)
            F3.m.y(r0)
            java.lang.Object r4 = r4.get(r3)
            M3.b$b r4 = (M3.b.C0112b) r4
            r4.getClass()
            r0 = 1
            r4.f12008x = r0
            M3.d r4 = M3.b.c.a(r2, r3)
            if (r4 == 0) goto L57
            boolean r4 = r4.f12025o
            if (r4 != 0) goto L57
            M3.b.c.b(r2, r3, r0)
        L57:
            return r1
    }

    public final M3.m h(android.net.Uri r1) {
            r0 = this;
            java.util.HashMap<android.net.Uri, M3.b$c> r0 = r0.f11988d
            java.lang.Object r0 = r0.get(r1)
            M3.b$c r0 = (M3.b.c) r0
            if (r0 == 0) goto Ld
            M3.m r0 = r0.f12010a
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final Uf.E i(int r2) {
            r1 = this;
            if (r2 == 0) goto L16
            r0 = 1
            if (r2 == r0) goto L13
            r0 = 2
            if (r2 == r0) goto L10
            r0 = 3
            if (r2 == r0) goto Ld
            r1 = 0
            return r1
        Ld:
            Uf.E<M3.m> r1 = r1.f11980L
            return r1
        L10:
            Uf.E<M3.m> r1 = r1.f11979H
            return r1
        L13:
            Uf.E<M3.m> r1 = r1.f11996y
            return r1
        L16:
            Uf.E<M3.m> r1 = r1.f11995x
            return r1
    }

    @Override // V3.j.a
    public final V3.j.b j(V3.j.d r19, long r20, long r22, java.io.IOException r24, int r25) {
            r18 = this;
            r0 = r18
            r1 = r19
            V3.k r1 = (V3.k) r1
            R3.q r2 = new R3.q
            long r3 = r1.f23436a
            F3.A r3 = r1.f23439d
            android.net.Uri r4 = r3.f3706c
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r5 = r3.f3707d
            long r10 = r3.f3705b
            F3.n r3 = r1.f23437b
            r6 = r20
            r8 = r22
            r2.<init>(r3, r4, r5, r6, r8, r10)
            V3.h r3 = r0.f11987c
            r3.getClass()
            r3 = r24
        L22:
            r4 = 1
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r3 == 0) goto L4f
            boolean r7 = r3 instanceof p509z3.B
            if (r7 != 0) goto L4d
            boolean r7 = r3 instanceof java.io.FileNotFoundException
            if (r7 != 0) goto L4d
            boolean r7 = r3 instanceof F3.t
            if (r7 != 0) goto L4d
            boolean r7 = r3 instanceof V3.j.g
            if (r7 != 0) goto L4d
            boolean r7 = r3 instanceof F3.k
            if (r7 == 0) goto L48
            r7 = r3
            F3.k r7 = (F3.k) r7
            int r7 = r7.f3751a
            r8 = 2008(0x7d8, float:2.814E-42)
            if (r7 != r8) goto L48
            goto L4d
        L48:
            java.lang.Throwable r3 = r3.getCause()
            goto L22
        L4d:
            r7 = r5
            goto L5a
        L4f:
            int r3 = r25 + (-1)
            int r3 = r3 * 1000
            r7 = 5000(0x1388, float:7.006E-42)
            int r3 = java.lang.Math.min(r3, r7)
            long r7 = (long) r3
        L5a:
            int r3 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            r15 = 0
            if (r3 != 0) goto L61
            r14 = r4
            goto L62
        L61:
            r14 = r15
        L62:
            R3.z$a r0 = r0.f11990f
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = r1.f23438c
            r5 = -1
            r6 = 0
            r16 = r7
            r7 = 0
            r8 = 0
            r13 = r24
            r3 = r2
            r2 = r0
            r0 = r16
            r2.d(r3, r4, r5, r6, r7, r8, r9, r11, r13, r14)
            if (r14 == 0) goto L84
            V3.j$b r0 = V3.j.f23419f
            return r0
        L84:
            V3.j$b r2 = new V3.j$b
            r2.<init>(r15, r0)
            return r2
    }

    public final android.net.Uri k(android.net.Uri r3) {
            r2 = this;
            M3.d r2 = r2.f11982Q
            if (r2 == 0) goto L36
            M3.d$g r0 = r2.f12032v
            boolean r0 = r0.f12098e
            if (r0 == 0) goto L36
            Uf.G r2 = r2.f12030t
            java.lang.Object r2 = r2.get(r3)
            M3.d$d r2 = (M3.d.C0113d) r2
            if (r2 == 0) goto L36
            android.net.Uri$Builder r3 = r3.buildUpon()
            long r0 = r2.f12080b
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = "_HLS_msn"
            r3.appendQueryParameter(r1, r0)
            r0 = -1
            int r2 = r2.f12081c
            if (r2 == r0) goto L31
            java.lang.String r0 = "_HLS_part"
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r3.appendQueryParameter(r0, r2)
        L31:
            android.net.Uri r2 = r3.build()
            return r2
        L36:
            return r3
    }

    public final boolean l(M3.m r5, long r6) {
            r4 = this;
            java.util.HashMap<android.net.Uri, M3.b$c> r4 = r4.f11988d
            android.net.Uri r5 = r5.c()
            java.lang.Object r4 = r4.get(r5)
            M3.b$c r4 = (M3.b.c) r4
            r5 = 0
            if (r4 == 0) goto L33
            java.util.HashMap r4 = r4.f12011b
            java.util.Collection r4 = r4.values()
            java.util.Iterator r4 = r4.iterator()
            r0 = 1
            r1 = r0
        L1b:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L32
            java.lang.Object r2 = r4.next()
            M3.b$b r2 = (M3.b.C0112b) r2
            long r2 = r2.f12006j
            int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r2 > 0) goto L2f
            r2 = r0
            goto L30
        L2f:
            r2 = r5
        L30:
            r1 = r1 & r2
            goto L1b
        L32:
            return r1
        L33:
            return r5
    }

    public final boolean m(android.net.Uri r3, long r4) {
            r2 = this;
            java.util.HashMap<android.net.Uri, M3.b$c> r2 = r2.f11988d
            java.lang.Object r2 = r2.get(r3)
            M3.b$c r2 = (M3.b.c) r2
            r0 = 0
            if (r2 == 0) goto L25
            java.util.HashMap r2 = r2.f12011b
            boolean r1 = r2.containsKey(r3)
            F3.m.y(r1)
            java.lang.Object r2 = r2.get(r3)
            M3.b$b r2 = (M3.b.C0112b) r2
            r2.getClass()
            long r2 = r2.f12006j
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 > 0) goto L25
            r2 = 1
            return r2
        L25:
            return r0
    }

    public final boolean n(android.net.Uri r7) {
            r6 = this;
            java.util.HashMap<android.net.Uri, M3.b$c> r6 = r6.f11988d
            java.lang.Object r6 = r6.get(r7)
            M3.b$c r6 = (M3.b.c) r6
            if (r6 != 0) goto Lb
            goto L4a
        Lb:
            java.util.HashMap r6 = r6.f12011b
            boolean r0 = r6.containsKey(r7)
            F3.m.y(r0)
            java.lang.Object r6 = r6.get(r7)
            M3.b$b r6 = (M3.b.C0112b) r6
            r6.getClass()
            M3.d r7 = r6.f12002e
            if (r7 != 0) goto L22
            goto L4a
        L22:
            long r0 = android.os.SystemClock.elapsedRealtime()
            M3.d r7 = r6.f12002e
            long r2 = r7.f12031u
            long r2 = C3.d0.e0(r2)
            r4 = 30000(0x7530, double:1.4822E-319)
            long r2 = java.lang.Math.max(r4, r2)
            M3.d r7 = r6.f12002e
            boolean r4 = r7.f12025o
            r5 = 1
            if (r4 != 0) goto L4c
            r4 = 2
            int r7 = r7.f12015d
            if (r7 == r4) goto L4c
            if (r7 == r5) goto L4c
            long r6 = r6.f12003f
            long r6 = r6 + r2
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 <= 0) goto L4a
            goto L4c
        L4a:
            r6 = 0
            return r6
        L4c:
            return r5
    }

    public final void o(android.net.Uri r4) {
            r3 = this;
            android.net.Uri r0 = r3.f11981M
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L66
            M3.f r0 = r3.f11994k
            java.util.List<M3.f$c> r0 = r0.f12101e
            r1 = 0
        Ld:
            int r2 = r0.size()
            if (r1 >= r2) goto L66
            java.lang.Object r2 = r0.get(r1)
            M3.f$c r2 = (M3.f.c) r2
            android.net.Uri r2 = r2.f12119a
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L63
            M3.d r0 = r3.f11982Q
            if (r0 == 0) goto L2a
            boolean r0 = r0.f12025o
            if (r0 == 0) goto L2a
            goto L66
        L2a:
            r3.f11981M = r4
            java.util.HashMap<android.net.Uri, M3.b$c> r0 = r3.f11988d
            java.lang.Object r0 = r0.get(r4)
            M3.b$c r0 = (M3.b.c) r0
            r0.getClass()
            M3.d r1 = M3.b.c.a(r0, r4)
            if (r1 == 0) goto L49
            boolean r2 = r1.f12025o
            if (r2 == 0) goto L49
            r3.f11982Q = r1
            androidx.media3.exoplayer.hls.HlsMediaSource r3 = r3.f11993j
            r3.v(r1)
            return
        L49:
            android.net.Uri r3 = r3.k(r4)
            java.util.HashMap r0 = r0.f12011b
            boolean r1 = r0.containsKey(r4)
            F3.m.y(r1)
            java.lang.Object r4 = r0.get(r4)
            M3.b$b r4 = (M3.b.C0112b) r4
            r4.getClass()
            r4.d(r3)
            return
        L63:
            int r1 = r1 + 1
            goto Ld
        L66:
            return
    }

    public final void p(android.net.Uri r3) throws java.io.IOException {
            r2 = this;
            java.util.HashMap<android.net.Uri, M3.b$c> r2 = r2.f11988d
            java.lang.Object r2 = r2.get(r3)
            M3.b$c r2 = (M3.b.c) r2
            if (r2 == 0) goto L39
            java.util.HashMap r2 = r2.f12011b
            boolean r0 = r2.containsKey(r3)
            F3.m.y(r0)
            java.lang.Object r2 = r2.get(r3)
            M3.b$b r2 = (M3.b.C0112b) r2
            r2.getClass()
            V3.j r3 = r2.f12000c
            java.io.IOException r0 = r3.f23422c
            if (r0 != 0) goto L38
            V3.j$c<? extends V3.j$d> r3 = r3.f23421b
            if (r3 == 0) goto L32
            java.io.IOException r0 = r3.f23429e
            if (r0 == 0) goto L32
            int r1 = r3.f23430f
            int r3 = r3.f23425a
            if (r1 > r3) goto L31
            goto L32
        L31:
            throw r0
        L32:
            java.io.IOException r2 = r2.l
            if (r2 != 0) goto L37
            goto L39
        L37:
            throw r2
        L38:
            throw r0
        L39:
            return
    }

    public final void q(android.net.Uri r2) {
            r1 = this;
            java.util.HashMap<android.net.Uri, M3.b$c> r1 = r1.f11988d
            java.lang.Object r1 = r1.get(r2)
            M3.b$c r1 = (M3.b.c) r1
            if (r1 == 0) goto Le
            r0 = 1
            M3.b.c.b(r1, r2, r0)
        Le:
            return
    }
}
