package X5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "coil.RealImageLoader$enqueue$job$1", f = "RealImageLoader.kt", l = {113}, m = "invokeSuspend")
public final class i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super p178i6.h>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X5.n f25810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p178i6.g f25811c;

    public i(X5.n r1, p178i6.g r2, kotlin.coroutines.Continuation<? super X5.i> r3) {
            r0 = this;
            r0.f25810b = r1
            r0.f25811c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            X5.i r2 = new X5.i
            X5.n r0 = r1.f25810b
            i6.g r1 = r1.f25811c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super p178i6.h> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            X5.i r0 = (X5.i) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f25809a
            X5.n r2 = r4.f25810b
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            p020ai.r.b(r5)
            goto L26
        Lf:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L17:
            p020ai.r.b(r5)
            r4.f25809a = r3
            i6.g r5 = r4.f25811c
            r1 = 0
            java.lang.Object r5 = X5.n.c(r2, r5, r1, r4)
            if (r5 != r0) goto L26
            return r0
        L26:
            r4 = r5
            i6.h r4 = (p178i6.h) r4
            boolean r0 = r4 instanceof p178i6.e
            if (r0 == 0) goto L3c
            D1.v r0 = r2.f25838e
            if (r0 == 0) goto L3c
            i6.e r4 = (p178i6.e) r4
            java.lang.Throwable r4 = r4.f59582c
            r1 = 0
            r2 = 6
            java.lang.String r3 = "RealImageLoader"
            r0.h(r3, r2, r1, r4)
        L3c:
            return r5
    }
}
