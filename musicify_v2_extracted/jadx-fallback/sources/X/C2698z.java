package X;

/* JADX INFO: renamed from: X.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.pager.PagerKt$pagerSemantics$performForwardPaging$1", f = "Pager.kt", l = {551}, m = "invokeSuspend", v = 1)
public final class C2698z extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X.C2677d f25365b;

    public C2698z(X.C2677d r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f25365b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            X.z r1 = new X.z
            X.d r0 = r0.f25365b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            X.z r0 = (X.C2698z) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f25364a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L3d
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            r4.f25364a = r2
            float r5 = X.X.f25267a
            X.d r5 = r4.f25365b
            int r1 = r5.l()
            int r1 = r1 + r2
            int r3 = r5.o()
            if (r1 >= r3) goto L38
            int r1 = r5.l()
            int r1 = r1 + r2
            java.lang.Object r4 = X.U.g(r5, r1, r4)
            if (r4 != r0) goto L35
            goto L3a
        L35:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            goto L3a
        L38:
            kotlin.Unit r4 = kotlin.Unit.f62964a
        L3a:
            if (r4 != r0) goto L3d
            return r0
        L3d:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
