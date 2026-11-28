package K2;

/* JADX INFO: renamed from: K2.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1585m<T> implements K2.InterfaceC1581i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K2.P f10047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K2.InterfaceC1575c<T> f10048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Nj.G f10049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Qj.m0 f10050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Zj.c f10051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Nj.J0 f10053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final K2.K f10054h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final K2.C1585m<T>.a f10055i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p020ai.t f10056j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p020ai.t f10057k;
    public final K2.g0<K2.Z.a<T>> l;

    /* JADX INFO: renamed from: K2.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends Aj.C {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.util.List<? extends p308oi.p<? super K2.X<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>> f10058c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ K2.C1585m<T> f10059d;

        public a(K2.C1585m r1, java.util.List<? extends p308oi.p<? super K2.X<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>> r2) {
                r0 = this;
                r0.f10059d = r1
                r1 = 2
                r0.<init>(r1)
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.List r1 = p042bi.v.M0(r2)
                r0.f10058c = r1
                return
        }

        @Override // Aj.C
        public final java.lang.Object d(p150gi.c r7) {
                r6 = this;
                boolean r0 = r7 instanceof K2.C1582j
                if (r0 == 0) goto L13
                r0 = r7
                K2.j r0 = (K2.C1582j) r0
                int r1 = r0.f10021d
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f10021d = r1
                goto L18
            L13:
                K2.j r0 = new K2.j
                r0.<init>(r6, r7)
            L18:
                java.lang.Object r7 = r0.f10019b
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f10021d
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L3a
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                K2.m$a r6 = r0.f10018a
                p020ai.r.b(r7)
                goto L5f
            L2c:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L34:
                K2.m$a r6 = r0.f10018a
                p020ai.r.b(r7)
                goto L6e
            L3a:
                p020ai.r.b(r7)
                java.util.List<? extends oi.p<? super K2.X<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>> r7 = r6.f10058c
                K2.m<T> r2 = r6.f10059d
                if (r7 == 0) goto L62
                boolean r7 = r7.isEmpty()
                if (r7 == 0) goto L4a
                goto L62
            L4a:
                K2.Y r7 = r2.g()
                K2.l r4 = new K2.l
                r5 = 0
                r4.<init>(r2, r6, r5)
                r0.f10018a = r6
                r0.f10021d = r3
                java.lang.Object r7 = r7.c(r4, r0)
                if (r7 != r1) goto L5f
                goto L6d
            L5f:
                K2.d r7 = (K2.C1576d) r7
                goto L70
            L62:
                r0.f10018a = r6
                r0.f10021d = r4
                r7 = 0
                java.lang.Object r7 = K2.C1585m.f(r2, r7, r0)
                if (r7 != r1) goto L6e
            L6d:
                return r1
            L6e:
                K2.d r7 = (K2.C1576d) r7
            L70:
                K2.m<T> r6 = r6.f10059d
                K2.K r6 = r6.f10054h
                r6.b(r7)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    public C1585m(K2.P r2, java.util.List r3, K2.InterfaceC1575c r4, Nj.G r5) {
            r1 = this;
            r1.<init>()
            r1.f10047a = r2
            r1.f10048b = r4
            r1.f10049c = r5
            K2.o r2 = new K2.o
            r4 = 0
            r2.<init>(r1, r4)
            Qj.m0 r0 = new Qj.m0
            r0.<init>(r2)
            r1.f10050d = r0
            Zj.c r2 = Zj.d.a()
            r1.f10051e = r2
            K2.K r2 = new K2.K
            r2.<init>()
            r1.f10054h = r2
            K2.m$a r2 = new K2.m$a
            r2.<init>(r1, r3)
            r1.f10055i = r2
            K2.C r2 = new K2.C
            r2.<init>(r1)
            ai.t r2 = p020ai.l.b(r2)
            r1.f10056j = r2
            K2.n r2 = new K2.n
            r2.<init>(r1)
            ai.t r2 = p020ai.l.b(r2)
            r1.f10057k = r2
            K2.g0 r2 = new K2.g0
            K2.F r3 = new K2.F
            r3.<init>(r1)
            K2.H r0 = new K2.H
            r0.<init>(r1, r4)
            K2.G r4 = K2.G.f9913a
            r2.<init>(r5, r3, r4, r0)
            r1.l = r2
            return
    }

    public static final java.lang.Object b(K2.C1585m r4, p150gi.c r5) {
            r4.getClass()
            boolean r0 = r5 instanceof K2.C1588p
            if (r0 == 0) goto L16
            r0 = r5
            K2.p r0 = (K2.C1588p) r0
            int r1 = r0.f10085e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f10085e = r1
            goto L1b
        L16:
            K2.p r0 = new K2.p
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.f10083c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f10085e
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            Zj.c r4 = r0.f10082b
            K2.m r0 = r0.f10081a
            p020ai.r.b(r5)
            r5 = r4
            r4 = r0
            goto L4a
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            p020ai.r.b(r5)
            r0.f10081a = r4
            Zj.c r5 = r4.f10051e
            r0.f10082b = r5
            r0.f10085e = r3
            java.lang.Object r0 = r5.a(r0)
            if (r0 != r1) goto L4a
            return r1
        L4a:
            r0 = 0
            int r1 = r4.f10052f     // Catch: java.lang.Throwable -> L5d
            int r1 = r1 + (-1)
            r4.f10052f = r1     // Catch: java.lang.Throwable -> L5d
            if (r1 != 0) goto L5f
            Nj.J0 r1 = r4.f10053g     // Catch: java.lang.Throwable -> L5d
            if (r1 == 0) goto L5a
            r1.a(r0)     // Catch: java.lang.Throwable -> L5d
        L5a:
            r4.f10053g = r0     // Catch: java.lang.Throwable -> L5d
            goto L5f
        L5d:
            r4 = move-exception
            goto L67
        L5f:
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L5d
            r5.b(r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L67:
            r5.b(r0)
            throw r4
    }

    public static final java.lang.Object c(K2.C1585m r9, K2.Z.a r10, p150gi.c r11) {
            r9.getClass()
            boolean r0 = r11 instanceof K2.r
            if (r0 == 0) goto L16
            r0 = r11
            K2.r r0 = (K2.r) r0
            int r1 = r0.f10096f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f10096f = r1
            goto L1b
        L16:
            K2.r r0 = new K2.r
            r0.<init>(r9, r11)
        L1b:
            java.lang.Object r11 = r0.f10094d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f10096f
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L55
            if (r2 == r6) goto L50
            if (r2 == r5) goto L41
            if (r2 != r4) goto L39
            java.lang.Object r9 = r0.f10091a
            Nj.r r9 = (Nj.r) r9
        L31:
            p020ai.r.b(r11)     // Catch: java.lang.Throwable -> L36
            goto Ldf
        L36:
            r10 = move-exception
            goto Ldb
        L39:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L41:
            Nj.s r9 = r0.f10093c
            K2.m r10 = r0.f10092b
            java.lang.Object r2 = r0.f10091a
            K2.Z$a r2 = (K2.Z.a) r2
            p020ai.r.b(r11)     // Catch: java.lang.Throwable -> L36
            r11 = r9
            r9 = r10
            r10 = r2
            goto La4
        L50:
            java.lang.Object r9 = r0.f10091a
            Nj.r r9 = (Nj.r) r9
            goto L31
        L55:
            p020ai.r.b(r11)
            Nj.s r11 = r10.f9971b
            K2.K r2 = r9.f10054h     // Catch: java.lang.Throwable -> L86
            K2.k0 r2 = r2.a()     // Catch: java.lang.Throwable -> L86
            boolean r7 = r2 instanceof K2.C1576d     // Catch: java.lang.Throwable -> L86
            if (r7 == 0) goto L88
            oi.p<T, kotlin.coroutines.Continuation<? super T>, java.lang.Object> r2 = r10.f9970a     // Catch: java.lang.Throwable -> L86
            ei.e r10 = r10.f9973d     // Catch: java.lang.Throwable -> L86
            r0.f10091a = r11     // Catch: java.lang.Throwable -> L86
            r0.f10096f = r6     // Catch: java.lang.Throwable -> L86
            K2.Y r4 = r9.g()     // Catch: java.lang.Throwable -> L82
            K2.D r5 = new K2.D     // Catch: java.lang.Throwable -> L82
            r5.<init>(r9, r10, r2, r3)     // Catch: java.lang.Throwable -> L82
            java.lang.Object r9 = r4.c(r5, r0)     // Catch: java.lang.Throwable -> L82
            if (r9 != r1) goto L7c
            goto Lbf
        L7c:
            r8 = r11
            r11 = r9
            r9 = r8
            goto Ldf
        L80:
            r10 = r9
            goto L84
        L82:
            r9 = move-exception
            goto L80
        L84:
            r9 = r11
            goto Ldb
        L86:
            r10 = move-exception
            goto L84
        L88:
            boolean r7 = r2 instanceof K2.a0     // Catch: java.lang.Throwable -> L86
            if (r7 == 0) goto L8d
            goto L8f
        L8d:
            boolean r6 = r2 instanceof K2.n0     // Catch: java.lang.Throwable -> L86
        L8f:
            if (r6 == 0) goto Lcc
            K2.k0<T> r6 = r10.f9972c     // Catch: java.lang.Throwable -> L86
            if (r2 != r6) goto Lc2
            r0.f10091a = r10     // Catch: java.lang.Throwable -> L86
            r0.f10092b = r9     // Catch: java.lang.Throwable -> L86
            r0.f10093c = r11     // Catch: java.lang.Throwable -> L86
            r0.f10096f = r5     // Catch: java.lang.Throwable -> L86
            java.lang.Object r2 = r9.h(r0)     // Catch: java.lang.Throwable -> L86
            if (r2 != r1) goto La4
            goto Lbf
        La4:
            oi.p<T, kotlin.coroutines.Continuation<? super T>, java.lang.Object> r2 = r10.f9970a     // Catch: java.lang.Throwable -> L86
            ei.e r10 = r10.f9973d     // Catch: java.lang.Throwable -> L86
            r0.f10091a = r11     // Catch: java.lang.Throwable -> L86
            r0.f10092b = r3     // Catch: java.lang.Throwable -> L86
            r0.f10093c = r3     // Catch: java.lang.Throwable -> L86
            r0.f10096f = r4     // Catch: java.lang.Throwable -> L86
            K2.Y r4 = r9.g()     // Catch: java.lang.Throwable -> Lc0
            K2.D r5 = new K2.D     // Catch: java.lang.Throwable -> Lc0
            r5.<init>(r9, r10, r2, r3)     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r9 = r4.c(r5, r0)     // Catch: java.lang.Throwable -> Lc0
            if (r9 != r1) goto L7c
        Lbf:
            return r1
        Lc0:
            r9 = move-exception
            goto L80
        Lc2:
            java.lang.String r9 = "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>"
            kotlin.jvm.internal.l.e(r2, r9)     // Catch: java.lang.Throwable -> L86
            K2.a0 r2 = (K2.a0) r2     // Catch: java.lang.Throwable -> L86
            java.lang.Throwable r9 = r2.f9974b     // Catch: java.lang.Throwable -> L86
            throw r9     // Catch: java.lang.Throwable -> L86
        Lcc:
            boolean r9 = r2 instanceof K2.W     // Catch: java.lang.Throwable -> L86
            if (r9 == 0) goto Ld5
            K2.W r2 = (K2.W) r2     // Catch: java.lang.Throwable -> L86
            java.lang.Throwable r9 = r2.f9969b     // Catch: java.lang.Throwable -> L86
            throw r9     // Catch: java.lang.Throwable -> L86
        Ld5:
            ai.n r9 = new ai.n     // Catch: java.lang.Throwable -> L86
            r9.<init>()     // Catch: java.lang.Throwable -> L86
            throw r9     // Catch: java.lang.Throwable -> L86
        Ldb:
            ai.q$a r11 = p020ai.r.a(r10)
        Ldf:
            java.lang.Throwable r10 = p020ai.q.a(r11)
            if (r10 != 0) goto Le9
            r9.u(r11)
            goto Lec
        Le9:
            r9.t(r10)
        Lec:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }

    public static final java.lang.Object d(K2.C1585m r4, p150gi.c r5) {
            r4.getClass()
            boolean r0 = r5 instanceof K2.C1590s
            if (r0 == 0) goto L16
            r0 = r5
            K2.s r0 = (K2.C1590s) r0
            int r1 = r0.f10101e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f10101e = r1
            goto L1b
        L16:
            K2.s r0 = new K2.s
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.f10099c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f10101e
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            Zj.c r4 = r0.f10098b
            K2.m r0 = r0.f10097a
            p020ai.r.b(r5)
            r5 = r4
            r4 = r0
            goto L4a
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            p020ai.r.b(r5)
            r0.f10097a = r4
            Zj.c r5 = r4.f10051e
            r0.f10098b = r5
            r0.f10101e = r3
            java.lang.Object r0 = r5.a(r0)
            if (r0 != r1) goto L4a
            return r1
        L4a:
            r0 = 0
            int r1 = r4.f10052f     // Catch: java.lang.Throwable -> L61
            int r1 = r1 + r3
            r4.f10052f = r1     // Catch: java.lang.Throwable -> L61
            if (r1 != r3) goto L63
            Nj.G r1 = r4.f10049c     // Catch: java.lang.Throwable -> L61
            K2.t r2 = new K2.t     // Catch: java.lang.Throwable -> L61
            r2.<init>(r4, r0)     // Catch: java.lang.Throwable -> L61
            r3 = 3
            Nj.J0 r1 = Nj.C1699g.c(r1, r0, r0, r2, r3)     // Catch: java.lang.Throwable -> L61
            r4.f10053g = r1     // Catch: java.lang.Throwable -> L61
            goto L63
        L61:
            r4 = move-exception
            goto L6b
        L63:
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L61
            r5.b(r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L6b:
            r5.b(r0)
            throw r4
    }

    public static final java.lang.Object e(K2.C1585m r8, boolean r9, kotlin.coroutines.Continuation r10) {
            r8.getClass()
            boolean r0 = r10 instanceof K2.C1593v
            if (r0 == 0) goto L16
            r0 = r10
            K2.v r0 = (K2.C1593v) r0
            int r1 = r0.f10115f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f10115f = r1
            goto L1b
        L16:
            K2.v r0 = new K2.v
            r0.<init>(r8, r10)
        L1b:
            java.lang.Object r10 = r0.f10113d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f10115f
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L41
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            K2.m r8 = r0.f10110a
            p020ai.r.b(r10)
            goto Lb6
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3b:
            K2.m r8 = r0.f10110a
            p020ai.r.b(r10)
            goto L9c
        L41:
            boolean r9 = r0.f10112c
            K2.k0 r8 = r0.f10111b
            K2.m r2 = r0.f10110a
            p020ai.r.b(r10)
            goto L6f
        L4b:
            p020ai.r.b(r10)
            K2.K r10 = r8.f10054h
            K2.k0 r10 = r10.a()
            boolean r2 = r10 instanceof K2.n0
            if (r2 != 0) goto Ld0
            K2.Y r2 = r8.g()
            r0.f10110a = r8
            r0.f10111b = r10
            r0.f10112c = r9
            r0.f10115f = r5
            java.lang.Integer r2 = r2.getVersion()
            if (r2 != r1) goto L6b
            goto Lb4
        L6b:
            r7 = r2
            r2 = r8
            r8 = r10
            r10 = r7
        L6f:
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            boolean r5 = r8 instanceof K2.C1576d
            if (r5 == 0) goto L7c
            int r6 = r8.f10033a
            goto L7d
        L7c:
            r6 = -1
        L7d:
            if (r5 == 0) goto L82
            if (r10 != r6) goto L82
            return r8
        L82:
            r8 = 0
            if (r9 == 0) goto L9f
            K2.Y r9 = r2.g()
            K2.w r10 = new K2.w
            r10.<init>(r2, r8)
            r0.f10110a = r2
            r0.f10111b = r8
            r0.f10115f = r4
            java.lang.Object r10 = r9.c(r10, r0)
            if (r10 != r1) goto L9b
            goto Lb4
        L9b:
            r8 = r2
        L9c:
            kotlin.Pair r10 = (kotlin.Pair) r10
            goto Lb8
        L9f:
            K2.Y r9 = r2.g()
            K2.x r10 = new K2.x
            r10.<init>(r2, r6, r8)
            r0.f10110a = r2
            r0.f10111b = r8
            r0.f10115f = r3
            java.lang.Object r10 = r9.d(r10, r0)
            if (r10 != r1) goto Lb5
        Lb4:
            return r1
        Lb5:
            r8 = r2
        Lb6:
            kotlin.Pair r10 = (kotlin.Pair) r10
        Lb8:
            java.lang.Object r9 = r10.component1()
            K2.k0 r9 = (K2.k0) r9
            java.lang.Object r10 = r10.component2()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto Lcf
            K2.K r8 = r8.f10054h
            r8.b(r9)
        Lcf:
            return r9
        Ld0:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
            r8.<init>(r9)
            throw r8
    }

    public static final java.lang.Object f(K2.C1585m r9, boolean r10, p150gi.c r11) {
            r9.getClass()
            boolean r0 = r11 instanceof K2.C1596y
            if (r0 == 0) goto L16
            r0 = r11
            K2.y r0 = (K2.C1596y) r0
            int r1 = r0.f10132j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f10132j = r1
            goto L1b
        L16:
            K2.y r0 = new K2.y
            r0.<init>(r9, r11)
        L1b:
            java.lang.Object r11 = r0.f10130g
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f10132j
            r3 = 0
            r4 = 0
            switch(r2) {
                case 0: goto L8c;
                case 1: goto L82;
                case 2: goto L70;
                case 3: goto L65;
                case 4: goto L57;
                case 5: goto L42;
                case 6: goto L2e;
                default: goto L26;
            }
        L26:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L2e:
            java.io.Serializable r9 = r0.f10126c
            kotlin.jvm.internal.D r9 = (kotlin.jvm.internal.D) r9
            java.lang.Object r10 = r0.f10125b
            kotlin.jvm.internal.F r10 = (kotlin.jvm.internal.F) r10
            java.lang.Object r0 = r0.f10124a
            K2.b r0 = (K2.C1574b) r0
            p020ai.r.b(r11)     // Catch: java.lang.Throwable -> L3f
            goto L158
        L3f:
            r9 = move-exception
            goto L16c
        L42:
            boolean r9 = r0.f10128e
            kotlin.jvm.internal.F r10 = r0.f10127d
            java.io.Serializable r2 = r0.f10126c
            kotlin.jvm.internal.F r2 = (kotlin.jvm.internal.F) r2
            java.lang.Object r5 = r0.f10125b
            K2.b r5 = (K2.C1574b) r5
            java.lang.Object r6 = r0.f10124a
            K2.m r6 = (K2.C1585m) r6
            p020ai.r.b(r11)
            goto L125
        L57:
            boolean r10 = r0.f10128e
            java.lang.Object r9 = r0.f10124a
            K2.m r9 = (K2.C1585m) r9
            p020ai.r.b(r11)     // Catch: K2.C1574b -> L62
            goto L101
        L62:
            r11 = move-exception
            goto L104
        L65:
            boolean r10 = r0.f10128e
            java.lang.Object r9 = r0.f10124a
            K2.m r9 = (K2.C1585m) r9
            p020ai.r.b(r11)     // Catch: K2.C1574b -> L62
            goto Le3
        L70:
            int r9 = r0.f10129f
            boolean r10 = r0.f10128e
            java.lang.Object r2 = r0.f10125b
            java.lang.Object r5 = r0.f10124a
            K2.m r5 = (K2.C1585m) r5
            p020ai.r.b(r11)     // Catch: K2.C1574b -> L7e
            goto Lc4
        L7e:
            r11 = move-exception
            r9 = r5
            goto L104
        L82:
            boolean r10 = r0.f10128e
            java.lang.Object r9 = r0.f10124a
            K2.m r9 = (K2.C1585m) r9
            p020ai.r.b(r11)     // Catch: K2.C1574b -> L62
            goto La0
        L8c:
            p020ai.r.b(r11)
            if (r10 == 0) goto Ld0
            r0.f10124a = r9     // Catch: K2.C1574b -> L62
            r0.f10128e = r10     // Catch: K2.C1574b -> L62
            r11 = 1
            r0.f10132j = r11     // Catch: K2.C1574b -> L62
            java.lang.Object r11 = r9.i(r0)     // Catch: K2.C1574b -> L62
            if (r11 != r1) goto La0
            goto L167
        La0:
            if (r11 == 0) goto La7
            int r2 = r11.hashCode()     // Catch: K2.C1574b -> L62
            goto La8
        La7:
            r2 = r3
        La8:
            K2.Y r5 = r9.g()     // Catch: K2.C1574b -> L62
            r0.f10124a = r9     // Catch: K2.C1574b -> L62
            r0.f10125b = r11     // Catch: K2.C1574b -> L62
            r0.f10128e = r10     // Catch: K2.C1574b -> L62
            r0.f10129f = r2     // Catch: K2.C1574b -> L62
            r6 = 2
            r0.f10132j = r6     // Catch: K2.C1574b -> L62
            java.lang.Integer r5 = r5.getVersion()     // Catch: K2.C1574b -> L62
            if (r5 != r1) goto Lbf
            goto L167
        Lbf:
            r8 = r5
            r5 = r9
            r9 = r2
            r2 = r11
            r11 = r8
        Lc4:
            java.lang.Number r11 = (java.lang.Number) r11     // Catch: K2.C1574b -> L7e
            int r11 = r11.intValue()     // Catch: K2.C1574b -> L7e
            K2.d r6 = new K2.d     // Catch: K2.C1574b -> L7e
            r6.<init>(r9, r11, r2)     // Catch: K2.C1574b -> L7e
            return r6
        Ld0:
            K2.Y r11 = r9.g()     // Catch: K2.C1574b -> L62
            r0.f10124a = r9     // Catch: K2.C1574b -> L62
            r0.f10128e = r10     // Catch: K2.C1574b -> L62
            r2 = 3
            r0.f10132j = r2     // Catch: K2.C1574b -> L62
            java.lang.Integer r11 = r11.getVersion()     // Catch: K2.C1574b -> L62
            if (r11 != r1) goto Le3
            goto L167
        Le3:
            java.lang.Number r11 = (java.lang.Number) r11     // Catch: K2.C1574b -> L62
            int r11 = r11.intValue()     // Catch: K2.C1574b -> L62
            K2.Y r2 = r9.g()     // Catch: K2.C1574b -> L62
            K2.z r5 = new K2.z     // Catch: K2.C1574b -> L62
            r5.<init>(r9, r11, r4)     // Catch: K2.C1574b -> L62
            r0.f10124a = r9     // Catch: K2.C1574b -> L62
            r0.f10128e = r10     // Catch: K2.C1574b -> L62
            r11 = 4
            r0.f10132j = r11     // Catch: K2.C1574b -> L62
            java.lang.Object r11 = r2.d(r5, r0)     // Catch: K2.C1574b -> L62
            if (r11 != r1) goto L101
            goto L167
        L101:
            K2.d r11 = (K2.C1576d) r11     // Catch: K2.C1574b -> L62
            return r11
        L104:
            kotlin.jvm.internal.F r2 = new kotlin.jvm.internal.F
            r2.<init>()
            K2.c<T> r5 = r9.f10048b
            r0.f10124a = r9
            r0.f10125b = r11
            r0.f10126c = r2
            r0.f10127d = r2
            r0.f10128e = r10
            r6 = 5
            r0.f10132j = r6
            java.lang.Object r5 = r5.a(r11)
            if (r5 != r1) goto L11f
            goto L167
        L11f:
            r6 = r5
            r5 = r11
            r11 = r6
            r6 = r9
            r9 = r10
            r10 = r2
        L125:
            r10.f62969a = r11
            kotlin.jvm.internal.D r10 = new kotlin.jvm.internal.D
            r10.<init>()
            K2.A r11 = new K2.A     // Catch: java.lang.Throwable -> L16a
            r11.<init>(r2, r6, r10, r4)     // Catch: java.lang.Throwable -> L16a
            r0.f10124a = r5     // Catch: java.lang.Throwable -> L16a
            r0.f10125b = r2     // Catch: java.lang.Throwable -> L16a
            r0.f10126c = r10     // Catch: java.lang.Throwable -> L16a
            r0.f10127d = r4     // Catch: java.lang.Throwable -> L16a
            r7 = 6
            r0.f10132j = r7     // Catch: java.lang.Throwable -> L16a
            if (r9 == 0) goto L146
            r6.getClass()     // Catch: java.lang.Throwable -> L16a
            java.lang.Object r9 = r11.invoke(r0)     // Catch: java.lang.Throwable -> L16a
            goto L153
        L146:
            K2.Y r9 = r6.g()     // Catch: java.lang.Throwable -> L16a
            K2.q r6 = new K2.q     // Catch: java.lang.Throwable -> L16a
            r6.<init>(r11, r4)     // Catch: java.lang.Throwable -> L16a
            java.lang.Object r9 = r9.c(r6, r0)     // Catch: java.lang.Throwable -> L16a
        L153:
            if (r9 != r1) goto L156
            goto L167
        L156:
            r9 = r10
            r10 = r2
        L158:
            K2.d r1 = new K2.d
            T r10 = r10.f62969a
            if (r10 == 0) goto L162
            int r3 = r10.hashCode()
        L162:
            int r9 = r9.f62967a
            r1.<init>(r3, r9, r10)
        L167:
            return r1
        L168:
            r0 = r5
            goto L16c
        L16a:
            r9 = move-exception
            goto L168
        L16c:
            L0.a.g(r0, r9)
            throw r0
    }

    @Override // K2.InterfaceC1581i
    public final java.lang.Object a(p308oi.p r4, p150gi.c r5) {
            r3 = this;
            ei.e r0 = r5.getContext()
            K2.p0 r1 = K2.p0.f10086a
            ei.e$a r0 = r0.get(r1)
            K2.q0 r0 = (K2.q0) r0
            if (r0 == 0) goto L11
            r0.d(r3)
        L11:
            K2.q0 r1 = new K2.q0
            r1.<init>(r0, r3)
            K2.E r0 = new K2.E
            r2 = 0
            r0.<init>(r3, r4, r2)
            java.lang.Object r3 = Nj.C1699g.f(r1, r0, r5)
            return r3
    }

    public final K2.Y g() {
            r0 = this;
            ai.t r0 = r0.f10057k
            java.lang.Object r0 = r0.getValue()
            K2.Y r0 = (K2.Y) r0
            return r0
    }

    @Override // K2.InterfaceC1581i
    public final Qj.InterfaceC1832g<T> getData() {
            r0 = this;
            Qj.m0 r0 = r0.f10050d
            return r0
    }

    public final java.lang.Object h(p150gi.c r7) {
            r6 = this;
            boolean r0 = r7 instanceof K2.C1592u
            if (r0 == 0) goto L13
            r0 = r7
            K2.u r0 = (K2.C1592u) r0
            int r1 = r0.f10109e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10109e = r1
            goto L18
        L13:
            K2.u r0 = new K2.u
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f10107c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f10109e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            int r6 = r0.f10106b
            K2.m r0 = r0.f10105a
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L2e
            goto L65
        L2e:
            r7 = move-exception
            goto L6f
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            K2.m r6 = r0.f10105a
            p020ai.r.b(r7)
            goto L50
        L3e:
            p020ai.r.b(r7)
            K2.Y r7 = r6.g()
            r0.f10105a = r6
            r0.f10109e = r4
            java.lang.Integer r7 = r7.getVersion()
            if (r7 != r1) goto L50
            goto L64
        L50:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            K2.m<T>$a r2 = r6.f10055i     // Catch: java.lang.Throwable -> L6d
            r0.f10105a = r6     // Catch: java.lang.Throwable -> L6d
            r0.f10106b = r7     // Catch: java.lang.Throwable -> L6d
            r0.f10109e = r3     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r6 = r2.i(r0)     // Catch: java.lang.Throwable -> L6d
            if (r6 != r1) goto L65
        L64:
            return r1
        L65:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L68:
            r5 = r0
            r0 = r6
            r6 = r7
            r7 = r5
            goto L6f
        L6d:
            r0 = move-exception
            goto L68
        L6f:
            K2.K r0 = r0.f10054h
            K2.a0 r1 = new K2.a0
            r1.<init>(r6, r7)
            r0.b(r1)
            throw r7
    }

    public final java.lang.Object i(p150gi.c r4) {
            r3 = this;
            ai.t r3 = r3.f10056j
            java.lang.Object r3 = r3.getValue()
            K2.l0 r3 = (K2.l0) r3
            K2.m0 r0 = new K2.m0
            r1 = 3
            r2 = 0
            r0.<init>(r1, r2)
            java.lang.Object r3 = r3.b(r0, r4)
            return r3
    }

    public final java.lang.Object j(java.lang.Object r11, boolean r12, p150gi.c r13) {
            r10 = this;
            boolean r0 = r13 instanceof K2.I
            if (r0 == 0) goto L13
            r0 = r13
            K2.I r0 = (K2.I) r0
            int r1 = r0.f9920d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9920d = r1
            goto L18
        L13:
            K2.I r0 = new K2.I
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.f9918b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f9920d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.jvm.internal.D r10 = r0.f9917a
            p020ai.r.b(r13)
            goto L56
        L29:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L31:
            p020ai.r.b(r13)
            kotlin.jvm.internal.D r5 = new kotlin.jvm.internal.D
            r5.<init>()
            ai.t r13 = r10.f10056j
            java.lang.Object r13 = r13.getValue()
            K2.l0 r13 = (K2.l0) r13
            K2.J r4 = new K2.J
            r9 = 0
            r6 = r10
            r7 = r11
            r8 = r12
            r4.<init>(r5, r6, r7, r8, r9)
            r0.f9917a = r5
            r0.f9920d = r3
            java.lang.Object r10 = r13.a(r4, r0)
            if (r10 != r1) goto L55
            return r1
        L55:
            r10 = r5
        L56:
            int r10 = r10.f62967a
            java.lang.Integer r11 = new java.lang.Integer
            r11.<init>(r10)
            return r11
    }
}
