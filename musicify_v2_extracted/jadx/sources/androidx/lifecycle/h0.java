package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC2922u f31559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f31560b;

    public h0(AbstractC2922u abstractC2922u, j0 j0Var) {
        this.f31559a = abstractC2922u;
        this.f31560b = j0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f31559a.a(this.f31560b);
    }
}
