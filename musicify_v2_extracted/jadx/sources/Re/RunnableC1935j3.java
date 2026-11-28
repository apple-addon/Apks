package Re;

/* JADX INFO: renamed from: Re.j3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1935j3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f17909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f17910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1926i f17911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K2 f17912d;

    public RunnableC1935j3(K2 k10, k4 k4Var, boolean z10, C1926i c1926i, C1926i c1926i2) {
        this.f17909a = k4Var;
        this.f17910b = z10;
        this.f17911c = c1926i;
        this.f17912d = k10;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        K2 k10 = this.f17912d;
        U u9 = k10.f17447d;
        if (u9 == null) {
            k10.j().f17991f.b("Discarding data. Failed to send conditional user property to service");
            return;
        }
        k10.q(u9, this.f17910b ? null : this.f17911c, this.f17909a);
        k10.A();
    }
}
