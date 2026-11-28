package Ta;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationStateKt$snapTo$animationX$1", f = "MetalShaderAnimationState.kt", l = {159}, m = "invokeSuspend")
public final class P extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Float f21228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ta.AbstractC2377b f21229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f21230c;

    public P(java.lang.Float r1, Ta.AbstractC2377b r2, p308oi.a<kotlin.Unit> r3, kotlin.coroutines.Continuation<? super Ta.P> r4) {
            r0 = this;
            r0.f21228a = r1
            r0.f21229b = r2
            r0.f21230c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Ta.P r3 = new Ta.P
            Ta.b r0 = r2.f21229b
            oi.a<kotlin.Unit> r1 = r2.f21230c
            java.lang.Float r2 = r2.f21228a
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Ta.P r0 = (Ta.P) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            Ta.b r2 = r1.f21229b
            Ta.b$c r2 = (Ta.AbstractC2377b.c) r2
            r2.getClass()
            java.lang.String r2 = "b"
            java.lang.String r0 = "snapTo() FAILED, null values"
            int r2 = android.util.Log.e(r2, r0)
            Nj.K.c(r2)
            oi.a<kotlin.Unit> r1 = r1.f21230c
            r1.invoke()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
