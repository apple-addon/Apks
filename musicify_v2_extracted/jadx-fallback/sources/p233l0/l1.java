package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p233l0.i1 f63316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p233l0.i1 f63317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.C0 f63318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f63319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.C0 f63320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p506z0.C0 f63321f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Y.d f63322g;

    public l1() {
            r3 = this;
            r3.<init>()
            l0.i1 r0 = new l0.i1
            r0.<init>()
            r3.f63316a = r0
            r3.f63317b = r0
            z0.v0 r0 = p506z0.C7004v0.f86196a
            z0.C0 r1 = new z0.C0
            r2 = 0
            r1.<init>(r2, r0)
            r3.f63318c = r1
            z0.C0 r1 = new z0.C0
            r1.<init>(r2, r0)
            r3.f63319d = r1
            z0.C0 r1 = new z0.C0
            r1.<init>(r2, r0)
            r3.f63320e = r1
            r0 = 0
            float r0 = (float) r0
            O1.f r1 = new O1.f
            r1.<init>(r0)
            z0.C0 r0 = C4.f.h(r1)
            r3.f63321f = r0
            Y.d r0 = new Y.d
            r0.<init>()
            r3.f63322g = r0
            return
    }

    public final long a(long r4) {
            r3 = this;
            m1.A r0 = r3.e()
            U0.d r1 = U0.d.f21744e
            if (r0 == 0) goto L21
            boolean r2 = r0.b()
            if (r2 == 0) goto L1c
            m1.A r3 = r3.b()
            if (r3 == 0) goto L1a
            r2 = 1
            U0.d r3 = r3.N(r0, r2)
            goto L1d
        L1a:
            r3 = 0
            goto L1d
        L1c:
            r3 = r1
        L1d:
            if (r3 != 0) goto L20
            goto L21
        L20:
            r1 = r3
        L21:
            long r3 = com.apple.android.music.library3.N0.e(r4, r1)
            return r3
    }

    public final p252m1.A b() {
            r0 = this;
            z0.C0 r0 = r0.f63320e
            java.lang.Object r0 = r0.getValue()
            m1.A r0 = (p252m1.A) r0
            return r0
    }

    public final p507z1.Q c() {
            r0 = this;
            l0.i1 r0 = r0.f63317b
            java.lang.Object r0 = r0.getValue()
            z1.Q r0 = (p507z1.Q) r0
            return r0
    }

    public final int d(long r2, boolean r4) {
            r1 = this;
            z1.Q r0 = r1.c()
            if (r0 != 0) goto L8
            r1 = -1
            return r1
        L8:
            if (r4 == 0) goto Le
            long r2 = r1.a(r2)
        Le:
            long r1 = com.apple.android.music.library3.N0.f(r1, r2)
            z1.s r3 = r0.f86314b
            int r1 = r3.g(r1)
            return r1
    }

    public final p252m1.A e() {
            r0 = this;
            z0.C0 r0 = r0.f63318c
            java.lang.Object r0 = r0.getValue()
            m1.A r0 = (p252m1.A) r0
            return r0
    }

    public final boolean f(long r4) {
            r3 = this;
            z1.Q r0 = r3.c()
            if (r0 != 0) goto L7
            goto L3e
        L7:
            long r4 = r3.a(r4)
            long r3 = com.apple.android.music.library3.N0.f(r3, r4)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r5 = (int) r1
            float r5 = java.lang.Float.intBitsToFloat(r5)
            z1.s r1 = r0.f86314b
            int r5 = r1.e(r5)
            r1 = 32
            long r3 = r3 >> r1
            int r3 = (int) r3
            float r4 = java.lang.Float.intBitsToFloat(r3)
            float r1 = r0.f(r5)
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 < 0) goto L3e
            float r3 = java.lang.Float.intBitsToFloat(r3)
            float r4 = r0.g(r5)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 > 0) goto L3e
            r3 = 1
            return r3
        L3e:
            r3 = 0
            return r3
    }
}
