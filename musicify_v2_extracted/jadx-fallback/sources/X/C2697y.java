package X;

/* JADX INFO: renamed from: X.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.pager.PagerKt$pagerSemantics$performBackwardPaging$1", f = "Pager.kt", l = {560}, m = "invokeSuspend", v = 1)
public final class C2697y extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X.C2677d f25363b;

    public C2697y(X.C2677d r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f25363b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            X.y r1 = new X.y
            X.d r0 = r0.f25363b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            X.y r0 = (X.C2697y) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f25362a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L39
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            r3.f25362a = r2
            float r4 = X.X.f25267a
            X.d r4 = r3.f25363b
            int r1 = r4.l()
            int r1 = r1 - r2
            if (r1 < 0) goto L34
            int r1 = r4.l()
            int r1 = r1 - r2
            java.lang.Object r3 = X.U.g(r4, r1, r3)
            if (r3 != r0) goto L31
            goto L36
        L31:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L36
        L34:
            kotlin.Unit r3 = kotlin.Unit.f62964a
        L36:
            if (r3 != r0) goto L39
            return r0
        L39:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
