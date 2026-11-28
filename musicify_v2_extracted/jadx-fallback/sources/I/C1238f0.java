package I;

/* JADX INFO: renamed from: I.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.animation.core.MutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", l = {178, 126}, m = "invokeSuspend", v = 1)
public final class C1238f0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Zj.a f6756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f6757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public I.C1236e0 f6758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f6760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ I.EnumC1232c0 f6761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ I.C1236e0 f6762g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f6763h;

    public C1238f0(I.EnumC1232c0 r1, I.C1236e0 r2, p308oi.l<? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super I.C1238f0> r4) {
            r0 = this;
            r0.f6761f = r1
            r0.f6762g = r2
            gi.i r3 = (p150gi.i) r3
            r0.f6763h = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            I.f0 r0 = new I.f0
            gi.i r1 = r3.f6763h
            I.c0 r2 = r3.f6761f
            I.e0 r3 = r3.f6762g
            r0.<init>(r2, r3, r1, r5)
            r0.f6760e = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            I.f0 r0 = (I.C1238f0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f6759d
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L39
            if (r1 == r3) goto L27
            if (r1 != r2) goto L1f
            java.lang.Object r0 = r9.f6757b
            I.e0 r0 = (I.C1236e0) r0
            Zj.a r1 = r9.f6756a
            java.lang.Object r9 = r9.f6760e
            I.e0$a r9 = (I.C1236e0.a) r9
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L1c
            goto Lb4
        L1c:
            r10 = move-exception
            goto Lcc
        L1f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L27:
            I.e0 r1 = r9.f6758c
            java.lang.Object r3 = r9.f6757b
            oi.l r3 = (p308oi.l) r3
            Zj.a r5 = r9.f6756a
            java.lang.Object r6 = r9.f6760e
            I.e0$a r6 = (I.C1236e0.a) r6
            p020ai.r.b(r10)
            r10 = r1
            r1 = r6
            goto L9f
        L39:
            p020ai.r.b(r10)
            java.lang.Object r10 = r9.f6760e
            Nj.G r10 = (Nj.G) r10
            I.e0$a r1 = new I.e0$a
            ei.e r10 = r10.getCoroutineContext()
            Nj.r0$a r5 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r10 = r10.get(r5)
            kotlin.jvm.internal.l.d(r10)
            Nj.r0 r10 = (Nj.InterfaceC1721r0) r10
            I.c0 r5 = r9.f6761f
            r1.<init>(r5, r10)
        L56:
            I.e0 r10 = r9.f6762g
            java.util.concurrent.atomic.AtomicReference<I.e0$a> r5 = r10.f6739a
            java.lang.Object r6 = r5.get()
            I.e0$a r6 = (I.C1236e0.a) r6
            if (r6 == 0) goto L75
            I.c0 r7 = r1.f6741a
            I.c0 r8 = r6.f6741a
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
            if (r7 == 0) goto Le1
            if (r6 == 0) goto L89
            I.d0 r5 = new I.d0
            java.lang.String r7 = "Mutation interrupted"
            r5.<init>(r7)
            Nj.r0 r6 = r6.f6742b
            r6.a(r5)
        L89:
            r9.f6760e = r1
            Zj.c r5 = r10.f6740b
            r9.f6756a = r5
            gi.i r6 = r9.f6763h
            r9.f6757b = r6
            r9.f6758c = r10
            r9.f6759d = r3
            java.lang.Object r3 = r5.a(r9)
            if (r3 != r0) goto L9e
            goto Laf
        L9e:
            r3 = r6
        L9f:
            r9.f6760e = r1     // Catch: java.lang.Throwable -> Lc7
            r9.f6756a = r5     // Catch: java.lang.Throwable -> Lc7
            r9.f6757b = r10     // Catch: java.lang.Throwable -> Lc7
            r9.f6758c = r4     // Catch: java.lang.Throwable -> Lc7
            r9.f6759d = r2     // Catch: java.lang.Throwable -> Lc7
            java.lang.Object r9 = r3.invoke(r9)     // Catch: java.lang.Throwable -> Lc7
            if (r9 != r0) goto Lb0
        Laf:
            return r0
        Lb0:
            r0 = r10
            r10 = r9
            r9 = r1
            r1 = r5
        Lb4:
            java.util.concurrent.atomic.AtomicReference<I.e0$a> r0 = r0.f6739a     // Catch: java.lang.Throwable -> Ldc
        Lb6:
            boolean r2 = r0.compareAndSet(r9, r4)     // Catch: java.lang.Throwable -> Ldc
            if (r2 == 0) goto Lbd
            goto Lc3
        Lbd:
            java.lang.Object r2 = r0.get()     // Catch: java.lang.Throwable -> Ldc
            if (r2 == r9) goto Lb6
        Lc3:
            r1.b(r4)
            return r10
        Lc7:
            r9 = move-exception
            r0 = r10
            r10 = r9
            r9 = r1
            r1 = r5
        Lcc:
            java.util.concurrent.atomic.AtomicReference<I.e0$a> r0 = r0.f6739a     // Catch: java.lang.Throwable -> Ldc
        Lce:
            boolean r2 = r0.compareAndSet(r9, r4)     // Catch: java.lang.Throwable -> Ldc
            if (r2 != 0) goto Ldb
            java.lang.Object r2 = r0.get()     // Catch: java.lang.Throwable -> Ldc
            if (r2 != r9) goto Ldb
            goto Lce
        Ldb:
            throw r10     // Catch: java.lang.Throwable -> Ldc
        Ldc:
            r9 = move-exception
            r1.b(r4)
            throw r9
        Le1:
            java.lang.Object r7 = r5.get()
            if (r7 == r6) goto L75
            goto L56
    }
}
