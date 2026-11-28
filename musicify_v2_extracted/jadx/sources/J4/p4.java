package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8929b;

    public /* synthetic */ p4(Object obj, int i10) {
        this.f8928a = i10;
        this.f8929b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f8928a) {
            case 0:
                ((q4) this.f8929b).c();
                break;
            default:
                L3.m mVar = (L3.m) this.f8929b;
                for (L3.m.b bVar : mVar.f11494Y) {
                    bVar.B(mVar.f11530x0);
                }
                mVar.f11507f0 = true;
                mVar.u();
                break;
        }
    }
}
