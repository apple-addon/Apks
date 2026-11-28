package M5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.work.ListenableFutureKt$launchFuture$1$2", f = "ListenableFuture.kt", l = {42}, m = "invokeSuspend")
public final class p extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f12278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f12279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ T1.c.a<java.lang.Object> f12280d;

    public p(p308oi.p<? super Nj.G, ? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> r1, T1.c.a<java.lang.Object> r2, kotlin.coroutines.Continuation<? super M5.p> r3) {
            r0 = this;
            gi.i r1 = (p150gi.i) r1
            r0.f12279c = r1
            r0.f12280d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            M5.p r0 = new M5.p
            gi.i r1 = r2.f12279c
            T1.c$a<java.lang.Object> r2 = r2.f12280d
            r0.<init>(r1, r2, r4)
            r0.f12278b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            M5.p r0 = (M5.p) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f12277a
            T1.c$a<java.lang.Object> r2 = r4.f12280d
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 != r3) goto L11
            p020ai.r.b(r5)     // Catch: java.lang.Throwable -> Lf java.util.concurrent.CancellationException -> L33
            goto L2b
        Lf:
            r4 = move-exception
            goto L2f
        L11:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L19:
            p020ai.r.b(r5)
            java.lang.Object r5 = r4.f12278b
            Nj.G r5 = (Nj.G) r5
            gi.i r1 = r4.f12279c     // Catch: java.lang.Throwable -> Lf java.util.concurrent.CancellationException -> L33
            r4.f12277a = r3     // Catch: java.lang.Throwable -> Lf java.util.concurrent.CancellationException -> L33
            java.lang.Object r5 = r1.invoke(r5, r4)     // Catch: java.lang.Throwable -> Lf java.util.concurrent.CancellationException -> L33
            if (r5 != r0) goto L2b
            return r0
        L2b:
            r2.a(r5)     // Catch: java.lang.Throwable -> Lf java.util.concurrent.CancellationException -> L33
            goto L36
        L2f:
            r2.c(r4)
            goto L36
        L33:
            r2.b()
        L36:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
