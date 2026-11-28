package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$3", f = "DataStoreImpl.kt", l = {387, 388, 390}, m = "invokeSuspend")
public final class A extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.io.Serializable f9892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<java.lang.Object> f9894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K2.C1585m<java.lang.Object> f9895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.D f9896e;

    public A(kotlin.jvm.internal.F<java.lang.Object> r1, K2.C1585m<java.lang.Object> r2, kotlin.jvm.internal.D r3, kotlin.coroutines.Continuation<? super K2.A> r4) {
            r0 = this;
            r0.f9894c = r1
            r0.f9895d = r2
            r0.f9896e = r3
            r1 = 1
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
            r3 = this;
            K2.A r0 = new K2.A
            K2.m<java.lang.Object> r1 = r3.f9895d
            kotlin.jvm.internal.D r2 = r3.f9896e
            kotlin.jvm.internal.F<java.lang.Object> r3 = r3.f9894c
            r0.<init>(r3, r1, r2, r4)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            K2.A r0 = (K2.A) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f9893b
            kotlin.jvm.internal.D r2 = r8.f9896e
            kotlin.jvm.internal.F<java.lang.Object> r3 = r8.f9894c
            r4 = 3
            r5 = 2
            K2.m<java.lang.Object> r6 = r8.f9895d
            r7 = 1
            if (r1 == 0) goto L36
            if (r1 == r7) goto L2e
            if (r1 == r5) goto L26
            if (r1 != r4) goto L1e
            java.io.Serializable r8 = r8.f9892a
            r2 = r8
            kotlin.jvm.internal.D r2 = (kotlin.jvm.internal.D) r2
            p020ai.r.b(r9)
            goto L6d
        L1e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L26:
            java.io.Serializable r1 = r8.f9892a
            kotlin.jvm.internal.D r1 = (kotlin.jvm.internal.D) r1
            p020ai.r.b(r9)     // Catch: K2.C1574b -> L60
            goto L57
        L2e:
            java.io.Serializable r1 = r8.f9892a
            kotlin.jvm.internal.F r1 = (kotlin.jvm.internal.F) r1
            p020ai.r.b(r9)     // Catch: K2.C1574b -> L60
            goto L45
        L36:
            p020ai.r.b(r9)
            r8.f9892a = r3     // Catch: K2.C1574b -> L60
            r8.f9893b = r7     // Catch: K2.C1574b -> L60
            java.lang.Object r9 = r6.i(r8)     // Catch: K2.C1574b -> L60
            if (r9 != r0) goto L44
            goto L6c
        L44:
            r1 = r3
        L45:
            r1.f62969a = r9     // Catch: K2.C1574b -> L60
            K2.Y r9 = r6.g()     // Catch: K2.C1574b -> L60
            r8.f9892a = r2     // Catch: K2.C1574b -> L60
            r8.f9893b = r5     // Catch: K2.C1574b -> L60
            java.lang.Integer r9 = r9.getVersion()     // Catch: K2.C1574b -> L60
            if (r9 != r0) goto L56
            goto L6c
        L56:
            r1 = r2
        L57:
            java.lang.Number r9 = (java.lang.Number) r9     // Catch: K2.C1574b -> L60
            int r9 = r9.intValue()     // Catch: K2.C1574b -> L60
            r1.f62967a = r9     // Catch: K2.C1574b -> L60
            goto L75
        L60:
            T r9 = r3.f62969a
            r8.f9892a = r2
            r8.f9893b = r4
            java.lang.Object r9 = r6.j(r9, r7, r8)
            if (r9 != r0) goto L6d
        L6c:
            return r0
        L6d:
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            r2.f62967a = r8
        L75:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
