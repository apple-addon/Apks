package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageFetcher", f = "PageFetcher.kt", l = {210}, m = "generateNewPagingSource")
public final class I extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.paging.F f20858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.paging.b0 f20859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f20860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.F<java.lang.Object, java.lang.Object> f20861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20862e;

    public I(androidx.paging.F r1, p150gi.c r2) {
            r0 = this;
            r0.f20861d = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f20860c = r2
            int r2 = r1.f20862e
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f20862e = r2
            androidx.paging.F<java.lang.Object, java.lang.Object> r2 = r1.f20861d
            r0 = 0
            java.lang.Object r1 = androidx.paging.F.a(r2, r0, r1)
            return r1
    }
}
