package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Y1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J4.C1377b2 f8350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Zf.q f8351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J4.C1452q2.e f8352c;

    public /* synthetic */ Y1(J4.C1377b2 r1, Zf.q r2, J4.C1452q2.e r3) {
            r0 = this;
            r0.<init>()
            r0.f8350a = r1
            r0.f8351b = r2
            r0.f8352c = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            J4.b2 r0 = r2.f8350a
            r0.getClass()
            Zf.q r1 = r2.f8351b
            java.lang.Object r1 = J4.C1377b2.J(r1)
            J4.u r1 = (J4.C1468u) r1
            if (r1 == 0) goto L14
            J4.q2$e r2 = r2.f8352c
            r0.E(r2, r1)
        L14:
            return
    }
}
