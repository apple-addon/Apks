package Ta;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationStateKt$snapTo$animationY$1", f = "MetalShaderAnimationState.kt", l = {168}, m = "invokeSuspend")
public final class Q extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Float f21232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ta.AbstractC2377b f21233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f21234d;

    public Q(java.lang.Float r1, Ta.AbstractC2377b r2, p308oi.a<kotlin.Unit> r3, kotlin.coroutines.Continuation<? super Ta.Q> r4) {
            r0 = this;
            r0.f21232b = r1
            r0.f21233c = r2
            r0.f21234d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Ta.Q r3 = new Ta.Q
            Ta.b r0 = r2.f21233c
            oi.a<kotlin.Unit> r1 = r2.f21234d
            java.lang.Float r2 = r2.f21232b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Ta.Q r0 = (Ta.Q) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f21231a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L38
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            java.lang.Float r4 = r3.f21232b
            if (r4 == 0) goto L2d
            Ta.b r1 = r3.f21233c
            Ta.b$c r1 = (Ta.AbstractC2377b.c) r1
            I.c<java.lang.Float, I.o> r1 = r1.f21265c
            if (r1 == 0) goto L2d
            r3.f21231a = r2
            java.lang.Object r4 = r1.e(r4, r3)
            if (r4 != r0) goto L38
            return r0
        L2d:
            java.lang.String r4 = "b"
            java.lang.String r0 = "snapTo() FAILED, null values"
            int r4 = android.util.Log.e(r4, r0)
            Nj.K.c(r4)
        L38:
            oi.a<kotlin.Unit> r3 = r3.f21234d
            r3.invoke()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
