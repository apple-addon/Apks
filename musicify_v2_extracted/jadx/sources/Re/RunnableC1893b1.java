package Re;

/* JADX INFO: renamed from: Re.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1893b1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f17725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V0 f17726b;

    public RunnableC1893b1(V0 v9, k4 k4Var) {
        this.f17725a = k4Var;
        this.f17726b = v9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        V0 v9 = this.f17726b;
        v9.f17654f.i0();
        v9.f17654f.X(this.f17725a);
    }
}
