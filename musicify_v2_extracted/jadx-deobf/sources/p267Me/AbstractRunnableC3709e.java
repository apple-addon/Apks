package p267Me;

import p452Ve.C7202l;

/* JADX INFO: renamed from: Me.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractRunnableC3709e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final C7202l f12611a;

    public AbstractRunnableC3709e() {
        this.f12611a = null;
    }

    /* JADX INFO: renamed from: a */
    public void mo5195a(Exception exc) {
        C7202l c7202l = this.f12611a;
        if (c7202l != null) {
            c7202l.m9687c(exc);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo5196b();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo5196b();
        } catch (Exception e10) {
            mo5195a(e10);
        }
    }

    public AbstractRunnableC3709e(C7202l c7202l) {
        this.f12611a = c7202l;
    }
}
