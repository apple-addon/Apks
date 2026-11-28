package J4;

/* JADX INFO: renamed from: J4.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1372a2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1377b2 f8383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Zf.q f8384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1452q2.e f8385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f8386d;

    public /* synthetic */ RunnableC1372a2(C1377b2 c1377b2, Zf.q qVar, C1452q2.e eVar, int i10) {
        this.f8383a = c1377b2;
        this.f8384b = qVar;
        this.f8385c = eVar;
        this.f8386d = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1377b2 c1377b2 = this.f8383a;
        c1377b2.getClass();
        C1468u<?> c1468u = (C1468u) C1377b2.J(this.f8384b);
        if (c1468u != null) {
            c1377b2.E(this.f8385c, c1468u);
            C1377b2.K(this.f8386d, c1468u);
        }
    }
}
