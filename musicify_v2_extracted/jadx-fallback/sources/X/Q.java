package X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.pager.PagerState$animateScrollToPage$3", f = "PagerState.kt", l = {672}, m = "invokeSuspend", v = 1)
public final class Q extends p150gi.i implements p308oi.p<O.O0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f25215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ X.U f25216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f25217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f25218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ I.InterfaceC1249l<java.lang.Float> f25219f;

    public Q(X.U r1, int r2, float r3, I.InterfaceC1249l<java.lang.Float> r4, kotlin.coroutines.Continuation<? super X.Q> r5) {
            r0 = this;
            r0.f25216c = r1
            r0.f25217d = r2
            r0.f25218e = r3
            r0.f25219f = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            X.Q r0 = new X.Q
            float r3 = r6.f25218e
            I.l<java.lang.Float> r4 = r6.f25219f
            X.U r1 = r6.f25216c
            int r2 = r6.f25217d
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r0.f25215b = r7
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O.O0 r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            O.O0 r1 = (O.O0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            X.Q r0 = (X.Q) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f25214a
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Le
            p020ai.r.b(r10)
            goto L9e
        Le:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L16:
            p020ai.r.b(r10)
            java.lang.Object r10 = r9.f25215b
            O.O0 r10 = (O.O0) r10
            X.N r1 = new X.N
            X.U r3 = r9.f25216c
            r1.<init>(r10, r3)
            r9.f25214a = r2
            float r10 = X.X.f25267a
            java.lang.Integer r10 = new java.lang.Integer
            int r4 = r9.f25217d
            r10.<init>(r4)
            int r10 = r10.intValue()
            int r10 = r3.k(r10)
            z0.A0 r5 = r3.f25249s
            r5.f(r10)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            int r10 = r3.f25236e
            if (r4 <= r10) goto L44
            r10 = r2
            goto L45
        L44:
            r10 = 0
        L45:
            int r5 = r1.a()
            int r6 = r3.f25236e
            int r5 = r5 - r6
            int r5 = r5 + r2
            if (r10 == 0) goto L55
            int r2 = r1.a()
            if (r4 > r2) goto L5b
        L55:
            if (r10 != 0) goto L7a
            int r2 = r3.f25236e
            if (r4 >= r2) goto L7a
        L5b:
            int r2 = r3.f25236e
            int r2 = r4 - r2
            int r2 = java.lang.Math.abs(r2)
            r6 = 3
            if (r2 < r6) goto L7a
            if (r10 == 0) goto L70
            int r10 = r4 - r5
            int r2 = r3.f25236e
            if (r10 >= r2) goto L77
            r10 = r2
            goto L77
        L70:
            int r5 = r5 + r4
            int r10 = r3.f25236e
            if (r5 <= r10) goto L76
            goto L77
        L76:
            r10 = r5
        L77:
            r1.d(r10)
        L7a:
            int r10 = r1.b(r4)
            float r10 = (float) r10
            float r2 = r9.f25218e
            float r4 = r10 + r2
            kotlin.jvm.internal.C r10 = new kotlin.jvm.internal.C
            r10.<init>()
            Ta.c0 r6 = new Ta.c0
            r6.<init>(r10, r1)
            r3 = 0
            I.l<java.lang.Float> r5 = r9.f25219f
            r8 = 4
            r7 = r9
            java.lang.Object r9 = I.C1269v0.c(r3, r4, r5, r6, r7, r8)
            if (r9 != r0) goto L99
            goto L9b
        L99:
            kotlin.Unit r9 = kotlin.Unit.f62964a
        L9b:
            if (r9 != r0) goto L9e
            return r0
        L9e:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
