package U3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21918b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f21917a = i10;
        this.f21918b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21917a) {
            case 0:
                ((n) this.f21918b).o();
                break;
            default:
                ((p308oi.a) this.f21918b).invoke();
                break;
        }
    }
}
