package X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.pager.PagerState$scrollToPage$2", f = "PagerState.kt", l = {551}, m = "invokeSuspend", v = 1)
public final class V extends p150gi.i implements p308oi.p<O.O0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X.C2677d f25263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f25264c;

    public V(X.C2677d r1, int r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f25263b = r1
            r0.f25264c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            X.V r2 = new X.V
            int r0 = r1.f25264c
            X.d r1 = r1.f25263b
            r2.<init>(r1, r0, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O.O0 r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            O.O0 r1 = (O.O0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            X.V r0 = (X.V) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f25262a
            X.d r2 = r6.f25263b
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            p020ai.r.b(r7)
            goto L23
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L17:
            p020ai.r.b(r7)
            r6.f25262a = r3
            java.lang.Object r7 = r2.i(r6)
            if (r7 != r0) goto L23
            return r0
        L23:
            r7 = 0
            double r0 = (double) r7
            r4 = -4620693217682128896(0xbfe0000000000000, double:-0.5)
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 > 0) goto L32
            r4 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 > 0) goto L32
            goto L37
        L32:
            java.lang.String r0 = "pageOffsetFraction 0.0 is not within the range -0.5 to 0.5"
            R.d.a(r0)
        L37:
            int r6 = r6.f25264c
            int r6 = r2.k(r6)
            r2.v(r7, r6, r3)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
