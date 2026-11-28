package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageFetcherSnapshot", f = "PageFetcherSnapshot.kt", l = {646}, m = "currentPagingState")
public final class P extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.paging.H f20882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.paging.N.a f20883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Zj.c f20884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f20885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.H<java.lang.Object, java.lang.Object> f20886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20887f;

    public P(androidx.paging.H r1, p150gi.c r2) {
            r0 = this;
            r0.f20886e = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f20885d = r2
            int r2 = r1.f20887f
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f20887f = r2
            androidx.paging.H<java.lang.Object, java.lang.Object> r2 = r1.f20886e
            java.lang.Object r1 = r2.e(r1)
            return r1
    }
}
