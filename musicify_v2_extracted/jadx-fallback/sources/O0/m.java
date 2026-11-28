package O0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.SessionMutex$withSessionCancellingPrevious$2", f = "SessionMutex.kt", l = {61, 63}, m = "invokeSuspend", v = 1)
public final class m extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f14383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.n f14384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.atomic.AtomicReference<O0.l<java.lang.Object>> f14385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f14386e;

    public m(p308oi.l<? super Nj.G, java.lang.Object> r1, java.util.concurrent.atomic.AtomicReference<O0.l<java.lang.Object>> r2, p308oi.p<java.lang.Object, ? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super O0.m> r4) {
            r0 = this;
            kotlin.jvm.internal.n r1 = (kotlin.jvm.internal.n) r1
            r0.f14384c = r1
            r0.f14385d = r2
            gi.i r3 = (p150gi.i) r3
            r0.f14386e = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            O0.m r0 = new O0.m
            java.util.concurrent.atomic.AtomicReference<O0.l<java.lang.Object>> r1 = r3.f14385d
            gi.i r2 = r3.f14386e
            kotlin.jvm.internal.n r3 = r3.f14384c
            r0.<init>(r3, r1, r2, r5)
            r0.f14383b = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O0.m r0 = (O0.m) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f14382a
            java.util.concurrent.atomic.AtomicReference<O0.l<java.lang.Object>> r2 = r8.f14385d
            r3 = 0
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L29
            if (r1 == r5) goto L21
            if (r1 != r4) goto L19
            java.lang.Object r8 = r8.f14383b
            O0.l r8 = (O0.l) r8
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L17
            goto L68
        L17:
            r9 = move-exception
            goto L78
        L19:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L21:
            java.lang.Object r1 = r8.f14383b
            O0.l r1 = (O0.l) r1
            p020ai.r.b(r9)
            goto L58
        L29:
            p020ai.r.b(r9)
            java.lang.Object r9 = r8.f14383b
            Nj.G r9 = (Nj.G) r9
            O0.l r1 = new O0.l
            ei.e r6 = r9.getCoroutineContext()
            Nj.r0 r6 = Nj.C1727u0.k(r6)
            kotlin.jvm.internal.n r7 = r8.f14384c
            java.lang.Object r9 = r7.invoke(r9)
            r1.<init>(r6, r9)
            java.lang.Object r9 = r2.getAndSet(r1)
            O0.l r9 = (O0.l) r9
            if (r9 == 0) goto L58
            Nj.r0 r9 = r9.f14380a
            r8.f14383b = r1
            r8.f14382a = r5
            java.lang.Object r9 = Nj.C1727u0.g(r9, r8)
            if (r9 != r0) goto L58
            goto L66
        L58:
            gi.i r9 = r8.f14386e     // Catch: java.lang.Throwable -> L76
            T r5 = r1.f14381b     // Catch: java.lang.Throwable -> L76
            r8.f14383b = r1     // Catch: java.lang.Throwable -> L76
            r8.f14382a = r4     // Catch: java.lang.Throwable -> L76
            java.lang.Object r9 = r9.invoke(r5, r8)     // Catch: java.lang.Throwable -> L76
            if (r9 != r0) goto L67
        L66:
            return r0
        L67:
            r8 = r1
        L68:
            boolean r0 = r2.compareAndSet(r8, r3)
            if (r0 == 0) goto L6f
            goto L75
        L6f:
            java.lang.Object r0 = r2.get()
            if (r0 == r8) goto L68
        L75:
            return r9
        L76:
            r9 = move-exception
            r8 = r1
        L78:
            boolean r0 = r2.compareAndSet(r8, r3)
            if (r0 != 0) goto L85
            java.lang.Object r0 = r2.get()
            if (r0 != r8) goto L85
            goto L78
        L85:
            throw r9
    }
}
