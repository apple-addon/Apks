package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Y0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8349b;

    public /* synthetic */ Y0(Object obj, int i10) {
        this.f8348a = i10;
        this.f8349b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8348a) {
            case 0:
                C1391e1 c1391e1 = (C1391e1) this.f8349b;
                C1391e1.d dVar = c1391e1.f8510o;
                if (dVar != null) {
                    c1391e1.f8500d.unbindService(dVar);
                    c1391e1.f8510o = null;
                }
                c1391e1.f8499c.f9149f.clear();
                break;
            default:
                ((X3.J.a) this.f8349b).d();
                break;
        }
    }
}
