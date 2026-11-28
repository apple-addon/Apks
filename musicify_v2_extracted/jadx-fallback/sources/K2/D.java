package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2", f = "DataStoreImpl.kt", l = {330, 331, 337}, m = "invokeSuspend")
public final class D extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f9900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ K2.C1585m<java.lang.Object> f9902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p108ei.e f9903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<java.lang.Object, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> f9904e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2$newData$1", f = "DataStoreImpl.kt", l = {331}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.p<java.lang.Object, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> f9906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ K2.C1576d<java.lang.Object> f9907c;

        public a(p308oi.p<java.lang.Object, ? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> r1, K2.C1576d<java.lang.Object> r2, kotlin.coroutines.Continuation<? super K2.D.a> r3) {
                r0 = this;
                r0.f9906b = r1
                r0.f9907c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                K2.D$a r2 = new K2.D$a
                oi.p<java.lang.Object, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> r0 = r1.f9906b
                K2.d<java.lang.Object> r1 = r1.f9907c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                K2.D$a r0 = (K2.D.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f9905a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                K2.d<java.lang.Object> r4 = r3.f9907c
                T r4 = r4.f9980b
                r3.f9905a = r2
                oi.p<java.lang.Object, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> r1 = r3.f9906b
                java.lang.Object r3 = r1.invoke(r4, r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                return r3
        }
    }

    public D(K2.C1585m<java.lang.Object> r1, p108ei.e r2, p308oi.p<java.lang.Object, ? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super K2.D> r4) {
            r0 = this;
            r0.f9902c = r1
            r0.f9903d = r2
            r0.f9904e = r3
            r1 = 1
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
            r3 = this;
            K2.D r0 = new K2.D
            ei.e r1 = r3.f9903d
            oi.p<java.lang.Object, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> r2 = r3.f9904e
            K2.m<java.lang.Object> r3 = r3.f9902c
            r0.<init>(r3, r1, r2, r4)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<java.lang.Object> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            K2.D r0 = (K2.D) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f9901b
            K2.m<java.lang.Object> r2 = r8.f9902c
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L2b
            if (r1 == r5) goto L27
            if (r1 == r4) goto L1f
            if (r1 != r3) goto L17
            java.lang.Object r8 = r8.f9900a
            p020ai.r.b(r9)
            return r8
        L17:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1f:
            java.lang.Object r1 = r8.f9900a
            K2.d r1 = (K2.C1576d) r1
            p020ai.r.b(r9)
            goto L4f
        L27:
            p020ai.r.b(r9)
            goto L37
        L2b:
            p020ai.r.b(r9)
            r8.f9901b = r5
            java.lang.Object r9 = K2.C1585m.f(r2, r5, r8)
            if (r9 != r0) goto L37
            goto L6f
        L37:
            r1 = r9
            K2.d r1 = (K2.C1576d) r1
            K2.D$a r9 = new K2.D$a
            oi.p<java.lang.Object, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> r6 = r8.f9904e
            r7 = 0
            r9.<init>(r6, r1, r7)
            r8.f9900a = r1
            r8.f9901b = r4
            ei.e r4 = r8.f9903d
            java.lang.Object r9 = Nj.C1699g.f(r4, r9, r8)
            if (r9 != r0) goto L4f
            goto L6f
        L4f:
            T r4 = r1.f9980b
            if (r4 == 0) goto L58
            int r4 = r4.hashCode()
            goto L59
        L58:
            r4 = 0
        L59:
            int r6 = r1.f9981c
            if (r4 != r6) goto L71
            T r1 = r1.f9980b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r9)
            if (r1 != 0) goto L70
            r8.f9900a = r9
            r8.f9901b = r3
            java.lang.Object r8 = r2.j(r9, r5, r8)
            if (r8 != r0) goto L70
        L6f:
            return r0
        L70:
            return r9
        L71:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Data in DataStore was mutated but DataStore is only compatible with Immutable types."
            r8.<init>(r9)
            throw r8
    }
}
