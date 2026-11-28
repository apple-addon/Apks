package p372Rf;

import p452Ve.C7202l;

/* JADX INFO: renamed from: Rf.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractRunnableC5397C implements Runnable {

    /* JADX INFO: renamed from: a */
    public final C7202l f18484a;

    public AbstractRunnableC5397C() {
        this.f18484a = null;
    }

    /* JADX INFO: renamed from: a */
    public void mo5750a(Exception exc) {
        C7202l c7202l = this.f18484a;
        if (c7202l != null) {
            c7202l.m9687c(exc);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo5747b();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo5747b();
        } catch (Exception e10) {
            mo5750a(e10);
        }
    }

    public AbstractRunnableC5397C(C7202l c7202l) {
        this.f18484a = c7202l;
    }
}
