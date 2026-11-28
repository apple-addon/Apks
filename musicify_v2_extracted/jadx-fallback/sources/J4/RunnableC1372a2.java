package J4;

/* JADX INFO: renamed from: J4.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1372a2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J4.C1377b2 f8383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Zf.q f8384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J4.C1452q2.e f8385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f8386d;

    public /* synthetic */ RunnableC1372a2(J4.C1377b2 r1, Zf.q r2, J4.C1452q2.e r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f8383a = r1
            r0.f8384b = r2
            r0.f8385c = r3
            r0.f8386d = r4
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            J4.b2 r0 = r3.f8383a
            r0.getClass()
            Zf.q r1 = r3.f8384b
            java.lang.Object r1 = J4.C1377b2.J(r1)
            J4.u r1 = (J4.C1468u) r1
            if (r1 == 0) goto L19
            J4.q2$e r2 = r3.f8385c
            r0.E(r2, r1)
            int r3 = r3.f8386d
            J4.C1377b2.K(r3, r1)
        L19:
            return
    }
}
