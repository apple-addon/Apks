package U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.lazy.LazyListState$animateScrollToItem$2", f = "LazyListState.kt", l = {583}, m = "invokeSuspend", v = 1)
public final class I extends p150gi.i implements p308oi.p<O.O0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f21597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U.L f21598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f21599d;

    public I(U.L r1, int r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f21598c = r1
            r0.f21599d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            U.I r0 = new U.I
            int r1 = r2.f21599d
            U.L r2 = r2.f21598c
            r0.<init>(r2, r1, r4)
            r0.f21597b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O.O0 r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            O.O0 r1 = (O.O0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            U.I r0 = (U.I) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f21596a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L3a
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            java.lang.Object r5 = r4.f21597b
            O.O0 r5 = (O.O0) r5
            U.G r1 = new U.G
            U.L r3 = r4.f21598c
            r1.<init>(r5, r3)
            z0.C0 r5 = r3.f21608f
            java.lang.Object r5 = r5.getValue()
            U.z r5 = (U.z) r5
            O1.c r5 = r5.f21731i
            r4.f21596a = r2
            int r2 = r4.f21599d
            r3 = 100
            java.lang.Object r4 = W.n0.a(r1, r2, r3, r5, r4)
            if (r4 != r0) goto L3a
            return r0
        L3a:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
