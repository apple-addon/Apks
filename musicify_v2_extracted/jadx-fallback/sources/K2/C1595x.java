package K2;

/* JADX INFO: renamed from: K2.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4", f = "DataStoreImpl.kt", l = {306, 309}, m = "invokeSuspend")
public final class C1595x extends p150gi.i implements p308oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Pair<? extends K2.k0<java.lang.Object>, ? extends java.lang.Boolean>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Throwable f10119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ boolean f10121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K2.C1585m<java.lang.Object> f10122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10123e;

    public C1595x(K2.C1585m<java.lang.Object> r1, int r2, kotlin.coroutines.Continuation<? super K2.C1595x> r3) {
            r0 = this;
            r0.f10122d = r1
            r0.f10123e = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            K2.x r0 = new K2.x
            K2.m<java.lang.Object> r1 = r2.f10122d
            int r2 = r2.f10123e
            r0.<init>(r1, r2, r4)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r2 = r3.booleanValue()
            r0.f10121c = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Boolean r1, kotlin.coroutines.Continuation<? super kotlin.Pair<? extends K2.k0<java.lang.Object>, ? extends java.lang.Boolean>> r2) {
            r0 = this;
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r1.booleanValue()
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            K2.x r0 = (K2.C1595x) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f10120b
            K2.m<java.lang.Object> r2 = r6.f10122d
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L26
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L16
            boolean r0 = r6.f10121c
            java.lang.Throwable r6 = r6.f10119a
            p020ai.r.b(r7)
            goto L50
        L16:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1e:
            boolean r1 = r6.f10121c
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L24
            goto L36
        L24:
            r7 = move-exception
            goto L39
        L26:
            p020ai.r.b(r7)
            boolean r1 = r6.f10121c
            r6.f10121c = r1     // Catch: java.lang.Throwable -> L24
            r6.f10120b = r4     // Catch: java.lang.Throwable -> L24
            java.lang.Object r7 = K2.C1585m.f(r2, r1, r6)     // Catch: java.lang.Throwable -> L24
            if (r7 != r0) goto L36
            goto L4b
        L36:
            K2.k0 r7 = (K2.k0) r7     // Catch: java.lang.Throwable -> L24
            goto L63
        L39:
            if (r1 == 0) goto L58
            K2.Y r2 = r2.g()
            r6.f10119a = r7
            r6.f10121c = r1
            r6.f10120b = r3
            java.lang.Integer r6 = r2.getVersion()
            if (r6 != r0) goto L4c
        L4b:
            return r0
        L4c:
            r0 = r7
            r7 = r6
            r6 = r0
            r0 = r1
        L50:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r1 = r0
            goto L5d
        L58:
            int r6 = r6.f10123e
            r5 = r7
            r7 = r6
            r6 = r5
        L5d:
            K2.a0 r0 = new K2.a0
            r0.<init>(r7, r6)
            r7 = r0
        L63:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r1)
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r7, r6)
            return r0
    }
}
