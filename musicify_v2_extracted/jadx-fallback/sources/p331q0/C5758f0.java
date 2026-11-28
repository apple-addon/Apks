package p331q0;

/* JADX INFO: renamed from: q0.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material.InternalMutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", l = {180, 103}, m = "invokeSuspend", v = 1)
public final class C5758f0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Zj.a f69165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f69166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p331q0.C5756e0 f69167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f69168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f69169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ K.O0 f69170f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p331q0.C5756e0 f69171g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f69172h;

    public C5758f0(K.O0 r1, p331q0.C5756e0 r2, p308oi.l<? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super p331q0.C5758f0> r4) {
            r0 = this;
            r0.f69170f = r1
            r0.f69171g = r2
            gi.i r3 = (p150gi.i) r3
            r0.f69172h = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            q0.f0 r0 = new q0.f0
            gi.i r1 = r3.f69172h
            K.O0 r2 = r3.f69170f
            q0.e0 r3 = r3.f69171g
            r0.<init>(r2, r3, r1, r5)
            r0.f69169e = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            q0.f0 r0 = (p331q0.C5758f0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f69168d
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L39
            if (r1 == r4) goto L27
            if (r1 != r3) goto L1f
            java.lang.Object r0 = r9.f69166b
            q0.e0 r0 = (p331q0.C5756e0) r0
            Zj.a r1 = r9.f69165a
            java.lang.Object r9 = r9.f69169e
            q0.e0$a r9 = (p331q0.C5756e0.a) r9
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
            q0.e0 r1 = r9.f69167c
            java.lang.Object r4 = r9.f69166b
            oi.l r4 = (p308oi.l) r4
            Zj.a r5 = r9.f69165a
            java.lang.Object r6 = r9.f69169e
            q0.e0$a r6 = (p331q0.C5756e0.a) r6
            p020ai.r.b(r10)
            r10 = r1
            r1 = r6
            goto L98
        L39:
            p020ai.r.b(r10)
            java.lang.Object r10 = r9.f69169e
            Nj.G r10 = (Nj.G) r10
            q0.e0$a r1 = new q0.e0$a
            ei.e r10 = r10.getCoroutineContext()
            Nj.r0$a r5 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r10 = r10.get(r5)
            kotlin.jvm.internal.l.d(r10)
            Nj.r0 r10 = (Nj.InterfaceC1721r0) r10
            K.O0 r5 = r9.f69170f
            r1.<init>(r5, r10)
        L56:
            q0.e0 r10 = r9.f69171g
            java.util.concurrent.atomic.AtomicReference<q0.e0$a> r5 = r10.f69140a
            java.lang.Object r6 = r5.get()
            q0.e0$a r6 = (p331q0.C5756e0.a) r6
            if (r6 == 0) goto L75
            K.O0 r7 = r1.f69142a
            K.O0 r8 = r6.f69142a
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
            Nj.r0 r5 = r6.f69143b
            r5.a(r2)
        L82:
            r9.f69169e = r1
            Zj.c r5 = r10.f69141b
            r9.f69165a = r5
            gi.i r6 = r9.f69172h
            r9.f69166b = r6
            r9.f69167c = r10
            r9.f69168d = r4
            java.lang.Object r4 = r5.a(r9)
            if (r4 != r0) goto L97
            goto La8
        L97:
            r4 = r6
        L98:
            r9.f69169e = r1     // Catch: java.lang.Throwable -> Lc0
            r9.f69165a = r5     // Catch: java.lang.Throwable -> Lc0
            r9.f69166b = r10     // Catch: java.lang.Throwable -> Lc0
            r9.f69167c = r2     // Catch: java.lang.Throwable -> Lc0
            r9.f69168d = r3     // Catch: java.lang.Throwable -> Lc0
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
            java.util.concurrent.atomic.AtomicReference<q0.e0$a> r0 = r0.f69140a     // Catch: java.lang.Throwable -> Ld5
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
            java.util.concurrent.atomic.AtomicReference<q0.e0$a> r0 = r0.f69140a     // Catch: java.lang.Throwable -> Ld5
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
