package X;

/* JADX INFO: renamed from: X.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2684k implements W.o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X.C2677d f25313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f25314b;

    public C2684k(X.C2677d r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f25313a = r1
            r0.f25314b = r2
            return
    }

    @Override // W.o0
    public final int a() {
            r1 = this;
            X.d r1 = r1.f25313a
            X.B r0 = r1.n()
            int r0 = r0.d()
            X.B r1 = r1.n()
            int r1 = r1.f()
            int r1 = r1 + r0
            return r1
    }

    @Override // W.o0
    public final float b() {
            r2 = this;
            X.d r2 = r2.f25313a
            X.B r0 = r2.n()
            int r2 = r2.o()
            long r0 = X.X.a(r0, r2)
            float r2 = (float) r0
            return r2
    }

    @Override // W.o0
    public final p447w1.C6549d c() {
            r2 = this;
            boolean r0 = r2.f25314b
            r1 = 1
            X.d r2 = r2.f25313a
            if (r0 == 0) goto L11
            w1.d r0 = new w1.d
            int r2 = r2.o()
            r0.<init>(r2, r1)
            return r0
        L11:
            w1.d r0 = new w1.d
            int r2 = r2.o()
            r0.<init>(r1, r2)
            return r0
    }

    @Override // W.o0
    public final java.lang.Object d(int r3, W.r0.a r4) {
            r2 = this;
            X.d r2 = r2.f25313a
            r2.getClass()
            X.V r0 = new X.V
            r1 = 0
            r0.<init>(r2, r3, r1)
            K.O0 r3 = K.O0.Default
            java.lang.Object r2 = r2.a(r3, r0, r4)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L16
            goto L18
        L16:
            kotlin.Unit r2 = kotlin.Unit.f62964a
        L18:
            if (r2 != r3) goto L1b
            return r2
        L1b:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    @Override // W.o0
    public final int e() {
            r4 = this;
            X.d r4 = r4.f25313a
            X.B r0 = r4.n()
            O.D0 r0 = r0.a()
            O.D0 r1 = O.D0.Vertical
            if (r0 != r1) goto L1e
            X.B r4 = r4.n()
            long r0 = r4.c()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
        L1c:
            int r4 = (int) r0
            return r4
        L1e:
            X.B r4 = r4.n()
            long r0 = r4.c()
            r4 = 32
            long r0 = r0 >> r4
            goto L1c
    }

    @Override // W.o0
    public final float f() {
            r2 = this;
            X.d r2 = r2.f25313a
            long r0 = J2.a.c(r2)
            float r2 = (float) r0
            return r2
    }
}
