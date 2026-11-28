package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f17665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f17666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i4 f17667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K2 f17668d;

    public W2(K2 k10, k4 k4Var, boolean z10, i4 i4Var) {
        this.f17665a = k4Var;
        this.f17666b = z10;
        this.f17667c = i4Var;
        this.f17668d = k10;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        K2 k10 = this.f17668d;
        U u9 = k10.f17447d;
        if (u9 == null) {
            k10.j().f17991f.b("Discarding data. Failed to set user property");
            return;
        }
        k10.q(u9, this.f17666b ? null : this.f17667c, this.f17665a);
        k10.A();
    }
}
