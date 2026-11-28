package I3;

/* JADX INFO: renamed from: I3.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1286g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f7066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f7068e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f7069f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f7070g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7071h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f7072i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f7073j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f7074k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f7075m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f7076n;

    public C1286g(long r1, long r3) {
            r0 = this;
            r0.<init>()
            r0.f7064a = r1
            r0.f7065b = r3
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.f7066c = r1
            r0.f7067d = r1
            r0.f7069f = r1
            r0.f7070g = r1
            r3 = 1064849900(0x3f7851ec, float:0.97)
            r0.f7073j = r3
            r3 = 1065604874(0x3f83d70a, float:1.03)
            r0.f7072i = r3
            r3 = 1065353216(0x3f800000, float:1.0)
            r0.f7074k = r3
            r0.l = r1
            r0.f7068e = r1
            r0.f7071h = r1
            r0.f7075m = r1
            r0.f7076n = r1
            return
    }

    public final void a() {
            r7 = this;
            long r0 = r7.f7066c
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L2a
            long r4 = r7.f7067d
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 == 0) goto L12
            goto L2b
        L12:
            long r4 = r7.f7069f
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 == 0) goto L1d
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 >= 0) goto L1d
            r0 = r4
        L1d:
            long r4 = r7.f7070g
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 == 0) goto L28
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 <= 0) goto L28
            goto L2b
        L28:
            r4 = r0
            goto L2b
        L2a:
            r4 = r2
        L2b:
            long r0 = r7.f7068e
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L32
            return
        L32:
            r7.f7068e = r4
            r7.f7071h = r4
            r7.f7075m = r2
            r7.f7076n = r2
            r7.l = r2
            return
    }
}
