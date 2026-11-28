package p077d9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p077d9.d f56670b;

    public b(p077d9.d r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f56670b = r1
            r0.f56669a = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            d9.d r0 = r1.f56670b
            int r1 = r1.f56669a
            r0.h(r1)
            return
    }
}
