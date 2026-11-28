package T4;

/* JADX INFO: renamed from: T4.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.FlattenedPageController", f = "CachedPageEventFlow.kt", l = {287}, m = "getStateAsEvents")
public final class C2368s extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.paging.C2938k f21067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Zj.c f21068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f21069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.C2938k<java.lang.Object> f21070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21071e;

    public C2368s(androidx.paging.C2938k r1, p150gi.c r2) {
            r0 = this;
            r0.f21070d = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f21069c = r2
            int r2 = r1.f21071e
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f21071e = r2
            androidx.paging.k<java.lang.Object> r2 = r1.f21070d
            java.io.Serializable r1 = r2.a(r1)
            return r1
    }
}
