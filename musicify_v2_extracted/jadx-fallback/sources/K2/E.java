package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$updateData$2", f = "DataStoreImpl.kt", l = {169}, m = "invokeSuspend")
public final class E extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f9909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ K2.C1585m<java.lang.Object> f9910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<java.lang.Object, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> f9911d;

    public E(K2.C1585m<java.lang.Object> r1, p308oi.p<java.lang.Object, ? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super K2.E> r3) {
            r0 = this;
            r0.f9910c = r1
            r0.f9911d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            K2.E r0 = new K2.E
            K2.m<java.lang.Object> r1 = r2.f9910c
            oi.p<java.lang.Object, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> r2 = r2.f9911d
            r0.<init>(r1, r2, r4)
            r0.f9909b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            K2.E r0 = (K2.E) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f9908a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r8)
            return r8
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L15:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f9909b
            Nj.G r8 = (Nj.G) r8
            Nj.s r1 = new Nj.s
            r1.<init>()
            K2.m<java.lang.Object> r3 = r7.f9910c
            K2.K r4 = r3.f10054h
            K2.k0 r4 = r4.a()
            K2.Z$a r5 = new K2.Z$a
            oi.p<java.lang.Object, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> r6 = r7.f9911d
            ei.e r8 = r8.getCoroutineContext()
            r5.<init>(r6, r1, r4, r8)
            K2.g0<K2.Z$a<T>> r8 = r3.l
            Pj.c r3 = r8.f9997c
            java.lang.Object r3 = r3.e(r5)
            boolean r4 = r3 instanceof Pj.l.a
            if (r4 == 0) goto L4e
            java.lang.Throwable r7 = Pj.l.a(r3)
            if (r7 != 0) goto L4d
            Pj.p r7 = new Pj.p
            java.lang.String r8 = "Channel was closed normally"
            r7.<init>(r8)
        L4d:
            throw r7
        L4e:
            boolean r3 = r3 instanceof Pj.l.b
            if (r3 != 0) goto L74
            E1.S r3 = r8.f9998d
            java.lang.Object r3 = r3.f3096a
            java.util.concurrent.atomic.AtomicInteger r3 = (java.util.concurrent.atomic.AtomicInteger) r3
            int r3 = r3.getAndIncrement()
            if (r3 != 0) goto L6a
            K2.f0 r3 = new K2.f0
            r4 = 0
            r3.<init>(r8, r4)
            Nj.G r8 = r8.f9995a
            r5 = 3
            Nj.C1699g.c(r8, r4, r4, r3, r5)
        L6a:
            r7.f9908a = r2
            java.lang.Object r7 = r1.O(r7)
            if (r7 != r0) goto L73
            return r0
        L73:
            return r7
        L74:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Check failed."
            r7.<init>(r8)
            throw r7
    }
}
