package androidx.media3.exoplayer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface ExoPlayer extends p509z3.F {

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        default void b() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public static final int f31613D = 0;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public static final boolean f31614E = false;

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public boolean f31615A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public final java.lang.String f31616B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public final boolean f31617C;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f31618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C3.Q f31619b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final I3.C1292m f31620c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Tf.r<R3.InterfaceC1871v.a> f31621d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final I3.C1294o f31622e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final I3.C1295p f31623f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final I3.C1296q f31624g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final H4.a f31625h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final android.os.Looper f31626i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f31627j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final p509z3.C7043f f31628k;
        public final int l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f31629m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final I3.A0 f31630n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final I3.z0 f31631o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final long f31632p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final long f31633q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final long f31634r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final I3.C1286g f31635s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final long f31636t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final long f31637u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final int f31638v;
        public final int w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final int f31639x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final int f31640y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public final boolean f31641z;

        static {
                int r0 = C3.d0.f1720a
                java.lang.String r0 = android.os.Build.DEVICE
                java.lang.String r0 = Fi.i.l(r0)
                java.lang.String r1 = "emulator"
                boolean r1 = r0.contains(r1)
                if (r1 != 0) goto L2c
                java.lang.String r1 = "emu64a"
                boolean r1 = r0.contains(r1)
                if (r1 != 0) goto L2c
                java.lang.String r1 = "emu64x"
                boolean r1 = r0.contains(r1)
                if (r1 != 0) goto L2c
                java.lang.String r1 = "generic"
                boolean r0 = r0.contains(r1)
                if (r0 == 0) goto L29
                goto L2c
            L29:
                r0 = 10000(0x2710, float:1.4013E-41)
                goto L2e
            L2c:
                r0 = 30000(0x7530, float:4.2039E-41)
            L2e:
                androidx.media3.exoplayer.ExoPlayer.b.f31613D = r0
                r0 = 1
                androidx.media3.exoplayer.ExoPlayer.b.f31614E = r0
                return
        }

        public b(android.content.Context r8) {
                r7 = this;
                I3.m r0 = new I3.m
                r0.<init>(r8)
                I3.n r1 = new I3.n
                r1.<init>(r8)
                I3.o r2 = new I3.o
                r2.<init>(r8)
                I3.p r3 = new I3.p
                r3.<init>()
                I3.q r4 = new I3.q
                r4.<init>(r8)
                H4.a r5 = new H4.a
                r5.<init>()
                r7.<init>()
                r8.getClass()
                r7.f31618a = r8
                r7.f31620c = r0
                r7.f31621d = r1
                r7.f31622e = r2
                r7.f31623f = r3
                r7.f31624g = r4
                r7.f31625h = r5
                int r8 = C3.d0.f1720a
                android.os.Looper r8 = android.os.Looper.myLooper()
                if (r8 == 0) goto L3b
                goto L3f
            L3b:
                android.os.Looper r8 = android.os.Looper.getMainLooper()
            L3f:
                r7.f31626i = r8
                z3.f r8 = p509z3.C7043f.f86736i
                r7.f31628k = r8
                r8 = 1
                r7.l = r8
                r7.f31629m = r8
                I3.A0 r0 = I3.A0.f6966d
                r7.f31630n = r0
                r0 = 5000(0x1388, double:2.4703E-320)
                r7.f31632p = r0
                r0 = 15000(0x3a98, double:7.411E-320)
                r7.f31633q = r0
                r0 = 3000(0xbb8, double:1.482E-320)
                r7.f31634r = r0
                I3.z0 r0 = I3.z0.f7190b
                r7.f31631o = r0
                r0 = 20
                long r0 = C3.d0.N(r0)
                r2 = 500(0x1f4, double:2.47E-321)
                long r4 = C3.d0.N(r2)
                I3.g r6 = new I3.g
                r6.<init>(r0, r4)
                r7.f31635s = r6
                C3.Q r0 = C3.InterfaceC0992j.f1768a
                r7.f31619b = r0
                r7.f31636t = r2
                r0 = 2000(0x7d0, double:9.88E-321)
                r7.f31637u = r0
                r0 = 600000(0x927c0, float:8.40779E-40)
                r7.f31638v = r0
                boolean r1 = androidx.media3.exoplayer.ExoPlayer.b.f31614E
                r2 = 2147483647(0x7fffffff, float:NaN)
                if (r1 == 0) goto L8a
                int r3 = androidx.media3.exoplayer.ExoPlayer.b.f31613D
                goto L8b
            L8a:
                r3 = r2
            L8b:
                r7.w = r3
                if (r1 == 0) goto L92
                r2 = 60000(0xea60, float:8.4078E-41)
            L92:
                r7.f31639x = r2
                r7.f31640y = r0
                r7.f31641z = r8
                java.lang.String r0 = ""
                r7.f31616B = r0
                r0 = -1000(0xfffffffffffffc18, float:NaN)
                r7.f31627j = r0
                int r0 = android.os.Build.VERSION.SDK_INT
                r1 = 35
                if (r0 < r1) goto La8
                I3.j$b r0 = new I3.j$b
            La8:
                r7.f31617C = r8
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final androidx.media3.exoplayer.ExoPlayer.c f31642a = null;

        static {
                androidx.media3.exoplayer.ExoPlayer$c r0 = new androidx.media3.exoplayer.ExoPlayer$c
                r0.<init>()
                androidx.media3.exoplayer.ExoPlayer.c.f31642a = r0
                return
        }

        public c() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    @Override // p509z3.F
    I3.C1290k a();

    @Override // p509z3.F
    /* bridge */ /* synthetic */ default p509z3.D a() {
            r0 = this;
            I3.k r0 = r0.a()
            return r0
    }

    boolean isScrubbingModeEnabled();

    void release();

    void setImageOutput(androidx.media3.exoplayer.image.ImageOutput r1);

    void setScrubbingModeEnabled(boolean r1);
}
