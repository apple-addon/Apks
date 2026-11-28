package Gf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5430b;

    public /* synthetic */ o(Object obj, int i10) {
        this.f5429a = i10;
        this.f5430b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5429a) {
            case 0:
                q qVar = (q) this.f5430b;
                boolean zIsPopupShowing = qVar.f5435h.isPopupShowing();
                qVar.t(zIsPopupShowing);
                qVar.f5439m = zIsPopupShowing;
                break;
            default:
                ((p467x1.c) this.f5430b).invoke();
                break;
        }
    }
}
