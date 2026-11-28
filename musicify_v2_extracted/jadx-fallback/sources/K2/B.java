package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$readState$2", f = "DataStoreImpl.kt", l = {218, 226}, m = "invokeSuspend")
public final class B extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super K2.k0<java.lang.Object>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K2.C1585m<java.lang.Object> f9898b;

    public B(K2.C1585m r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f9898b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            K2.B r1 = new K2.B
            K2.m<java.lang.Object> r0 = r0.f9898b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super K2.k0<java.lang.Object>> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            K2.B r0 = (K2.B) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f9897a
            r2 = 2
            r3 = 1
            K2.m<java.lang.Object> r4 = r5.f9898b
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            p020ai.r.b(r6)
            goto L45
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1a:
            p020ai.r.b(r6)     // Catch: java.lang.Throwable -> L48
            goto L3b
        L1e:
            p020ai.r.b(r6)
            K2.K r6 = r4.f10054h
            K2.k0 r6 = r6.a()
            boolean r6 = r6 instanceof K2.W
            if (r6 == 0) goto L32
            K2.K r5 = r4.f10054h
            K2.k0 r5 = r5.a()
            return r5
        L32:
            r5.f9897a = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r6 = r4.h(r5)     // Catch: java.lang.Throwable -> L48
            if (r6 != r0) goto L3b
            goto L44
        L3b:
            r5.f9897a = r2
            r6 = 0
            java.lang.Object r6 = K2.C1585m.e(r4, r6, r5)
            if (r6 != r0) goto L45
        L44:
            return r0
        L45:
            K2.k0 r6 = (K2.k0) r6
            return r6
        L48:
            r5 = move-exception
            K2.a0 r6 = new K2.a0
            r0 = -1
            r6.<init>(r0, r5)
            return r6
    }
}
