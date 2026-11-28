package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.MutatorMutex$mutate$2", f = "MutatorMutex.kt", l = {212, 127}, m = "invokeSuspend", v = 1)
public final class R0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Zj.a f9524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f9525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public K.Q0 f9526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f9528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ K.O0 f9529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ K.Q0 f9530g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f9531h;

    public R0(K.O0 r1, K.Q0 r2, p308oi.l<? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super K.R0> r4) {
            r0 = this;
            r0.f9529f = r1
            r0.f9530g = r2
            gi.i r3 = (p150gi.i) r3
            r0.f9531h = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            K.R0 r0 = new K.R0
            gi.i r1 = r3.f9531h
            K.O0 r2 = r3.f9529f
            K.Q0 r3 = r3.f9530g
            r0.<init>(r2, r3, r1, r5)
            r0.f9528e = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            K.R0 r0 = (K.R0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f9527d
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L39
            if (r1 == r3) goto L27
            if (r1 != r2) goto L1f
            java.lang.Object r0 = r7.f9525b
            K.Q0 r0 = (K.Q0) r0
            Zj.a r1 = r7.f9524a
            java.lang.Object r7 = r7.f9528e
            K.Q0$a r7 = (K.Q0.a) r7
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L1c
            goto L86
        L1c:
            r8 = move-exception
            goto L9e
        L1f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L27:
            K.Q0 r1 = r7.f9526c
            java.lang.Object r3 = r7.f9525b
            oi.l r3 = (p308oi.l) r3
            Zj.a r5 = r7.f9524a
            java.lang.Object r6 = r7.f9528e
            K.Q0$a r6 = (K.Q0.a) r6
            p020ai.r.b(r8)
            r8 = r1
            r1 = r6
            goto L71
        L39:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f9528e
            Nj.G r8 = (Nj.G) r8
            K.Q0$a r1 = new K.Q0$a
            ei.e r8 = r8.getCoroutineContext()
            Nj.r0$a r5 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r8 = r8.get(r5)
            kotlin.jvm.internal.l.d(r8)
            Nj.r0 r8 = (Nj.InterfaceC1721r0) r8
            K.O0 r5 = r7.f9529f
            r1.<init>(r5, r8)
            K.Q0 r8 = r7.f9530g
            K.Q0.a(r8, r1)
            r7.f9528e = r1
            Zj.c r5 = r8.f9521b
            r7.f9524a = r5
            gi.i r6 = r7.f9531h
            r7.f9525b = r6
            r7.f9526c = r8
            r7.f9527d = r3
            java.lang.Object r3 = r5.a(r7)
            if (r3 != r0) goto L70
            goto L81
        L70:
            r3 = r6
        L71:
            r7.f9528e = r1     // Catch: java.lang.Throwable -> L99
            r7.f9524a = r5     // Catch: java.lang.Throwable -> L99
            r7.f9525b = r8     // Catch: java.lang.Throwable -> L99
            r7.f9526c = r4     // Catch: java.lang.Throwable -> L99
            r7.f9527d = r2     // Catch: java.lang.Throwable -> L99
            java.lang.Object r7 = r3.invoke(r7)     // Catch: java.lang.Throwable -> L99
            if (r7 != r0) goto L82
        L81:
            return r0
        L82:
            r0 = r8
            r8 = r7
            r7 = r1
            r1 = r5
        L86:
            java.util.concurrent.atomic.AtomicReference<K.Q0$a> r0 = r0.f9520a     // Catch: java.lang.Throwable -> Lae
        L88:
            boolean r2 = r0.compareAndSet(r7, r4)     // Catch: java.lang.Throwable -> Lae
            if (r2 == 0) goto L8f
            goto L95
        L8f:
            java.lang.Object r2 = r0.get()     // Catch: java.lang.Throwable -> Lae
            if (r2 == r7) goto L88
        L95:
            r1.b(r4)
            return r8
        L99:
            r7 = move-exception
            r0 = r8
            r8 = r7
            r7 = r1
            r1 = r5
        L9e:
            java.util.concurrent.atomic.AtomicReference<K.Q0$a> r0 = r0.f9520a     // Catch: java.lang.Throwable -> Lae
        La0:
            boolean r2 = r0.compareAndSet(r7, r4)     // Catch: java.lang.Throwable -> Lae
            if (r2 != 0) goto Lad
            java.lang.Object r2 = r0.get()     // Catch: java.lang.Throwable -> Lae
            if (r2 != r7) goto Lad
            goto La0
        Lad:
            throw r8     // Catch: java.lang.Throwable -> Lae
        Lae:
            r7 = move-exception
            r1.b(r4)
            throw r7
    }
}
