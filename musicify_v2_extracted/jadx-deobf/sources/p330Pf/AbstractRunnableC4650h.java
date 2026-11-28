package p330Pf;

import p452Ve.C7202l;

/* JADX INFO: renamed from: Pf.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractRunnableC4650h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final C7202l f15627a;

    public AbstractRunnableC4650h() {
        this.f15627a = null;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo6827a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo6827a();
        } catch (Exception e10) {
            C7202l c7202l = this.f15627a;
            if (c7202l != null) {
                c7202l.m9687c(e10);
            }
        }
    }

    public AbstractRunnableC4650h(C7202l c7202l) {
        this.f15627a = c7202l;
    }
}
