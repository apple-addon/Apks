package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7990a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f7992c;

    public /* synthetic */ A2(G2 g10, C1452q2.e eVar, Runnable runnable) {
        this.f7991b = g10;
        this.f7992c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7990a) {
            case 0:
                ((G2) this.f7991b).getClass();
                this.f7992c.run();
                return;
            default:
                O3.e eVar = (O3.e) this.f7991b;
                eVar.f14437c.d();
                O3.g gVar = eVar.f14436b;
                O3.t tVar = (O3.t) this.f7992c;
                synchronized (gVar.f14458a) {
                    gVar.b();
                    tVar.run();
                    break;
                }
                return;
        }
    }

    public /* synthetic */ A2(O3.e eVar, O3.t tVar) {
        this.f7991b = eVar;
        this.f7992c = tVar;
    }
}
