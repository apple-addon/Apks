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
    public /* synthetic */ Object f20885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.H<Object, Object> f20886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20887f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(androidx.paging.H h3, p150gi.c cVar) {
        super(cVar);
        this.f20886e = h3;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f20885d = obj;
        this.f20887f |= Integer.MIN_VALUE;
        return this.f20886e.e(this);
    }
}
