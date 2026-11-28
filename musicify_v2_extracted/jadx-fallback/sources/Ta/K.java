package Ta;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationStateKt$launchAnimateTo$1", f = "MetalShaderAnimationState.kt", l = {203}, m = "invokeSuspend")
public final class K extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f21212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f21213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I.InterfaceC1249l<java.lang.Float> f21214d;

    public K(I.C1231c<java.lang.Float, I.C1255o> r1, float r2, I.InterfaceC1249l<java.lang.Float> r3, kotlin.coroutines.Continuation<? super Ta.K> r4) {
            r0 = this;
            r0.f21212b = r1
            r0.f21213c = r2
            r0.f21214d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Ta.K r3 = new Ta.K
            float r0 = r2.f21213c
            I.l<java.lang.Float> r1 = r2.f21214d
            I.c<java.lang.Float, I.o> r2 = r2.f21212b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Ta.K r0 = (Ta.K) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f21211a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r8)
            goto L31
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L15:
            p020ai.r.b(r8)
            r8 = r2
            java.lang.Float r2 = new java.lang.Float
            float r1 = r7.f21213c
            r2.<init>(r1)
            r7.f21211a = r8
            r4 = 0
            r6 = 12
            I.c<java.lang.Float, I.o> r1 = r7.f21212b
            I.l<java.lang.Float> r3 = r7.f21214d
            r5 = r7
            java.lang.Object r7 = I.C1231c.c(r1, r2, r3, r4, r5, r6)
            if (r7 != r0) goto L31
            return r0
        L31:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
