package J4;

/* JADX INFO: renamed from: J4.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1395f0 implements C3.C1004w.a, J4.C1373a3.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8564b;

    public /* synthetic */ C1395f0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f8564b = r1
            r0.f8563a = r2
            r0.<init>()
            return
    }

    @Override // J4.C1373a3.g
    public void f(J4.C1452q2.e r1) {
            r0 = this;
            java.lang.Object r1 = r0.f8564b
            J4.a3 r1 = (J4.C1373a3) r1
            J4.G2 r1 = r1.f8389f
            J4.n4 r1 = r1.f8095t
            int r0 = r0.f8563a
            int r0 = J4.C1463t.s(r0)
            r1.setRepeatMode(r0)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            z3.F$c r2 = (z3.F.c) r2
            java.lang.Object r0 = r1.f8564b
            J4.e1 r0 = (J4.C1391e1) r0
            J4.m4 r0 = r0.f8512q
            boolean r0 = r0.f8816u
            int r1 = r1.f8563a
            r2.onDeviceVolumeChanged(r1, r0)
            return
    }
}
