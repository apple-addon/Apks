package K3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f10156A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f10157B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K3.C1620x.c f10158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.Q f10159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f10160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.media.AudioTrack f10161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f10163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f10164g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final K3.C1618v f10165h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10166i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f10167j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f10168k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public java.lang.reflect.Method f10169m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f10170n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f10171o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f10172p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f10173q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f10174r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f10175s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f10176t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f10177u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final long f10178v;
    public long w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f10179x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f10180y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f10181z;

    public F(K3.C1620x.c r3, C3.Q r4, android.media.AudioTrack r5, int r6, int r7, int r8) {
            r2 = this;
            r2.<init>()
            r2.f10158a = r3
            r2.f10159b = r4
            r2.f10161d = r5
            java.lang.Class<android.media.AudioTrack> r4 = android.media.AudioTrack.class
            java.lang.String r0 = "getLatency"
            r1 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r0, r1)     // Catch: java.lang.NoSuchMethodException -> L14
            r2.f10169m = r4     // Catch: java.lang.NoSuchMethodException -> L14
        L14:
            r4 = 10
            long[] r4 = new long[r4]
            r2.f10160c = r4
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f10181z = r0
            r2.f10180y = r0
            K3.v r4 = new K3.v
            r4.<init>(r5, r3)
            r2.f10165h = r4
            int r3 = r5.getSampleRate()
            r2.f10162e = r3
            boolean r4 = C3.d0.I(r6)
            r2.f10164g = r4
            if (r4 == 0) goto L3f
            int r8 = r8 / r7
            long r4 = (long) r8
            long r3 = C3.d0.T(r3, r4)
            goto L40
        L3f:
            r3 = r0
        L40:
            r2.f10163f = r3
            r3 = 0
            r2.f10173q = r3
            r2.f10174r = r3
            r5 = 0
            r2.f10156A = r5
            r2.f10157B = r3
            r2.f10177u = r0
            r2.f10178v = r0
            r2.f10171o = r3
            r2.f10170n = r3
            r3 = 1065353216(0x3f800000, float:1.0)
            r2.f10166i = r3
            r2.f10167j = r0
            return
    }

    public final long a() {
            r8 = this;
            long r0 = r8.f10177u
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L16
            long r0 = r8.c()
            long r2 = r8.f10179x
            long r0 = java.lang.Math.min(r2, r0)
            return r0
        L16:
            C3.Q r0 = r8.f10159b
            r0.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r2 = r8.f10172p
            long r2 = r0 - r2
            r4 = 5
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 < 0) goto L5c
            android.media.AudioTrack r2 = r8.f10161d
            int r3 = r2.getPlayState()
            r4 = 1
            if (r3 != r4) goto L33
            goto L5a
        L33:
            int r2 = r2.getPlaybackHeadPosition()
            long r2 = (long) r2
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            long r4 = r8.f10173q
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 <= 0) goto L58
            boolean r6 = r8.f10156A
            if (r6 == 0) goto L51
            long r6 = r8.f10157B
            long r6 = r6 + r4
            r8.f10157B = r6
            r4 = 0
            r8.f10156A = r4
            goto L58
        L51:
            long r4 = r8.f10174r
            r6 = 1
            long r4 = r4 + r6
            r8.f10174r = r4
        L58:
            r8.f10173q = r2
        L5a:
            r8.f10172p = r0
        L5c:
            long r0 = r8.f10173q
            long r2 = r8.f10157B
            long r0 = r0 + r2
            long r2 = r8.f10174r
            r8 = 32
            long r2 = r2 << r8
            long r0 = r0 + r2
            return r0
    }

    public final long b(long r7) {
            r6 = this;
            int r0 = r6.f10176t
            int r1 = r6.f10162e
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 != 0) goto L23
            long r7 = r6.f10177u
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L1a
            long r7 = r6.c()
            long r7 = C3.d0.T(r1, r7)
            goto L2c
        L1a:
            long r7 = r6.a()
            long r7 = C3.d0.T(r1, r7)
            goto L2c
        L23:
            long r4 = r6.f10168k
            long r7 = r7 + r4
            float r0 = r6.f10166i
            long r7 = C3.d0.y(r7, r0)
        L2c:
            long r4 = r6.f10170n
            long r7 = r7 - r4
            r4 = 0
            long r7 = java.lang.Math.max(r4, r7)
            long r4 = r6.f10177u
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 == 0) goto L46
            long r2 = r6.f10179x
            long r0 = C3.d0.T(r1, r2)
            long r6 = java.lang.Math.min(r0, r7)
            return r6
        L46:
            return r7
    }

    public final long c() {
            r10 = this;
            android.media.AudioTrack r0 = r10.f10161d
            int r0 = r0.getPlayState()
            r1 = 2
            if (r0 != r1) goto Lc
            long r0 = r10.w
            return r0
        Lc:
            C3.Q r0 = r10.f10159b
            r0.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r0 = C3.d0.N(r0)
            long r2 = r10.f10177u
            long r0 = r0 - r2
            float r2 = r10.f10166i
            long r3 = C3.d0.y(r0, r2)
            int r0 = r10.f10162e
            long r5 = (long) r0
            r7 = 1000000(0xf4240, double:4.940656E-318)
            java.math.RoundingMode r9 = java.math.RoundingMode.UP
            long r0 = C3.d0.V(r3, r5, r7, r9)
            long r2 = r10.w
            long r2 = r2 + r0
            return r2
    }

    public final void d(long r6) {
            r5 = this;
            long r0 = r5.f10167j
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L43
            int r4 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r4 >= 0) goto L10
            goto L43
        L10:
            long r6 = r6 - r0
            float r0 = r5.f10166i
            long r6 = C3.d0.B(r6, r0)
            C3.Q r0 = r5.f10159b
            r0.getClass()
            long r0 = java.lang.System.currentTimeMillis()
            long r6 = C3.d0.e0(r6)
            long r0 = r0 - r6
            r5.f10167j = r2
            K3.x$c r5 = r5.f10158a
            K3.x r5 = r5.f10464a
            C3.w<K3.h$a> r6 = r5.f10454j
            r6.getClass()
            java.lang.Thread r7 = java.lang.Thread.currentThread()
            java.lang.Thread r6 = r6.f1819b
            if (r7 != r6) goto L43
            K3.z r6 = new K3.z
            r6.<init>(r0)
            r7 = -1
            C3.w<K3.h$a> r5 = r5.f10454j
            r5.f(r7, r6)
        L43:
            return
    }
}
