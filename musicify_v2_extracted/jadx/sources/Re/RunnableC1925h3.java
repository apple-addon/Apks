package Re;

/* JADX INFO: renamed from: Re.h3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1925h3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f17854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f17855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ G f17856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K2 f17857d;

    public RunnableC1925h3(K2 k10, k4 k4Var, boolean z10, G g10) {
        this.f17854a = k4Var;
        this.f17855b = z10;
        this.f17856c = g10;
        this.f17857d = k10;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        K2 k10 = this.f17857d;
        U u9 = k10.f17447d;
        if (u9 == null) {
            k10.j().f17991f.b("Discarding data. Failed to send event to service");
            return;
        }
        G g10 = this.f17856c;
        k4 k4Var = this.f17854a;
        if (this.f17855b) {
            g10 = null;
        }
        k10.q(u9, g10, k4Var);
        k10.A();
    }
}
