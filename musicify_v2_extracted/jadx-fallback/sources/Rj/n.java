package Rj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", f = "Combine.kt", l = {51, 73, 76}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Pj.h f18504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f18505b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f18506c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f18507d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f18508e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f18509f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1832g<java.lang.Object>[] f18510g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<java.lang.Object[]> f18511h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f18512j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h<java.lang.Object> f18513k;

        /* JADX INFO: renamed from: Rj.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1", f = "Combine.kt", l = {28}, m = "invokeSuspend")
        public static final class C0191a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f18514a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1832g<java.lang.Object>[] f18515b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f18516c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ java.util.concurrent.atomic.AtomicInteger f18517d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ Pj.c f18518e;

            /* JADX INFO: renamed from: Rj.n$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0192a<T> implements Qj.InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Pj.c f18519a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ int f18520b;

                /* JADX INFO: renamed from: Rj.n$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1", f = "Combine.kt", l = {29, 30}, m = "emit")
                public static final class C0193a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ java.lang.Object f18521a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ Rj.n.a.C0191a.C0192a<T> f18522b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public int f18523c;

                    public C0193a(Rj.n.a.C0191a.C0192a<? super T> r1, kotlin.coroutines.Continuation<? super Rj.n.a.C0191a.C0192a.C0193a> r2) {
                            r0 = this;
                            r0.f18522b = r1
                            r0.<init>(r2)
                            return
                    }

                    @Override // p150gi.a
                    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                            r1 = this;
                            r1.f18521a = r2
                            int r2 = r1.f18523c
                            r0 = -2147483648(0xffffffff80000000, float:-0.0)
                            r2 = r2 | r0
                            r1.f18523c = r2
                            Rj.n$a$a$a<T> r2 = r1.f18522b
                            r0 = 0
                            java.lang.Object r1 = r2.emit(r0, r1)
                            return r1
                    }
                }

                public C0192a(Pj.c r1, int r2) {
                        r0 = this;
                        r0.<init>()
                        r0.f18519a = r1
                        r0.f18520b = r2
                        return
                }

                @Override // Qj.InterfaceC1833h
                public final java.lang.Object emit(T r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                        r5 = this;
                        boolean r0 = r7 instanceof Rj.n.a.C0191a.C0192a.C0193a
                        if (r0 == 0) goto L13
                        r0 = r7
                        Rj.n$a$a$a$a r0 = (Rj.n.a.C0191a.C0192a.C0193a) r0
                        int r1 = r0.f18523c
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f18523c = r1
                        goto L18
                    L13:
                        Rj.n$a$a$a$a r0 = new Rj.n$a$a$a$a
                        r0.<init>(r5, r7)
                    L18:
                        java.lang.Object r7 = r0.f18521a
                        fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                        int r2 = r0.f18523c
                        r3 = 2
                        r4 = 1
                        if (r2 == 0) goto L36
                        if (r2 == r4) goto L32
                        if (r2 != r3) goto L2a
                        p020ai.r.b(r7)
                        goto L54
                    L2a:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L32:
                        p020ai.r.b(r7)
                        goto L4b
                    L36:
                        p020ai.r.b(r7)
                        bi.A r7 = new bi.A
                        int r2 = r5.f18520b
                        r7.<init>(r2, r6)
                        r0.f18523c = r4
                        Pj.c r5 = r5.f18519a
                        java.lang.Object r5 = r5.I(r7, r0)
                        if (r5 != r1) goto L4b
                        goto L53
                    L4b:
                        r0.f18523c = r3
                        java.lang.Object r5 = p221k8.V.f(r0)
                        if (r5 != r1) goto L54
                    L53:
                        return r1
                    L54:
                        kotlin.Unit r5 = kotlin.Unit.f62964a
                        return r5
                }
            }

            public C0191a(Qj.InterfaceC1832g[] r1, int r2, java.util.concurrent.atomic.AtomicInteger r3, Pj.c r4, kotlin.coroutines.Continuation r5) {
                    r0 = this;
                    r0.f18515b = r1
                    r0.f18516c = r2
                    r0.f18517d = r3
                    r0.f18518e = r4
                    r1 = 2
                    r0.<init>(r1, r5)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                    r6 = this;
                    Rj.n$a$a r0 = new Rj.n$a$a
                    java.util.concurrent.atomic.AtomicInteger r3 = r6.f18517d
                    Pj.c r4 = r6.f18518e
                    Qj.g<java.lang.Object>[] r1 = r6.f18515b
                    int r2 = r6.f18516c
                    r5 = r8
                    r0.<init>(r1, r2, r3, r4, r5)
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Rj.n$a$a r0 = (Rj.n.a.C0191a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                    r7 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r7.f18514a
                    java.util.concurrent.atomic.AtomicInteger r2 = r7.f18517d
                    Pj.c r3 = r7.f18518e
                    r4 = 0
                    r5 = 1
                    if (r1 == 0) goto L1c
                    if (r1 != r5) goto L14
                    p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L12
                    goto L33
                L12:
                    r7 = move-exception
                    goto L3f
                L14:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L1c:
                    p020ai.r.b(r8)
                    Qj.g<java.lang.Object>[] r8 = r7.f18515b     // Catch: java.lang.Throwable -> L12
                    int r1 = r7.f18516c     // Catch: java.lang.Throwable -> L12
                    r8 = r8[r1]     // Catch: java.lang.Throwable -> L12
                    Rj.n$a$a$a r6 = new Rj.n$a$a$a     // Catch: java.lang.Throwable -> L12
                    r6.<init>(r3, r1)     // Catch: java.lang.Throwable -> L12
                    r7.f18514a = r5     // Catch: java.lang.Throwable -> L12
                    java.lang.Object r7 = r8.collect(r6, r7)     // Catch: java.lang.Throwable -> L12
                    if (r7 != r0) goto L33
                    return r0
                L33:
                    int r7 = r2.decrementAndGet()
                    if (r7 != 0) goto L3c
                    r3.H(r4)
                L3c:
                    kotlin.Unit r7 = kotlin.Unit.f62964a
                    return r7
                L3f:
                    int r8 = r2.decrementAndGet()
                    if (r8 != 0) goto L48
                    r3.H(r4)
                L48:
                    throw r7
            }
        }

        public a(Qj.InterfaceC1833h r1, kotlin.coroutines.Continuation r2, p308oi.a r3, p308oi.q r4, Qj.InterfaceC1832g[] r5) {
                r0 = this;
                r0.f18510g = r5
                r0.f18511h = r3
                gi.i r4 = (p150gi.i) r4
                r0.f18512j = r4
                r0.f18513k = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                Rj.n$a r0 = new Rj.n$a
                gi.i r4 = r6.f18512j
                oi.a<java.lang.Object[]> r3 = r6.f18511h
                Qj.g<java.lang.Object>[] r5 = r6.f18510g
                Qj.h<java.lang.Object> r1 = r6.f18513k
                r2 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r0.f18509f = r7
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Rj.n$a r0 = (Rj.n.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
                r19 = this;
                r0 = r19
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f18508e
                Uj.y r3 = Rj.u.f18533b
                r4 = 1
                r5 = 3
                r6 = 0
                r7 = 2
                if (r2 == 0) goto L4f
                if (r2 == r4) goto L33
                if (r2 == r7) goto L1d
                if (r2 != r5) goto L15
                goto L1d
            L15:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1d:
                int r2 = r0.f18507d
                int r8 = r0.f18506c
                byte[] r9 = r0.f18505b
                Pj.h r10 = r0.f18504a
                java.lang.Object r11 = r0.f18509f
                java.lang.Object[] r11 = (java.lang.Object[]) r11
                p020ai.r.b(r20)
                r18 = r11
                r11 = r2
                r2 = r9
                r9 = r18
                goto L85
            L33:
                int r2 = r0.f18507d
                int r8 = r0.f18506c
                byte[] r9 = r0.f18505b
                Pj.h r10 = r0.f18504a
                java.lang.Object r11 = r0.f18509f
                java.lang.Object[] r11 = (java.lang.Object[]) r11
                p020ai.r.b(r20)
                r12 = r20
                Pj.l r12 = (Pj.l) r12
                java.lang.Object r12 = r12.f15546a
                r18 = r11
                r11 = r2
                r2 = r9
                r9 = r18
                goto L9a
            L4f:
                p020ai.r.b(r20)
                java.lang.Object r2 = r0.f18509f
                Nj.G r2 = (Nj.G) r2
                Qj.g<java.lang.Object>[] r8 = r0.f18510g
                int r8 = r8.length
                if (r8 != 0) goto L5e
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L5e:
                java.lang.Object[] r9 = new java.lang.Object[r8]
                p242la.C5335f0.v(r9, r3, r6, r8)
                r10 = 6
                r11 = 0
                Pj.c r16 = Pj.k.a(r8, r10, r11)
                java.util.concurrent.atomic.AtomicInteger r15 = new java.util.concurrent.atomic.AtomicInteger
                r15.<init>(r8)
                r14 = r6
            L6f:
                if (r14 >= r8) goto L80
                Rj.n$a$a r12 = new Rj.n$a$a
                Qj.g<java.lang.Object>[] r13 = r0.f18510g
                r17 = 0
                r12.<init>(r13, r14, r15, r16, r17)
                Nj.C1699g.c(r2, r11, r11, r12, r5)
                int r14 = r14 + 1
                goto L6f
            L80:
                byte[] r2 = new byte[r8]
                r11 = r6
                r10 = r16
            L85:
                int r11 = r11 + r4
                byte r11 = (byte) r11
                r0.f18509f = r9
                r0.f18504a = r10
                r0.f18505b = r2
                r0.f18506c = r8
                r0.f18507d = r11
                r0.f18508e = r4
                java.lang.Object r12 = r10.s(r0)
                if (r12 != r1) goto L9a
                goto Lfe
            L9a:
                java.lang.Object r12 = Pj.l.b(r12)
                bi.A r12 = (p042bi.A) r12
                if (r12 != 0) goto La5
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            La5:
                int r13 = r12.f36208a
                r14 = r9[r13]
                T r12 = r12.f36209b
                r9[r13] = r12
                if (r14 != r3) goto Lb1
                int r8 = r8 + (-1)
            Lb1:
                r12 = r2[r13]
                if (r12 == r11) goto Lc4
                byte r12 = (byte) r11
                r2[r13] = r12
                java.lang.Object r12 = r10.B()
                java.lang.Object r12 = Pj.l.b(r12)
                bi.A r12 = (p042bi.A) r12
                if (r12 != 0) goto La5
            Lc4:
                if (r8 != 0) goto L85
                oi.a<java.lang.Object[]> r12 = r0.f18511h
                java.lang.Object r12 = r12.invoke()
                java.lang.Object[] r12 = (java.lang.Object[]) r12
                gi.i r13 = r0.f18512j
                Qj.h<java.lang.Object> r14 = r0.f18513k
                if (r12 != 0) goto Le7
                r0.f18509f = r9
                r0.f18504a = r10
                r0.f18505b = r2
                r0.f18506c = r8
                r0.f18507d = r11
                r0.f18508e = r7
                java.lang.Object r12 = r13.invoke(r14, r9, r0)
                if (r12 != r1) goto L85
                goto Lfe
            Le7:
                r15 = 14
                p242la.C5335f0.l(r6, r6, r15, r9, r12)
                r0.f18509f = r9
                r0.f18504a = r10
                r0.f18505b = r2
                r0.f18506c = r8
                r0.f18507d = r11
                r0.f18508e = r5
                java.lang.Object r12 = r13.invoke(r14, r12, r0)
                if (r12 != r1) goto L85
            Lfe:
                return r1
        }
    }

    public static final java.lang.Object a(Qj.InterfaceC1833h r6, kotlin.coroutines.Continuation r7, p308oi.a r8, p308oi.q r9, Qj.InterfaceC1832g[] r10) {
            Rj.n$a r0 = new Rj.n$a
            r2 = 0
            r1 = r6
            r3 = r8
            r4 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            Rj.p r6 = new Rj.p
            ei.e r8 = r7.getContext()
            r6.<init>(r7, r8)
            r7 = 1
            java.lang.Object r6 = H1.a.l(r6, r7, r6, r0)
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            if (r6 != r7) goto L1d
            return r6
        L1d:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
