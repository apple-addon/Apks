package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.MutatorMutex$mutateWith$2", f = "MutatorMutex.kt", l = {212, 167}, m = "invokeSuspend", v = 1)
public final class S0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Zj.a f9536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f9537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object f9538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public K.Q0 f9539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f9541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ K.O0 f9542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ K.Q0 f9543h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f9544j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9545k;

    public S0(K.O0 r1, K.Q0 r2, p308oi.p<java.lang.Object, ? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> r3, java.lang.Object r4, kotlin.coroutines.Continuation<? super K.S0> r5) {
            r0 = this;
            r0.f9542g = r1
            r0.f9543h = r2
            gi.i r3 = (p150gi.i) r3
            r0.f9544j = r3
            r0.f9545k = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            K.S0 r0 = new K.S0
            gi.i r3 = r6.f9544j
            K.O0 r1 = r6.f9542g
            K.Q0 r2 = r6.f9543h
            java.lang.Object r4 = r6.f9545k
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r0.f9541f = r7
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            K.S0 r0 = (K.S0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f9540e
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L3e
            if (r1 == r3) goto L27
            if (r1 != r2) goto L1f
            java.lang.Object r0 = r8.f9537b
            K.Q0 r0 = (K.Q0) r0
            Zj.a r1 = r8.f9536a
            java.lang.Object r8 = r8.f9541f
            K.Q0$a r8 = (K.Q0.a) r8
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L1c
            goto L91
        L1c:
            r9 = move-exception
            goto La9
        L1f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L27:
            K.Q0 r1 = r8.f9539d
            java.lang.Object r3 = r8.f9538c
            java.lang.Object r5 = r8.f9537b
            oi.p r5 = (p308oi.p) r5
            Zj.a r6 = r8.f9536a
            java.lang.Object r7 = r8.f9541f
            K.Q0$a r7 = (K.Q0.a) r7
            p020ai.r.b(r9)
            r9 = r6
            r6 = r5
            r5 = r9
            r9 = r1
            r1 = r7
            goto L7a
        L3e:
            p020ai.r.b(r9)
            java.lang.Object r9 = r8.f9541f
            Nj.G r9 = (Nj.G) r9
            K.Q0$a r1 = new K.Q0$a
            ei.e r9 = r9.getCoroutineContext()
            Nj.r0$a r5 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r9 = r9.get(r5)
            kotlin.jvm.internal.l.d(r9)
            Nj.r0 r9 = (Nj.InterfaceC1721r0) r9
            K.O0 r5 = r8.f9542g
            r1.<init>(r5, r9)
            K.Q0 r9 = r8.f9543h
            K.Q0.a(r9, r1)
            r8.f9541f = r1
            Zj.c r5 = r9.f9521b
            r8.f9536a = r5
            gi.i r6 = r8.f9544j
            r8.f9537b = r6
            java.lang.Object r7 = r8.f9545k
            r8.f9538c = r7
            r8.f9539d = r9
            r8.f9540e = r3
            java.lang.Object r3 = r5.a(r8)
            if (r3 != r0) goto L79
            goto L8c
        L79:
            r3 = r7
        L7a:
            r8.f9541f = r1     // Catch: java.lang.Throwable -> La4
            r8.f9536a = r5     // Catch: java.lang.Throwable -> La4
            r8.f9537b = r9     // Catch: java.lang.Throwable -> La4
            r8.f9538c = r4     // Catch: java.lang.Throwable -> La4
            r8.f9539d = r4     // Catch: java.lang.Throwable -> La4
            r8.f9540e = r2     // Catch: java.lang.Throwable -> La4
            java.lang.Object r8 = r6.invoke(r3, r8)     // Catch: java.lang.Throwable -> La4
            if (r8 != r0) goto L8d
        L8c:
            return r0
        L8d:
            r0 = r9
            r9 = r8
            r8 = r1
            r1 = r5
        L91:
            java.util.concurrent.atomic.AtomicReference<K.Q0$a> r0 = r0.f9520a     // Catch: java.lang.Throwable -> Lb9
        L93:
            boolean r2 = r0.compareAndSet(r8, r4)     // Catch: java.lang.Throwable -> Lb9
            if (r2 == 0) goto L9a
            goto La0
        L9a:
            java.lang.Object r2 = r0.get()     // Catch: java.lang.Throwable -> Lb9
            if (r2 == r8) goto L93
        La0:
            r1.b(r4)
            return r9
        La4:
            r8 = move-exception
            r0 = r9
            r9 = r8
            r8 = r1
            r1 = r5
        La9:
            java.util.concurrent.atomic.AtomicReference<K.Q0$a> r0 = r0.f9520a     // Catch: java.lang.Throwable -> Lb9
        Lab:
            boolean r2 = r0.compareAndSet(r8, r4)     // Catch: java.lang.Throwable -> Lb9
            if (r2 != 0) goto Lb8
            java.lang.Object r2 = r0.get()     // Catch: java.lang.Throwable -> Lb9
            if (r2 != r8) goto Lb8
            goto Lab
        Lb8:
            throw r9     // Catch: java.lang.Throwable -> Lb9
        Lb9:
            r8 = move-exception
            r1.b(r4)
            throw r8
    }
}
