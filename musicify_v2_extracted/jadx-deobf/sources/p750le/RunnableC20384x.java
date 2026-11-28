package p750le;

import p135G5.C1557m;

/* JADX INFO: renamed from: le.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC20384x implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1557m f66102a;

    public RunnableC20384x(C1557m c1557m) {
        this.f66102a = c1557m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C20385y c20385y = (C20385y) this.f66102a.f5089a;
        c20385y.f66104g.mo26389a(c20385y.f66104g.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
