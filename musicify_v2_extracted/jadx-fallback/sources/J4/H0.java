package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H0 implements C3.C1004w.a, J4.BinderC1495z1.a, J4.G2.e, J4.i4.f, Pd.b.a, Dh.g, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8116a;

    public /* synthetic */ H0(java.lang.Object r1) {
            r0 = this;
            r0.f8116a = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r3) {
            r2 = this;
            com.apple.android.medialibrary.results.l r3 = (com.apple.android.medialibrary.results.l) r3
            java.lang.Object r2 = r2.f8116a
            com.apple.android.music.settings.fragment.e r2 = (com.apple.android.music.settings.fragment.e) r2
            Ka.c r0 = r2.f49185g
            r1 = 6
            r0.t(r3, r1)
            r2.u1()
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f8116a
            com.apple.android.music.pushnotifications.InappQueryResultAddOn r0 = (com.apple.android.music.pushnotifications.InappQueryResultAddOn) r0
            d8.a r1 = (p076d8.a) r1
            zh.m r0 = com.apple.android.music.pushnotifications.InappQueryResultAddOn.a(r0, r1)
            return r0
    }

    @Override // J4.G2.e
    public void c(J4.C1452q2.d r1, int r2) {
            r0 = this;
            java.lang.Object r0 = r0.f8116a
            z3.F$a r0 = (z3.F.a) r0
            r1.h(r2, r0)
            return
    }

    @Override // Pd.b.a
    public java.lang.Object d() {
            r0 = this;
            java.lang.Object r0 = r0.f8116a
            Nd.l r0 = (Nd.l) r0
            Od.c r0 = r0.f13416i
            r0.a()
            r0 = 0
            return r0
    }

    @Override // J4.BinderC1495z1.a
    public void f(J4.C1391e1 r6) {
            r5 = this;
            boolean r0 = r6.k()
            if (r0 != 0) goto L7
            goto L2e
        L7:
            F.b<java.lang.Integer> r0 = r6.f8507k
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L2e
            J4.m4 r0 = r6.f8512q
            J4.u4 r0 = r0.f8799c
            long r1 = r0.f9052c
            java.lang.Object r5 = r5.f8116a
            J4.u4 r5 = (J4.u4) r5
            long r3 = r5.f9052c
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L2e
            boolean r0 = J4.k4.a(r5, r0)
            if (r0 != 0) goto L26
            goto L2e
        L26:
            J4.m4 r0 = r6.f8512q
            J4.m4 r5 = r0.j(r5)
            r6.f8512q = r5
        L2e:
            return
    }

    @Override // J4.i4.f
    public java.lang.Object g(J4.G2 r2, J4.C1452q2.e r3, int r4) {
            r1 = this;
            J4.b2 r2 = (J4.C1377b2) r2
            J4.Z3 r0 = new J4.Z3
            r0.<init>(r3, r4)
            java.lang.Object r1 = r1.f8116a
            J4.i4$f r1 = (J4.i4.f) r1
            Zf.q r1 = J4.i4.j1(r2, r3, r4, r1, r0)
            return r1
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f8116a
            J4.m4 r0 = (J4.m4) r0
            z3.E r0 = r0.f8803g
            r1.onPlaybackParametersChanged(r0)
            return
    }
}
