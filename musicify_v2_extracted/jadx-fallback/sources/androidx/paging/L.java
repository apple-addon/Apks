package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$2", f = "PageFetcherSnapshot.kt", l = {646, 233}, m = "invokeSuspend")
public final class L extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.paging.N.a f32565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Zj.c f32566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.paging.H f32567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.H<java.lang.Object, java.lang.Object> f32569e;

    public L(androidx.paging.H<java.lang.Object, java.lang.Object> r1, kotlin.coroutines.Continuation<? super androidx.paging.L> r2) {
            r0 = this;
            r0.f32569e = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            androidx.paging.L r1 = new androidx.paging.L
            androidx.paging.H<java.lang.Object, java.lang.Object> r0 = r0.f32569e
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            androidx.paging.L r0 = (androidx.paging.L) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f32568d
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r8)
            goto L62
        L10:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L18:
            androidx.paging.H r1 = r7.f32567c
            Zj.c r3 = r7.f32566b
            androidx.paging.N$a r4 = r7.f32565a
            p020ai.r.b(r8)
            goto L3b
        L22:
            p020ai.r.b(r8)
            androidx.paging.H<java.lang.Object, java.lang.Object> r1 = r7.f32569e
            androidx.paging.N$a<Key, Value> r4 = r1.f32522h
            Zj.c r8 = r4.f32592a
            r7.f32565a = r4
            r7.f32566b = r8
            r7.f32567c = r1
            r7.f32568d = r3
            java.lang.Object r3 = r8.a(r7)
            if (r3 != r0) goto L3a
            goto L61
        L3a:
            r3 = r8
        L3b:
            r8 = 0
            androidx.paging.N<Key, Value> r4 = r4.f32593b     // Catch: java.lang.Throwable -> L65
            Pj.c r5 = r4.f32589i     // Catch: java.lang.Throwable -> L65
            Qj.c r5 = com.apple.android.music.library3.Q0.m(r5)     // Catch: java.lang.Throwable -> L65
            T4.U r6 = new T4.U     // Catch: java.lang.Throwable -> L65
            r6.<init>(r4, r8)     // Catch: java.lang.Throwable -> L65
            Qj.y r4 = new Qj.y     // Catch: java.lang.Throwable -> L65
            r4.<init>(r5, r6)     // Catch: java.lang.Throwable -> L65
            r3.b(r8)
            T4.D r3 = T4.D.PREPEND
            r7.f32565a = r8
            r7.f32566b = r8
            r7.f32567c = r8
            r7.f32568d = r2
            java.lang.Object r7 = androidx.paging.H.a(r1, r4, r3, r7)
            if (r7 != r0) goto L62
        L61:
            return r0
        L62:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L65:
            r7 = move-exception
            r3.b(r8)
            throw r7
    }
}
