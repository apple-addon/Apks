package Pf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ve.l f15436a;

    public h() {
        this.f15436a = null;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e10) {
            Ve.l lVar = this.f15436a;
            if (lVar != null) {
                lVar.c(e10);
            }
        }
    }

    public h(Ve.l lVar) {
        this.f15436a = lVar;
    }
}
