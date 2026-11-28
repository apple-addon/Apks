package p245le;

/* JADX INFO: renamed from: le.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5418x implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G5.m f64458a;

    public RunnableC5418x(G5.m r1) {
            r0 = this;
            r0.<init>()
            r0.f64458a = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            G5.m r2 = r2.f64458a
            java.lang.Object r2 = r2.f5051a
            le.y r2 = (p245le.C5419y) r2
            ke.a$f r0 = r2.f64460g
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getName()
            java.lang.String r1 = " disconnecting because it was signed out."
            java.lang.String r0 = r0.concat(r1)
            ke.a$f r2 = r2.f64460g
            r2.a(r0)
            return
    }
}
