package Me;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ve.l f12459a;

    public e() {
        this.f12459a = null;
    }

    public void a(Exception exc) {
        Ve.l lVar = this.f12459a;
        if (lVar != null) {
            lVar.c(exc);
        }
    }

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            b();
        } catch (Exception e10) {
            a(e10);
        }
    }

    public e(Ve.l lVar) {
        this.f12459a = lVar;
    }
}
