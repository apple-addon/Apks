package Pj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.channels.ChannelsKt__ChannelsKt$trySendBlocking$2", f = "Channels.kt", l = {39}, m = "invokeSuspend")
public final class n extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super Pj.l<? extends kotlin.Unit>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f15551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Pj.w<java.lang.Object> f15552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15553d;

    public n(Pj.w<java.lang.Object> r1, java.lang.Object r2, kotlin.coroutines.Continuation<? super Pj.n> r3) {
            r0 = this;
            r0.f15552c = r1
            r0.f15553d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Pj.n r0 = new Pj.n
            Pj.w<java.lang.Object> r1 = r2.f15552c
            java.lang.Object r2 = r2.f15553d
            r0.<init>(r1, r2, r4)
            r0.f15551b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super Pj.l<? extends kotlin.Unit>> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Pj.n r0 = (Pj.n) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f15550a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)     // Catch: java.lang.Throwable -> L2c
            goto L29
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            java.lang.Object r4 = r3.f15551b
            Nj.G r4 = (Nj.G) r4
            Pj.w<java.lang.Object> r4 = r3.f15552c
            java.lang.Object r1 = r3.f15553d
            r3.f15550a = r2     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r3 = r4.I(r1, r3)     // Catch: java.lang.Throwable -> L2c
            if (r3 != r0) goto L29
            return r0
        L29:
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2c
            goto L31
        L2c:
            r3 = move-exception
            ai.q$a r3 = p020ai.r.a(r3)
        L31:
            boolean r4 = r3 instanceof ai.q.a
            if (r4 != 0) goto L38
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L42
        L38:
            java.lang.Throwable r3 = p020ai.q.a(r3)
            Pj.l$a r4 = new Pj.l$a
            r4.<init>(r3)
            r3 = r4
        L42:
            Pj.l r4 = new Pj.l
            r4.<init>(r3)
            return r4
    }
}
