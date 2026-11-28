package Ta;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationStateKt$animateTo$1", f = "MetalShaderAnimationState.kt", l = {119}, m = "invokeSuspend")
public final class H extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Float f21200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.InterfaceC1249l<java.lang.Float> f21201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ta.AbstractC2377b f21202c;

    public H(java.lang.Float r1, I.InterfaceC1249l<java.lang.Float> r2, Ta.AbstractC2377b r3, kotlin.coroutines.Continuation<? super Ta.H> r4) {
            r0 = this;
            r0.f21200a = r1
            r0.f21201b = r2
            r0.f21202c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Ta.H r3 = new Ta.H
            I.l<java.lang.Float> r0 = r2.f21201b
            Ta.b r1 = r2.f21202c
            java.lang.Float r2 = r2.f21200a
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Ta.H r0 = (Ta.H) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            java.lang.Float r2 = r1.f21200a
            if (r2 == 0) goto L14
            I.l<java.lang.Float> r2 = r1.f21201b
            if (r2 == 0) goto L14
            Ta.b r1 = r1.f21202c
            Ta.b$c r1 = (Ta.AbstractC2377b.c) r1
            r1.getClass()
        L14:
            java.lang.String r1 = "b"
            java.lang.String r2 = "animateTo() FAILED, null values"
            int r1 = android.util.Log.e(r1, r2)
            Nj.K.c(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
