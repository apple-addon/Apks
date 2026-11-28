package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$writeData$2", f = "DataStoreImpl.kt", l = {352, 353}, m = "invokeSuspend")
public final class J extends p150gi.i implements p308oi.p<K2.r0<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.D f9921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f9923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.D f9924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ K2.C1585m<java.lang.Object> f9925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f9927g;

    public J(kotlin.jvm.internal.D r1, K2.C1585m<java.lang.Object> r2, java.lang.Object r3, boolean r4, kotlin.coroutines.Continuation<? super K2.J> r5) {
            r0 = this;
            r0.f9924d = r1
            r0.f9925e = r2
            r0.f9926f = r3
            r0.f9927g = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            K2.J r0 = new K2.J
            kotlin.jvm.internal.D r1 = r6.f9924d
            K2.m<java.lang.Object> r2 = r6.f9925e
            java.lang.Object r3 = r6.f9926f
            boolean r4 = r6.f9927g
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r0.f9923c = r7
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(K2.r0<java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            K2.r0 r1 = (K2.r0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            K2.J r0 = (K2.J) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f9922b
            kotlin.jvm.internal.D r2 = r7.f9924d
            java.lang.Object r3 = r7.f9926f
            K2.m<java.lang.Object> r4 = r7.f9925e
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L28
            if (r1 == r6) goto L1e
            if (r1 != r5) goto L16
            p020ai.r.b(r8)
            goto L59
        L16:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1e:
            kotlin.jvm.internal.D r1 = r7.f9921a
            java.lang.Object r6 = r7.f9923c
            K2.r0 r6 = (K2.r0) r6
            p020ai.r.b(r8)
            goto L43
        L28:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f9923c
            K2.r0 r8 = (K2.r0) r8
            K2.Y r1 = r4.g()
            r7.f9923c = r8
            r7.f9921a = r2
            r7.f9922b = r6
            java.lang.Integer r1 = r1.a()
            if (r1 != r0) goto L40
            goto L58
        L40:
            r6 = r8
            r8 = r1
            r1 = r2
        L43:
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r1.f62967a = r8
            r8 = 0
            r7.f9923c = r8
            r7.f9921a = r8
            r7.f9922b = r5
            java.lang.Object r8 = r6.c(r3, r7)
            if (r8 != r0) goto L59
        L58:
            return r0
        L59:
            boolean r7 = r7.f9927g
            if (r7 == 0) goto L71
            K2.K r7 = r4.f10054h
            K2.d r8 = new K2.d
            if (r3 == 0) goto L68
            int r0 = r3.hashCode()
            goto L69
        L68:
            r0 = 0
        L69:
            int r1 = r2.f62967a
            r8.<init>(r0, r1, r3)
            r7.b(r8)
        L71:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
