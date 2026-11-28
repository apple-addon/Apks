package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.SingleProcessCoordinator", f = "SingleProcessCoordinator.kt", l = {50}, m = "tryLock")
public final class i0<T> extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Zj.c f10013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f10015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K2.j0 f10016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10017e;

    public i0(K2.j0 r1, p150gi.c r2) {
            r0 = this;
            r0.f10016d = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f10015c = r2
            int r2 = r1.f10017e
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f10017e = r2
            K2.j0 r2 = r1.f10016d
            r0 = 0
            java.lang.Object r1 = r2.d(r0, r1)
            return r1
    }
}
