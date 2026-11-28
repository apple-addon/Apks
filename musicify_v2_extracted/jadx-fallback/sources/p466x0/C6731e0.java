package p466x0;

/* JADX INFO: renamed from: x0.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material3.internal.InternalMutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", l = {179, 103}, m = "invokeSuspend")
public final class C6731e0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Zj.a f82601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f82602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p466x0.C6729d0 f82603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f82604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f82605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ K.O0 f82606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p466x0.C6729d0 f82607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f82608h;

    public C6731e0(K.O0 r1, p466x0.C6729d0 r2, p308oi.l<? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super p466x0.C6731e0> r4) {
            r0 = this;
            r0.f82606f = r1
            r0.f82607g = r2
            gi.i r3 = (p150gi.i) r3
            r0.f82608h = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            x0.e0 r0 = new x0.e0
            gi.i r1 = r3.f82608h
            K.O0 r2 = r3.f82606f
            x0.d0 r3 = r3.f82607g
            r0.<init>(r2, r3, r1, r5)
            r0.f82605e = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            x0.e0 r0 = (p466x0.C6731e0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f82604d
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L39
            if (r1 == r4) goto L27
            if (r1 != r3) goto L1f
            java.lang.Object r0 = r9.f82602b
            x0.d0 r0 = (p466x0.C6729d0) r0
            Zj.a r1 = r9.f82601a
            java.lang.Object r9 = r9.f82605e
            x0.d0$a r9 = (p466x0.C6729d0.a) r9
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L1c
            goto Lad
        L1c:
            r10 = move-exception
            goto Lc5
        L1f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L27:
            x0.d0 r1 = r9.f82603c
            java.lang.Object r4 = r9.f82602b
            oi.l r4 = (p308oi.l) r4
            Zj.a r5 = r9.f82601a
            java.lang.Object r6 = r9.f82605e
            x0.d0$a r6 = (p466x0.C6729d0.a) r6
            p020ai.r.b(r10)
            r10 = r1
            r1 = r6
            goto L98
        L39:
            p020ai.r.b(r10)
            java.lang.Object r10 = r9.f82605e
            Nj.G r10 = (Nj.G) r10
            x0.d0$a r1 = new x0.d0$a
            ei.e r10 = r10.getCoroutineContext()
            Nj.r0$a r5 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r10 = r10.get(r5)
            kotlin.jvm.internal.l.d(r10)
            Nj.r0 r10 = (Nj.InterfaceC1721r0) r10
            K.O0 r5 = r9.f82606f
            r1.<init>(r5, r10)
        L56:
            x0.d0 r10 = r9.f82607g
            java.util.concurrent.atomic.AtomicReference<x0.d0$a> r5 = r10.f82593a
            java.lang.Object r6 = r5.get()
            x0.d0$a r6 = (p466x0.C6729d0.a) r6
            if (r6 == 0) goto L75
            K.O0 r7 = r1.f82595a
            K.O0 r8 = r6.f82595a
            int r7 = r7.compareTo(r8)
            if (r7 < 0) goto L6d
            goto L75
        L6d:
            java.util.concurrent.CancellationException r9 = new java.util.concurrent.CancellationException
            java.lang.String r10 = "Current mutation had a higher priority"
            r9.<init>(r10)
            throw r9
        L75:
            boolean r7 = r5.compareAndSet(r6, r1)
            if (r7 == 0) goto Lda
            if (r6 == 0) goto L82
            Nj.r0 r5 = r6.f82596b
            r5.a(r2)
        L82:
            r9.f82605e = r1
            Zj.c r5 = r10.f82594b
            r9.f82601a = r5
            gi.i r6 = r9.f82608h
            r9.f82602b = r6
            r9.f82603c = r10
            r9.f82604d = r4
            java.lang.Object r4 = r5.a(r9)
            if (r4 != r0) goto L97
            goto La8
        L97:
            r4 = r6
        L98:
            r9.f82605e = r1     // Catch: java.lang.Throwable -> Lc0
            r9.f82601a = r5     // Catch: java.lang.Throwable -> Lc0
            r9.f82602b = r10     // Catch: java.lang.Throwable -> Lc0
            r9.f82603c = r2     // Catch: java.lang.Throwable -> Lc0
            r9.f82604d = r3     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r9 = r4.invoke(r9)     // Catch: java.lang.Throwable -> Lc0
            if (r9 != r0) goto La9
        La8:
            return r0
        La9:
            r0 = r10
            r10 = r9
            r9 = r1
            r1 = r5
        Lad:
            java.util.concurrent.atomic.AtomicReference<x0.d0$a> r0 = r0.f82593a     // Catch: java.lang.Throwable -> Ld5
        Laf:
            boolean r3 = r0.compareAndSet(r9, r2)     // Catch: java.lang.Throwable -> Ld5
            if (r3 == 0) goto Lb6
            goto Lbc
        Lb6:
            java.lang.Object r3 = r0.get()     // Catch: java.lang.Throwable -> Ld5
            if (r3 == r9) goto Laf
        Lbc:
            r1.b(r2)
            return r10
        Lc0:
            r9 = move-exception
            r0 = r10
            r10 = r9
            r9 = r1
            r1 = r5
        Lc5:
            java.util.concurrent.atomic.AtomicReference<x0.d0$a> r0 = r0.f82593a     // Catch: java.lang.Throwable -> Ld5
        Lc7:
            boolean r3 = r0.compareAndSet(r9, r2)     // Catch: java.lang.Throwable -> Ld5
            if (r3 != 0) goto Ld4
            java.lang.Object r3 = r0.get()     // Catch: java.lang.Throwable -> Ld5
            if (r3 != r9) goto Ld4
            goto Lc7
        Ld4:
            throw r10     // Catch: java.lang.Throwable -> Ld5
        Ld5:
            r9 = move-exception
            r1.b(r2)
            throw r9
        Lda:
            java.lang.Object r7 = r5.get()
            if (r7 == r6) goto L75
            goto L56
    }
}
