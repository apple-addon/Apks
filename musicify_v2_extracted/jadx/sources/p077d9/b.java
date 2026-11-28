package p077d9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f56670b;

    public b(d dVar, int i10) {
        this.f56670b = dVar;
        this.f56669a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f56670b.h(this.f56669a);
    }
}
