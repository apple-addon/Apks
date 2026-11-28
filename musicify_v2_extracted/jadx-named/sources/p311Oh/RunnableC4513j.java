package p311Oh;

import p455Vh.C7220a;

/* JADX INFO: renamed from: Oh.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC4513j extends AbstractC4504a implements Runnable {
    private static final long serialVersionUID = 1811839108042568751L;

    @Override // java.lang.Runnable
    public final void run() {
        this.f15259c = Thread.currentThread();
        try {
            this.f15257a.run();
            this.f15259c = null;
        } catch (Throwable th2) {
            dispose();
            this.f15259c = null;
            C7220a.m9702a(th2);
            throw th2;
        }
    }
}
