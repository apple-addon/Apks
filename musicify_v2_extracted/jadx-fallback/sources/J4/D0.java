package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D0 implements J4.C1391e1.c, J4.i4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8030c;

    public /* synthetic */ D0(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f8030c = r3
            r0.f8028a = r1
            r0.f8029b = r2
            r0.<init>()
            return
    }

    @Override // J4.i4.b
    public void a(J4.n4 r3, J4.C1452q2.e r4) {
            r2 = this;
            java.lang.Object r0 = r2.f8030c
            J4.i4 r0 = (J4.i4) r0
            int r1 = r2.f8028a
            int r1 = r0.M3(r4, r3, r1)
            int r2 = r2.f8029b
            int r2 = r0.M3(r4, r3, r2)
            r3.v(r1, r2)
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r3, int r4) {
            r2 = this;
            java.lang.Object r0 = r2.f8030c
            J4.e1 r0 = (J4.C1391e1) r0
            J4.z1 r0 = r0.f8499c
            int r1 = r2.f8028a
            int r2 = r2.f8029b
            r3.H1(r0, r4, r1, r2)
            return
    }
}
