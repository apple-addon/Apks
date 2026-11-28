package K2;

/* JADX INFO: renamed from: K2.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3", f = "DataStoreImpl.kt", l = {298, 300}, m = "invokeSuspend")
public final class C1594w extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super kotlin.Pair<? extends K2.k0<java.lang.Object>, ? extends java.lang.Boolean>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Throwable f10116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ K2.C1585m<java.lang.Object> f10118c;

    public C1594w(K2.C1585m<java.lang.Object> r1, kotlin.coroutines.Continuation<? super K2.C1594w> r2) {
            r0 = this;
            r0.f10118c = r1
            r1 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
            r1 = this;
            K2.w r0 = new K2.w
            K2.m<java.lang.Object> r1 = r1.f10118c
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Pair<? extends K2.k0<java.lang.Object>, ? extends java.lang.Boolean>> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            K2.w r0 = (K2.C1594w) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f10117b
            K2.m<java.lang.Object> r2 = r6.f10118c
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L14
            java.lang.Throwable r6 = r6.f10116a
            p020ai.r.b(r7)
            goto L43
        L14:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1c:
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L20
            goto L2e
        L20:
            r7 = move-exception
            goto L31
        L22:
            p020ai.r.b(r7)
            r6.f10117b = r4     // Catch: java.lang.Throwable -> L20
            java.lang.Object r7 = K2.C1585m.f(r2, r4, r6)     // Catch: java.lang.Throwable -> L20
            if (r7 != r0) goto L2e
            goto L3f
        L2e:
            K2.k0 r7 = (K2.k0) r7     // Catch: java.lang.Throwable -> L20
            goto L4f
        L31:
            K2.Y r1 = r2.g()
            r6.f10116a = r7
            r6.f10117b = r3
            java.lang.Integer r6 = r1.getVersion()
            if (r6 != r0) goto L40
        L3f:
            return r0
        L40:
            r5 = r7
            r7 = r6
            r6 = r5
        L43:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            K2.a0 r0 = new K2.a0
            r0.<init>(r7, r6)
            r7 = r0
        L4f:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r7, r6)
            return r0
    }
}
