package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$updateScrollState$1", f = "TextFieldCoreModifier.kt", l = {504, 510}, m = "invokeSuspend", v = 1)
public final class S0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p233l0.P0 f63104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f63105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f63106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ U0.d f63107e;

    public S0(p233l0.P0 r1, float r2, boolean r3, U0.d r4, kotlin.coroutines.Continuation<? super p233l0.S0> r5) {
            r0 = this;
            r0.f63104b = r1
            r0.f63105c = r2
            r0.f63106d = r3
            r0.f63107e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            l0.S0 r0 = new l0.S0
            boolean r3 = r6.f63106d
            U0.d r4 = r6.f63107e
            l0.P0 r1 = r6.f63104b
            float r2 = r6.f63105c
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
            l0.S0 r0 = (p233l0.S0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f63103a
            l0.P0 r2 = r7.f63104b
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            p020ai.r.b(r8)
            goto L62
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1a:
            p020ai.r.b(r8)
            goto L4f
        L1e:
            p020ai.r.b(r8)
            K.p1 r8 = r2.f63083Z
            float r1 = p233l0.M0.f63067a
            float r1 = r7.f63105c
            boolean r5 = java.lang.Float.isNaN(r1)
            if (r5 != 0) goto L46
            boolean r5 = java.lang.Float.isInfinite(r1)
            if (r5 == 0) goto L34
            goto L46
        L34:
            r5 = 0
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 <= 0) goto L40
            double r5 = (double) r1
            double r5 = java.lang.Math.ceil(r5)
        L3e:
            float r1 = (float) r5
            goto L46
        L40:
            double r5 = (double) r1
            double r5 = java.lang.Math.floor(r5)
            goto L3e
        L46:
            r7.f63103a = r4
            java.lang.Object r8 = D1.c.w(r8, r1, r7)
            if (r8 != r0) goto L4f
            goto L61
        L4f:
            boolean r8 = r7.f63106d
            if (r8 == 0) goto L62
            l0.l1 r8 = r2.f63078U
            Y.d r8 = r8.f63322g
            r7.f63103a = r3
            U0.d r1 = r7.f63107e
            java.lang.Object r7 = r8.a(r1, r7)
            if (r7 != r0) goto L62
        L61:
            return r0
        L62:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
