package p245le;

/* JADX INFO: renamed from: le.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5417w implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p245le.C5419y f64457b;

    public RunnableC5417w(p245le.C5419y r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f64456a = r2
            java.util.Objects.requireNonNull(r1)
            r0.f64457b = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            le.y r0 = r1.f64457b
            int r1 = r1.f64456a
            r0.b(r1)
            return
    }
}
