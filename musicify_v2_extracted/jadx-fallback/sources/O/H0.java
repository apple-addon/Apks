package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H0 implements O.E0, O1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O1.c f13753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Zj.c f13756d;

    public H0(O1.c r2) {
            r1 = this;
            r1.<init>()
            r1.f13753a = r2
            Zj.c r2 = new Zj.c
            r0 = 0
            r2.<init>(r0)
            r1.f13756d = r2
            return
    }

    @Override // O1.c
    public final float A1(float r1) {
            r0 = this;
            O1.c r0 = r0.f13753a
            float r0 = r0.A1(r1)
            return r0
    }

    @Override // O1.c
    public final long B(float r1) {
            r0 = this;
            O1.c r0 = r0.f13753a
            long r0 = r0.B(r1)
            return r0
    }

    @Override // O1.c
    public final long C(long r1) {
            r0 = this;
            O1.c r0 = r0.f13753a
            long r0 = r0.C(r1)
            return r0
    }

    @Override // O1.c
    public final float H0(long r1) {
            r0 = this;
            O1.c r0 = r0.f13753a
            float r0 = r0.H0(r1)
            return r0
    }

    @Override // O1.c
    public final float K(long r1) {
            r0 = this;
            O1.c r0 = r0.f13753a
            float r0 = r0.K(r1)
            return r0
    }

    @Override // O1.c
    public final long U(float r1) {
            r0 = this;
            O1.c r0 = r0.f13753a
            long r0 = r0.U(r1)
            return r0
    }

    @Override // O1.c
    public final long U1(long r1) {
            r0 = this;
            O1.c r0 = r0.f13753a
            long r0 = r0.U1(r1)
            return r0
    }

    public final void b() {
            r1 = this;
            r0 = 1
            r1.f13755c = r0
            Zj.c r1 = r1.f13756d
            boolean r0 = r1.e()
            if (r0 == 0) goto Lf
            r0 = 0
            r1.b(r0)
        Lf:
            return
    }

    public final void d() {
            r1 = this;
            r0 = 1
            r1.f13754b = r0
            Zj.c r1 = r1.f13756d
            boolean r0 = r1.e()
            if (r0 == 0) goto Lf
            r0 = 0
            r1.b(r0)
        Lf:
            return
    }

    public final java.lang.Object f(p150gi.c r5) {
            r4 = this;
            boolean r0 = r5 instanceof O.F0
            if (r0 == 0) goto L13
            r0 = r5
            O.F0 r0 = (O.F0) r0
            int r1 = r0.f13747c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13747c = r1
            goto L18
        L13:
            O.F0 r0 = new O.F0
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f13745a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f13747c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)
            goto L3d
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r5)
            r0.f13747c = r3
            Zj.c r5 = r4.f13756d
            java.lang.Object r5 = r5.a(r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            r5 = 0
            r4.f13754b = r5
            r4.f13755c = r5
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    @Override // O1.c
    public final float getDensity() {
            r0 = this;
            O1.c r0 = r0.f13753a
            float r0 = r0.getDensity()
            return r0
    }

    @Override // O.E0
    public final java.lang.Object m0(p150gi.c r6) {
            r5 = this;
            boolean r0 = r6 instanceof O.G0
            if (r0 == 0) goto L13
            r0 = r6
            O.G0 r0 = (O.G0) r0
            int r1 = r0.f13751c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13751c = r1
            goto L18
        L13:
            O.G0 r0 = new O.G0
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f13749a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f13751c
            Zj.c r3 = r5.f13756d
            r4 = 1
            if (r2 == 0) goto L31
            if (r2 != r4) goto L29
            p020ai.r.b(r6)
            goto L45
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            p020ai.r.b(r6)
            boolean r6 = r5.f13754b
            if (r6 != 0) goto L49
            boolean r6 = r5.f13755c
            if (r6 != 0) goto L49
            r0.f13751c = r4
            java.lang.Object r6 = r3.a(r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            r6 = 0
            r3.b(r6)
        L49:
            boolean r5 = r5.f13754b
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
    }

    @Override // O1.c
    public final float q1(int r1) {
            r0 = this;
            O1.c r0 = r0.f13753a
            float r0 = r0.q1(r1)
            return r0
    }

    @Override // O1.c
    public final float r1(float r1) {
            r0 = this;
            O1.c r0 = r0.f13753a
            float r0 = r0.r1(r1)
            return r0
    }

    @Override // O1.c
    public final int x0(float r1) {
            r0 = this;
            O1.c r0 = r0.f13753a
            int r0 = r0.x0(r1)
            return r0
    }

    @Override // O1.c
    public final float y1() {
            r0 = this;
            O1.c r0 = r0.f13753a
            float r0 = r0.y1()
            return r0
    }
}
