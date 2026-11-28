package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D f8013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f8014b;

    public /* synthetic */ C(D d10, B b10) {
        this.f8013a = d10;
        this.f8014b = b10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        D d10 = this.f8013a;
        B b10 = this.f8014b;
        if (d10.f28391a instanceof Zf.b.C0323b) {
            b10.release();
        }
    }
}
