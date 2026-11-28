package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageFetcherSnapshot", f = "PageFetcherSnapshot.kt", l = {646, 284, 290, 667, 688, 326, 709, 730, 354}, m = "doInitialLoad")
public final class Q extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.paging.H f20888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f20889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object f20890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Zj.c f20891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f20892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.H<java.lang.Object, java.lang.Object> f20893f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20894g;

    public Q(androidx.paging.H r1, p150gi.c r2) {
            r0 = this;
            r0.f20893f = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f20892e = r2
            int r2 = r1.f20894g
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f20894g = r2
            androidx.paging.H<java.lang.Object, java.lang.Object> r2 = r1.f20893f
            java.lang.Object r1 = r2.f(r1)
            return r1
    }
}
