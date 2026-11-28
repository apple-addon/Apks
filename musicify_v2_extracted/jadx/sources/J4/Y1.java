package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Y1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1377b2 f8350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Zf.q f8351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1452q2.e f8352c;

    public /* synthetic */ Y1(C1377b2 c1377b2, Zf.q qVar, C1452q2.e eVar) {
        this.f8350a = c1377b2;
        this.f8351b = qVar;
        this.f8352c = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1377b2 c1377b2 = this.f8350a;
        c1377b2.getClass();
        C1468u<?> c1468u = (C1468u) C1377b2.J(this.f8351b);
        if (c1468u != null) {
            c1377b2.E(this.f8352c, c1468u);
        }
    }
}
