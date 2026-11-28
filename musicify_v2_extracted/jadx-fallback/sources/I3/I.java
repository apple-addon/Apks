package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements C3.C1004w.a, J4.C1373a3.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6986b;

    public /* synthetic */ I(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6986b = r1
            r0.f6985a = r2
            r0.<init>()
            return
    }

    @Override // J4.C1373a3.g
    public void f(J4.C1452q2.e r1) {
            r0 = this;
            java.lang.Object r1 = r0.f6986b
            J4.a3 r1 = (J4.C1373a3) r1
            J4.G2 r1 = r1.f8389f
            J4.n4 r1 = r1.f8095t
            int r0 = r0.f6985a
            boolean r0 = J4.C1463t.u(r0)
            r1.setShuffleModeEnabled(r0)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            z3.F$c r2 = (z3.F.c) r2
            java.lang.Object r0 = r1.f6986b
            z3.w r0 = (p509z3.C7059w) r0
            int r1 = r1.f6985a
            r2.onMediaItemTransition(r0, r1)
            return
    }
}
