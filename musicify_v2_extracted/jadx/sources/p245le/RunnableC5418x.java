package p245le;

import G5.m;

/* JADX INFO: renamed from: le.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5418x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f64458a;

    public RunnableC5418x(m mVar) {
        this.f64458a = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5419y c5419y = (C5419y) this.f64458a.f5051a;
        c5419y.f64460g.a(c5419y.f64460g.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
