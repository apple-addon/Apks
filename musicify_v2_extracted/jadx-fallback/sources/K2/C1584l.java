package K2;

/* JADX INFO: renamed from: K2.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1", f = "DataStoreImpl.kt", l = {437, 458, 546, 468}, m = "invokeSuspend")
public final class C1584l extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super K2.C1576d<java.lang.Object>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f10034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.io.Serializable f10035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object f10036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Object f10037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.util.Iterator f10038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10039f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10040g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ K2.C1585m<java.lang.Object> f10041h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ K2.C1585m<java.lang.Object>.a f10042j;

    /* JADX INFO: renamed from: K2.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements K2.X<java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Zj.a f10043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.B f10044b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<java.lang.Object> f10045c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ K2.C1585m<java.lang.Object> f10046d;

        public a(Zj.a r1, kotlin.jvm.internal.B r2, kotlin.jvm.internal.F<java.lang.Object> r3, K2.C1585m<java.lang.Object> r4) {
                r0 = this;
                r0.<init>()
                r0.f10043a = r1
                r0.f10044b = r2
                r0.f10045c = r3
                r0.f10046d = r4
                return
        }

        @Override // K2.X
        public final java.lang.Object a(K2.C1580h r9, p150gi.c r10) {
                r8 = this;
                boolean r0 = r10 instanceof K2.C1583k
                if (r0 == 0) goto L13
                r0 = r10
                K2.k r0 = (K2.C1583k) r0
                int r1 = r0.f10032h
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f10032h = r1
                goto L18
            L13:
                K2.k r0 = new K2.k
                r0.<init>(r8, r10)
            L18:
                java.lang.Object r10 = r0.f10030f
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f10032h
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r2 == 0) goto L70
                if (r2 == r5) goto L58
                if (r2 == r4) goto L44
                if (r2 != r3) goto L3c
                java.lang.Object r8 = r0.f10027c
                java.lang.Object r9 = r0.f10026b
                kotlin.jvm.internal.F r9 = (kotlin.jvm.internal.F) r9
                java.lang.Object r0 = r0.f10025a
                Zj.a r0 = (Zj.a) r0
                p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L39
                goto Lc4
            L39:
                r8 = move-exception
                goto Ld9
            L3c:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L44:
                java.lang.Object r8 = r0.f10027c
                K2.m r8 = (K2.C1585m) r8
                java.lang.Object r9 = r0.f10026b
                kotlin.jvm.internal.F r9 = (kotlin.jvm.internal.F) r9
                java.lang.Object r2 = r0.f10025a
                Zj.a r2 = (Zj.a) r2
                p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L54
                goto Laa
            L54:
                r8 = move-exception
                r0 = r2
                goto Ld9
            L58:
                K2.m r8 = r0.f10029e
                kotlin.jvm.internal.F r9 = r0.f10028d
                java.lang.Object r2 = r0.f10027c
                kotlin.jvm.internal.B r2 = (kotlin.jvm.internal.B) r2
                java.lang.Object r5 = r0.f10026b
                Zj.a r5 = (Zj.a) r5
                java.lang.Object r7 = r0.f10025a
                oi.p r7 = (p308oi.p) r7
                p020ai.r.b(r10)
                r10 = r7
                r7 = r9
                r9 = r10
                r10 = r5
                goto L8e
            L70:
                p020ai.r.b(r10)
                r0.f10025a = r9
                Zj.a r10 = r8.f10043a
                r0.f10026b = r10
                kotlin.jvm.internal.B r2 = r8.f10044b
                r0.f10027c = r2
                kotlin.jvm.internal.F<java.lang.Object> r7 = r8.f10045c
                r0.f10028d = r7
                K2.m<java.lang.Object> r8 = r8.f10046d
                r0.f10029e = r8
                r0.f10032h = r5
                java.lang.Object r5 = r10.a(r0)
                if (r5 != r1) goto L8e
                goto Lc1
            L8e:
                boolean r2 = r2.f62965a     // Catch: java.lang.Throwable -> Lce
                if (r2 != 0) goto Ld1
                T r2 = r7.f62969a     // Catch: java.lang.Throwable -> Lce
                r0.f10025a = r10     // Catch: java.lang.Throwable -> Lce
                r0.f10026b = r7     // Catch: java.lang.Throwable -> Lce
                r0.f10027c = r8     // Catch: java.lang.Throwable -> Lce
                r0.f10028d = r6     // Catch: java.lang.Throwable -> Lce
                r0.f10029e = r6     // Catch: java.lang.Throwable -> Lce
                r0.f10032h = r4     // Catch: java.lang.Throwable -> Lce
                java.lang.Object r9 = r9.invoke(r2, r0)     // Catch: java.lang.Throwable -> Lce
                if (r9 != r1) goto La7
                goto Lc1
            La7:
                r2 = r10
                r10 = r9
                r9 = r7
            Laa:
                T r4 = r9.f62969a     // Catch: java.lang.Throwable -> L54
                boolean r4 = kotlin.jvm.internal.l.c(r10, r4)     // Catch: java.lang.Throwable -> L54
                if (r4 != 0) goto Lc7
                r0.f10025a = r2     // Catch: java.lang.Throwable -> L54
                r0.f10026b = r9     // Catch: java.lang.Throwable -> L54
                r0.f10027c = r10     // Catch: java.lang.Throwable -> L54
                r0.f10032h = r3     // Catch: java.lang.Throwable -> L54
                r3 = 0
                java.lang.Object r8 = r8.j(r10, r3, r0)     // Catch: java.lang.Throwable -> L54
                if (r8 != r1) goto Lc2
            Lc1:
                return r1
            Lc2:
                r8 = r10
                r0 = r2
            Lc4:
                r9.f62969a = r8     // Catch: java.lang.Throwable -> L39
                goto Lc8
            Lc7:
                r0 = r2
            Lc8:
                T r8 = r9.f62969a     // Catch: java.lang.Throwable -> L39
                r0.b(r6)
                return r8
            Lce:
                r8 = move-exception
                r0 = r10
                goto Ld9
            Ld1:
                java.lang.String r8 = "InitializerApi.updateData should not be called after initialization is complete."
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lce
                r9.<init>(r8)     // Catch: java.lang.Throwable -> Lce
                throw r9     // Catch: java.lang.Throwable -> Lce
            Ld9:
                r0.b(r6)
                throw r8
        }
    }

    public C1584l(K2.C1585m<java.lang.Object> r1, K2.C1585m<java.lang.Object>.a r2, kotlin.coroutines.Continuation<? super K2.C1584l> r3) {
            r0 = this;
            r0.f10041h = r1
            r0.f10042j = r2
            r1 = 1
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
            r2 = this;
            K2.l r0 = new K2.l
            K2.m<java.lang.Object> r1 = r2.f10041h
            K2.m<java.lang.Object>$a r2 = r2.f10042j
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super K2.C1576d<java.lang.Object>> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            K2.l r0 = (K2.C1584l) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r13.f10040g
            K2.m<java.lang.Object>$a r2 = r13.f10042j
            r3 = 4
            r4 = 3
            r5 = 2
            K2.m<java.lang.Object> r6 = r13.f10041h
            r7 = 1
            r8 = 0
            if (r1 == 0) goto L63
            if (r1 == r7) goto L4f
            if (r1 == r5) goto L39
            if (r1 == r4) goto L28
            if (r1 != r3) goto L20
            int r0 = r13.f10039f
            java.lang.Object r13 = r13.f10034a
            p020ai.r.b(r14)
            goto L105
        L20:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L28:
            java.lang.Object r1 = r13.f10036c
            Zj.a r1 = (Zj.a) r1
            java.io.Serializable r2 = r13.f10035b
            kotlin.jvm.internal.F r2 = (kotlin.jvm.internal.F) r2
            java.lang.Object r4 = r13.f10034a
            kotlin.jvm.internal.B r4 = (kotlin.jvm.internal.B) r4
            p020ai.r.b(r14)
            goto Ldb
        L39:
            java.util.Iterator r1 = r13.f10038e
            java.lang.Object r9 = r13.f10037d
            K2.l$a r9 = (K2.C1584l.a) r9
            java.lang.Object r10 = r13.f10036c
            kotlin.jvm.internal.F r10 = (kotlin.jvm.internal.F) r10
            java.io.Serializable r11 = r13.f10035b
            kotlin.jvm.internal.B r11 = (kotlin.jvm.internal.B) r11
            java.lang.Object r12 = r13.f10034a
            Zj.a r12 = (Zj.a) r12
            p020ai.r.b(r14)
            goto La0
        L4f:
            java.lang.Object r1 = r13.f10037d
            kotlin.jvm.internal.F r1 = (kotlin.jvm.internal.F) r1
            java.lang.Object r9 = r13.f10036c
            kotlin.jvm.internal.F r9 = (kotlin.jvm.internal.F) r9
            java.io.Serializable r10 = r13.f10035b
            kotlin.jvm.internal.B r10 = (kotlin.jvm.internal.B) r10
            java.lang.Object r11 = r13.f10034a
            Zj.a r11 = (Zj.a) r11
            p020ai.r.b(r14)
            goto L87
        L63:
            p020ai.r.b(r14)
            Zj.c r11 = Zj.d.a()
            kotlin.jvm.internal.B r10 = new kotlin.jvm.internal.B
            r10.<init>()
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
            r1.<init>()
            r13.f10034a = r11
            r13.f10035b = r10
            r13.f10036c = r1
            r13.f10037d = r1
            r13.f10040g = r7
            java.lang.Object r14 = K2.C1585m.f(r6, r7, r13)
            if (r14 != r0) goto L86
            goto L100
        L86:
            r9 = r1
        L87:
            K2.d r14 = (K2.C1576d) r14
            T r14 = r14.f9980b
            r1.f62969a = r14
            K2.l$a r14 = new K2.l$a
            r14.<init>(r11, r10, r9, r6)
            java.util.List<? extends oi.p<? super K2.X<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>> r1 = r2.f10058c
            if (r1 == 0) goto Lc3
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
            r12 = r11
            r11 = r10
            r10 = r9
            r9 = r14
        La0:
            boolean r14 = r1.hasNext()
            if (r14 == 0) goto Lbf
            java.lang.Object r14 = r1.next()
            oi.p r14 = (p308oi.p) r14
            r13.f10034a = r12
            r13.f10035b = r11
            r13.f10036c = r10
            r13.f10037d = r9
            r13.f10038e = r1
            r13.f10040g = r5
            java.lang.Object r14 = r14.invoke(r9, r13)
            if (r14 != r0) goto La0
            goto L100
        Lbf:
            r9 = r10
            r10 = r11
            r1 = r12
            goto Lc4
        Lc3:
            r1 = r11
        Lc4:
            r2.f10058c = r8
            r13.f10034a = r10
            r13.f10035b = r9
            r13.f10036c = r1
            r13.f10037d = r8
            r13.f10038e = r8
            r13.f10040g = r4
            java.lang.Object r14 = r1.a(r13)
            if (r14 != r0) goto Ld9
            goto L100
        Ld9:
            r2 = r9
            r4 = r10
        Ldb:
            r4.f62965a = r7     // Catch: java.lang.Throwable -> L111
            kotlin.Unit r14 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L111
            r1.b(r8)
            T r14 = r2.f62969a
            if (r14 == 0) goto Leb
            int r1 = r14.hashCode()
            goto Lec
        Leb:
            r1 = 0
        Lec:
            K2.Y r2 = r6.g()
            r13.f10034a = r14
            r13.f10035b = r8
            r13.f10036c = r8
            r13.f10039f = r1
            r13.f10040g = r3
            java.lang.Integer r13 = r2.getVersion()
            if (r13 != r0) goto L101
        L100:
            return r0
        L101:
            r0 = r14
            r14 = r13
            r13 = r0
            r0 = r1
        L105:
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            K2.d r1 = new K2.d
            r1.<init>(r0, r14, r13)
            return r1
        L111:
            r13 = move-exception
            r1.b(r8)
            throw r13
    }
}
