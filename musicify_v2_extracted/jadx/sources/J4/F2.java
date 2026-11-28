package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8058c;

    public /* synthetic */ F2(Object obj, int i10, Object obj2) {
        this.f8056a = i10;
        this.f8057b = obj;
        this.f8058c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8056a) {
            case 0:
                ((G2) this.f8057b).f8083g.N3((C1452q2.e) this.f8058c, Integer.MIN_VALUE);
                break;
            default:
                try {
                    ((Runnable) this.f8057b).run();
                } catch (Exception e10) {
                    p345qg.j.this.v(e10);
                }
                break;
        }
    }
}
