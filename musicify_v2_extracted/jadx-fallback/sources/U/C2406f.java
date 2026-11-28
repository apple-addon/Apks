package U;

/* JADX INFO: renamed from: U.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2406f implements W.o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.M f21659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U.L f21660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f21661c;

    public C2406f(U.L r2, boolean r3) {
            r1 = this;
            r1.<init>()
            r1.f21660b = r2
            r1.f21661c = r3
            Fj.m r3 = new Fj.m
            r0 = 3
            r3.<init>(r2, r0)
            z0.M r2 = C4.f.f(r3)
            r1.f21659a = r2
            return
    }

    @Override // W.o0
    public final int a() {
            r1 = this;
            U.L r1 = r1.f21660b
            U.w r0 = r1.j()
            int r0 = r0.d()
            U.w r1 = r1.j()
            int r1 = r1.f()
            int r1 = r1 + r0
            return r1
    }

    @Override // W.o0
    public final float b() {
            r2 = this;
            U.L r2 = r2.f21660b
            int r0 = r2.h()
            int r1 = r2.i()
            boolean r2 = r2.d()
            if (r2 == 0) goto L19
            int r0 = r0 * 500
            int r0 = r0 + r1
            float r2 = (float) r0
            r0 = 100
            float r0 = (float) r0
            float r2 = r2 + r0
            return r2
        L19:
            int r0 = r0 * 500
            int r0 = r0 + r1
            float r2 = (float) r0
            return r2
    }

    @Override // W.o0
    public final p447w1.C6549d c() {
            r2 = this;
            z0.M r0 = r2.f21659a
            boolean r2 = r2.f21661c
            r1 = 1
            if (r2 == 0) goto L17
            w1.d r2 = new w1.d
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r2.<init>(r0, r1)
            return r2
        L17:
            w1.d r2 = new w1.d
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r2.<init>(r1, r0)
            return r2
    }

    @Override // W.o0
    public final java.lang.Object d(int r4, W.r0.a r5) {
            r3 = this;
            L0.u r0 = U.L.f21602x
            U.L r3 = r3.f21660b
            r3.getClass()
            U.M r0 = new U.M
            r1 = 0
            r2 = 0
            r0.<init>(r3, r4, r2, r1)
            K.O0 r4 = K.O0.Default
            java.lang.Object r3 = r3.a(r4, r0, r5)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L19
            goto L1b
        L19:
            kotlin.Unit r3 = kotlin.Unit.f62964a
        L1b:
            if (r3 != r4) goto L1e
            return r3
        L1e:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    @Override // W.o0
    public final int e() {
            r4 = this;
            U.L r4 = r4.f21660b
            U.w r0 = r4.j()
            O.D0 r0 = r0.a()
            O.D0 r1 = O.D0.Vertical
            if (r0 != r1) goto L1e
            U.w r4 = r4.j()
            long r0 = r4.c()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
        L1c:
            int r4 = (int) r0
            return r4
        L1e:
            U.w r4 = r4.j()
            long r0 = r4.c()
            r4 = 32
            long r0 = r0 >> r4
            goto L1c
    }

    @Override // W.o0
    public final float f() {
            r1 = this;
            U.L r1 = r1.f21660b
            int r0 = r1.h()
            int r1 = r1.i()
            int r0 = r0 * 500
            int r0 = r0 + r1
            float r1 = (float) r0
            return r1
    }
}
