package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.SingleProcessCoordinator", f = "SingleProcessCoordinator.kt", l = {66, 41}, m = "lock")
public final class h0<T> extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f10008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Zj.c f10009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f10010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K2.j0 f10011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10012e;

    public h0(K2.j0 r1, p150gi.c r2) {
            r0 = this;
            r0.f10011d = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f10010c = r2
            int r2 = r1.f10012e
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f10012e = r2
            K2.j0 r2 = r1.f10011d
            r0 = 0
            java.lang.Object r1 = r2.c(r0, r1)
            return r1
    }
}
