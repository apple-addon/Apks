package V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d0 implements W.o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V.Z f23121a;

    public d0(V.Z r1) {
            r0 = this;
            r0.<init>()
            r0.f23121a = r1
            return
    }

    @Override // W.o0
    public final int a() {
            r1 = this;
            V.Z r1 = r1.f23121a
            V.E r0 = r1.i()
            int r0 = r0.d()
            V.E r1 = r1.i()
            int r1 = r1.f()
            int r1 = r1 + r0
            return r1
    }

    @Override // W.o0
    public final float b() {
            r2 = this;
            V.Z r2 = r2.f23121a
            int r0 = r2.g()
            int r1 = r2.h()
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
            r1 = this;
            w1.d r1 = new w1.d
            r0 = -1
            r1.<init>(r0, r0)
            return r1
    }

    @Override // W.o0
    public final java.lang.Object d(int r3, W.r0.a r4) {
            r2 = this;
            L0.u r0 = V.Z.w
            V.Z r2 = r2.f23121a
            r2.getClass()
            V.a0 r0 = new V.a0
            r1 = 0
            r0.<init>(r2, r3, r1)
            K.O0 r3 = K.O0.Default
            java.lang.Object r2 = r2.a(r3, r0, r4)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L18
            goto L1a
        L18:
            kotlin.Unit r2 = kotlin.Unit.f62964a
        L1a:
            if (r2 != r3) goto L1d
            return r2
        L1d:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    @Override // W.o0
    public final int e() {
            r4 = this;
            V.Z r4 = r4.f23121a
            V.E r0 = r4.i()
            O.D0 r0 = r0.a()
            O.D0 r1 = O.D0.Vertical
            if (r0 != r1) goto L1e
            V.E r4 = r4.i()
            long r0 = r4.c()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
        L1c:
            int r4 = (int) r0
            return r4
        L1e:
            V.E r4 = r4.i()
            long r0 = r4.c()
            r4 = 32
            long r0 = r0 >> r4
            goto L1c
    }

    @Override // W.o0
    public final float f() {
            r1 = this;
            V.Z r1 = r1.f23121a
            int r0 = r1.g()
            int r1 = r1.h()
            int r0 = r0 * 500
            int r0 = r0 + r1
            float r1 = (float) r0
            return r1
    }
}
