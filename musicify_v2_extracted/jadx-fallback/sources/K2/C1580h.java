package K2;

/* JADX INFO: renamed from: K2.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2", f = "DataMigrationInitializer.kt", l = {44, 46}, m = "invokeSuspend")
public final class C1580h extends p150gi.i implements p308oi.p<java.lang.Object, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.Iterator f9999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public K2.InterfaceC1577e f10000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object f10001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f10003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.util.List<K2.InterfaceC1577e<java.lang.Object>> f10004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f10005g;

    /* JADX INFO: renamed from: K2.h$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2$1$1", f = "DataMigrationInitializer.kt", l = {45}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f10006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ K2.InterfaceC1577e<java.lang.Object> f10007b;

        public a(K2.InterfaceC1577e<java.lang.Object> r1, kotlin.coroutines.Continuation<? super K2.C1580h.a> r2) {
                r0 = this;
                r0.f10007b = r1
                r1 = 1
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
                r1 = this;
                K2.h$a r0 = new K2.h$a
                K2.e<java.lang.Object> r1 = r1.f10007b
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.l
        public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                kotlin.coroutines.Continuation r0 = r0.create(r1)
                K2.h$a r0 = (K2.C1580h.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f10006a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f10006a = r2
                K2.e<java.lang.Object> r3 = r3.f10007b
                kotlin.Unit r3 = r3.e()
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public C1580h(java.util.List r1, java.util.ArrayList r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f10004f = r1
            r0.f10005g = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            K2.h r0 = new K2.h
            java.util.ArrayList r1 = r2.f10005g
            java.util.List<K2.e<java.lang.Object>> r2 = r2.f10004f
            r0.<init>(r2, r1, r4)
            r0.f10003e = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            K2.h r0 = (K2.C1580h) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f10002d
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2f
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.util.Iterator r1 = r9.f9999a
            java.lang.Object r4 = r9.f10003e
            java.util.List r4 = (java.util.List) r4
            p020ai.r.b(r10)
            goto L3e
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L1e:
            java.lang.Object r1 = r9.f10001c
            K2.e r4 = r9.f10000b
            java.util.Iterator r5 = r9.f9999a
            java.lang.Object r6 = r9.f10003e
            java.util.List r6 = (java.util.List) r6
            p020ai.r.b(r10)
            r8 = r6
            r6 = r4
            r4 = r8
            goto L60
        L2f:
            p020ai.r.b(r10)
            java.lang.Object r10 = r9.f10003e
            java.util.List<K2.e<java.lang.Object>> r1 = r9.f10004f
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
            java.util.ArrayList r4 = r9.f10005g
        L3e:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L86
            java.lang.Object r5 = r1.next()
            K2.e r5 = (K2.InterfaceC1577e) r5
            r9.f10003e = r4
            r9.f9999a = r1
            r9.f10000b = r5
            r9.f10001c = r10
            r9.f10002d = r3
            java.lang.Object r6 = r5.f(r10, r9)
            if (r6 != r0) goto L5b
            goto L81
        L5b:
            r8 = r1
            r1 = r10
            r10 = r6
            r6 = r5
            r5 = r8
        L60:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L84
            K2.h$a r10 = new K2.h$a
            r7 = 0
            r10.<init>(r6, r7)
            r4.add(r10)
            r9.f10003e = r4
            r9.f9999a = r5
            r9.f10000b = r7
            r9.f10001c = r7
            r9.f10002d = r2
            java.lang.Object r10 = r6.g(r1, r9)
            if (r10 != r0) goto L82
        L81:
            return r0
        L82:
            r1 = r5
            goto L3e
        L84:
            r10 = r1
            goto L82
        L86:
            return r10
    }
}
