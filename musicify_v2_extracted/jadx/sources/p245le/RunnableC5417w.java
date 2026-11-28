package p245le;

import java.util.Objects;

/* JADX INFO: renamed from: le.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5417w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C5419y f64457b;

    public RunnableC5417w(C5419y c5419y, int i10) {
        this.f64456a = i10;
        Objects.requireNonNull(c5419y);
        this.f64457b = c5419y;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f64457b.b(this.f64456a);
    }
}
