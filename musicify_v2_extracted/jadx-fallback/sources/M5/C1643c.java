package M5;

/* JADX INFO: renamed from: M5.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1643c implements Re.Q, Xc.d, Z3.InterfaceC2808p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12253a;

    public /* synthetic */ C1643c(int r1) {
            r0 = this;
            r0.f12253a = r1
            r0.<init>()
            return
    }

    public static final p445vi.d e(p088dk.e r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1 instanceof p088dk.b
            if (r0 == 0) goto Le
            dk.b r1 = (p088dk.b) r1
            vi.d<?> r1 = r1.f56948b
            return r1
        Le:
            boolean r0 = r1 instanceof fk.j0
            if (r0 == 0) goto L1b
            fk.j0 r1 = (fk.j0) r1
            dk.e r1 = r1.f58325a
            vi.d r1 = e(r1)
            return r1
        L1b:
            r1 = 0
            return r1
    }

    public static final boolean f(p426uj.AbstractC6333z r2) {
            uj.Y r0 = r2.n0()
            Ei.h r0 = r0.d()
            if (r0 == 0) goto L2c
            boolean r1 = p151gj.j.b(r0)
            if (r1 == 0) goto L25
            boolean r1 = p151gj.j.f(r0)
            if (r1 == 0) goto L25
            Ei.e r0 = (Ei.InterfaceC1072e) r0
            dj.c r0 = p232kj.d.g(r0)
            dj.c r1 = Bi.s.f1484h
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L25
            goto L49
        L25:
            boolean r0 = p151gj.j.h(r2)
            if (r0 == 0) goto L2c
            goto L49
        L2c:
            uj.Y r2 = r2.n0()
            Ei.h r2 = r2.d()
            boolean r0 = r2 instanceof Ei.g0
            if (r0 == 0) goto L3b
            Ei.g0 r2 = (Ei.g0) r2
            goto L3c
        L3b:
            r2 = 0
        L3c:
            if (r2 != 0) goto L3f
            goto L4b
        L3f:
            uj.z r2 = D1.c.n(r2)
            boolean r2 = f(r2)
            if (r2 == 0) goto L4b
        L49:
            r2 = 1
            return r2
        L4b:
            r2 = 0
            return r2
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r0 = this;
            int r0 = r0.f12253a
            switch(r0) {
                case 1: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.T4 r0 = com.google.android.gms.internal.measurement.T4.f53605b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.S4 r0 = (com.google.android.gms.internal.measurement.S4) r0
            boolean r0 = r0.a()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L16:
            com.google.android.gms.internal.measurement.t5 r0 = com.google.android.gms.internal.measurement.C4697t5.f53887b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.w5 r0 = (com.google.android.gms.internal.measurement.InterfaceC4718w5) r0
            boolean r0 = r0.f()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    @Override // Z3.InterfaceC2808p
    public void b(Z3.F r1) {
            r0 = this;
            return
    }

    @Override // Xc.d
    public void c(Xc.f r1) {
            r0 = this;
            r1.k()
            return
    }

    @Override // Xc.d
    public void d(Xc.f r1) {
            r0 = this;
            return
    }

    @Override // Z3.InterfaceC2808p
    public void endTracks() {
            r0 = this;
            return
    }

    @Override // Z3.InterfaceC2808p
    public Z3.M track(int r1, int r2) {
            r0 = this;
            Z3.l r0 = new Z3.l
            r0.<init>()
            return r0
    }
}
