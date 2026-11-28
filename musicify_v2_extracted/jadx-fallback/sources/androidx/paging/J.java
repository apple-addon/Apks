package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4$1", f = "PageFetcherSnapshot.kt", l = {646, 658, 125, 669, 128, 680, 692, 125, 703, 128, 714, 726, 125, 737, 128, 748}, m = "emit")
public final class J extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f32550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f32551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object f32552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Object f32553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.Object f32554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.Object f32555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.Object f32556g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.paging.H f32557h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f32558j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.I.c.a<java.lang.Object> f32559k;
    public int l;

    public J(androidx.paging.I.c.a<java.lang.Object> r1, kotlin.coroutines.Continuation<? super androidx.paging.J> r2) {
            r0 = this;
            r0.f32559k = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f32558j = r2
            int r2 = r1.l
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.l = r2
            androidx.paging.I$c$a<java.lang.Object> r2 = r1.f32559k
            java.lang.Object r1 = r2.c(r1)
            return r1
    }
}
