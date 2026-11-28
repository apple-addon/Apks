package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageEvent$StaticList", f = "PageEvent.kt", l = {48}, m = "map")
public final class E<R> extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.paging.C.d f32481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p308oi.p f32482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.Collection f32483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.Iterator f32484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.util.Collection f32485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f32486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.C.d<java.lang.Object> f32487g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32488h;

    public E(androidx.paging.C.d r1, p150gi.c r2) {
            r0 = this;
            r0.f32487g = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f32486f = r2
            int r2 = r1.f32488h
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f32488h = r2
            androidx.paging.C$d<java.lang.Object> r2 = r1.f32487g
            r0 = 0
            java.lang.Object r1 = r2.a(r0, r1)
            return r1
    }
}
