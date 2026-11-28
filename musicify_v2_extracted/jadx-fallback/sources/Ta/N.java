package Ta;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationStateKt$snapTo$2", f = "MetalShaderAnimationState.kt", l = {177, 178}, m = "invokeSuspend")
public final class N extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f21220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Nj.J0 f21221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Nj.J0 f21222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f21223e;

    public N(java.util.ArrayList r1, Nj.J0 r2, Nj.J0 r3, p308oi.a r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f21220b = r1
            r0.f21221c = r2
            r0.f21222d = r3
            r0.f21223e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            Ta.N r0 = new Ta.N
            Nj.J0 r3 = r6.f21222d
            oi.a<kotlin.Unit> r4 = r6.f21223e
            java.util.ArrayList r1 = r6.f21220b
            Nj.J0 r2 = r6.f21221c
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
            Ta.N r0 = (Ta.N) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            r1 = 2
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r6.f21219a
            Nj.J0 r4 = r6.f21222d
            if (r3 == 0) goto L1e
            if (r3 == r0) goto L1a
            if (r3 != r1) goto L12
            p020ai.r.b(r7)
            goto L47
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            p020ai.r.b(r7)
            goto L3e
        L1e:
            p020ai.r.b(r7)
            Nj.J0 r7 = r6.f21221c
            Nj.r0[] r3 = new Nj.InterfaceC1721r0[r1]
            r5 = 0
            r3[r5] = r7
            r3[r0] = r4
            java.util.List r3 = p042bi.o.t(r3)
            java.util.Collection r3 = (java.util.Collection) r3
            java.util.ArrayList r5 = r6.f21220b
            r5.addAll(r3)
            r6.f21219a = r0
            java.lang.Object r7 = r7.L(r6)
            if (r7 != r2) goto L3e
            goto L46
        L3e:
            r6.f21219a = r1
            java.lang.Object r7 = r4.L(r6)
            if (r7 != r2) goto L47
        L46:
            return r2
        L47:
            oi.a<kotlin.Unit> r6 = r6.f21223e
            r6.invoke()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
