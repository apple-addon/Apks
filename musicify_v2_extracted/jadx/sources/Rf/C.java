package Rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class C implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ve.l f18248a;

    public C() {
        this.f18248a = null;
    }

    public void a(Exception exc) {
        Ve.l lVar = this.f18248a;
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

    public C(Ve.l lVar) {
        this.f18248a = lVar;
    }
}
