package androidx.paging;

/* JADX INFO: renamed from: androidx.paging.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.ContiguousPagedList$deferBoundaryCallbacks$1", f = "ContiguousPagedList.jvm.kt", l = {}, m = "invokeSuspend")
public final class C2933f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f32721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.C2934g<java.lang.Object, java.lang.Object> f32722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f32723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f32724d;

    public C2933f(boolean r1, androidx.paging.C2934g<java.lang.Object, java.lang.Object> r2, boolean r3, boolean r4, kotlin.coroutines.Continuation<? super androidx.paging.C2933f> r5) {
            r0 = this;
            r0.f32721a = r1
            r0.f32722b = r2
            r0.f32723c = r3
            r0.f32724d = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            androidx.paging.f r0 = new androidx.paging.f
            boolean r3 = r6.f32723c
            boolean r4 = r6.f32724d
            boolean r1 = r6.f32721a
            androidx.paging.g<java.lang.Object, java.lang.Object> r2 = r6.f32722b
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            androidx.paging.f r0 = (androidx.paging.C2933f) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r3)
            boolean r3 = r2.f32721a
            androidx.paging.g<java.lang.Object, java.lang.Object> r0 = r2.f32722b
            if (r3 == 0) goto L10
            androidx.paging.T$a<V> r3 = r0.f32738x
            r3.c()
        L10:
            boolean r3 = r2.f32723c
            r1 = 1
            if (r3 == 0) goto L17
            r0.f32731M = r1
        L17:
            boolean r2 = r2.f32724d
            if (r2 == 0) goto L1d
            r0.f32732Q = r1
        L1d:
            int r2 = androidx.paging.C2934g.f32728Y
            r2 = 0
            r0.I(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
