package K;

/* JADX INFO: renamed from: K.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1529d0 implements K.I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final K.C1529d0 f9642a = null;

    /* JADX INFO: renamed from: K.d0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends O0.i.c implements p291o1.r {

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public final Q.k f9643L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public boolean f9644M;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public boolean f9645Q;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public boolean f9646T;

        /* JADX INFO: renamed from: K.d0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1", f = "Indication.kt", l = {228}, m = "invokeSuspend", v = 1)
        public static final class C0082a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f9647a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ K.C1529d0.a f9648b;

            /* JADX INFO: renamed from: K.d0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0083a<T> implements Qj.InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ kotlin.jvm.internal.D f9649a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ kotlin.jvm.internal.D f9650b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ kotlin.jvm.internal.D f9651c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ K.C1529d0.a f9652d;

                public C0083a(kotlin.jvm.internal.D r1, kotlin.jvm.internal.D r2, kotlin.jvm.internal.D r3, K.C1529d0.a r4) {
                        r0 = this;
                        r0.<init>()
                        r0.f9649a = r1
                        r0.f9650b = r2
                        r0.f9651c = r3
                        r0.f9652d = r4
                        return
                }

                @Override // Qj.InterfaceC1833h
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        r4 = this;
                        Q.j r5 = (Q.j) r5
                        boolean r6 = r5 instanceof Q.m.b
                        kotlin.jvm.internal.D r0 = r4.f9651c
                        kotlin.jvm.internal.D r1 = r4.f9650b
                        kotlin.jvm.internal.D r2 = r4.f9649a
                        r3 = 1
                        if (r6 == 0) goto L13
                        int r5 = r2.f62967a
                        int r5 = r5 + r3
                        r2.f62967a = r5
                        goto L52
                    L13:
                        boolean r6 = r5 instanceof Q.m.c
                        if (r6 == 0) goto L1e
                        int r5 = r2.f62967a
                        int r5 = r5 + (-1)
                        r2.f62967a = r5
                        goto L52
                    L1e:
                        boolean r6 = r5 instanceof Q.m.a
                        if (r6 == 0) goto L29
                        int r5 = r2.f62967a
                        int r5 = r5 + (-1)
                        r2.f62967a = r5
                        goto L52
                    L29:
                        boolean r6 = r5 instanceof Q.g
                        if (r6 == 0) goto L33
                        int r5 = r1.f62967a
                        int r5 = r5 + r3
                        r1.f62967a = r5
                        goto L52
                    L33:
                        boolean r6 = r5 instanceof Q.h
                        if (r6 == 0) goto L3e
                        int r5 = r1.f62967a
                        int r5 = r5 + (-1)
                        r1.f62967a = r5
                        goto L52
                    L3e:
                        boolean r6 = r5 instanceof Q.d
                        if (r6 == 0) goto L48
                        int r5 = r0.f62967a
                        int r5 = r5 + r3
                        r0.f62967a = r5
                        goto L52
                    L48:
                        boolean r5 = r5 instanceof Q.e
                        if (r5 == 0) goto L52
                        int r5 = r0.f62967a
                        int r5 = r5 + (-1)
                        r0.f62967a = r5
                    L52:
                        int r5 = r2.f62967a
                        r6 = 0
                        if (r5 <= 0) goto L59
                        r5 = r3
                        goto L5a
                    L59:
                        r5 = r6
                    L5a:
                        int r1 = r1.f62967a
                        if (r1 <= 0) goto L60
                        r1 = r3
                        goto L61
                    L60:
                        r1 = r6
                    L61:
                        int r0 = r0.f62967a
                        if (r0 <= 0) goto L67
                        r0 = r3
                        goto L68
                    L67:
                        r0 = r6
                    L68:
                        K.d0$a r4 = r4.f9652d
                        boolean r2 = r4.f9644M
                        if (r2 == r5) goto L71
                        r4.f9644M = r5
                        r6 = r3
                    L71:
                        boolean r5 = r4.f9645Q
                        if (r5 == r1) goto L78
                        r4.f9645Q = r1
                        r6 = r3
                    L78:
                        boolean r5 = r4.f9646T
                        if (r5 == r0) goto L7f
                        r4.f9646T = r0
                        goto L80
                    L7f:
                        r3 = r6
                    L80:
                        if (r3 == 0) goto L85
                        p291o1.C5583s.a(r4)
                    L85:
                        kotlin.Unit r4 = kotlin.Unit.f62964a
                        return r4
                }
            }

            public C0082a(K.C1529d0.a r1, kotlin.coroutines.Continuation<? super K.C1529d0.a.C0082a> r2) {
                    r0 = this;
                    r0.f9648b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    K.d0$a$a r1 = new K.d0$a$a
                    K.d0$a r0 = r0.f9648b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    K.d0$a$a r0 = (K.C1529d0.a.C0082a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                    r7 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r7.f9647a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r8)
                    goto L40
                Ld:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L15:
                    p020ai.r.b(r8)
                    kotlin.jvm.internal.D r8 = new kotlin.jvm.internal.D
                    r8.<init>()
                    kotlin.jvm.internal.D r1 = new kotlin.jvm.internal.D
                    r1.<init>()
                    kotlin.jvm.internal.D r3 = new kotlin.jvm.internal.D
                    r3.<init>()
                    K.d0$a r4 = r7.f9648b
                    Q.k r5 = r4.f9643L
                    Qj.o0 r5 = r5.c()
                    K.d0$a$a$a r6 = new K.d0$a$a$a
                    r6.<init>(r8, r1, r3, r4)
                    r7.f9647a = r2
                    r5.getClass()
                    fi.a r7 = Qj.o0.l(r5, r6, r7)
                    if (r7 != r0) goto L40
                    return r0
                L40:
                    kotlin.Unit r7 = kotlin.Unit.f62964a
                    return r7
            }
        }

        public a(Q.k r1) {
                r0 = this;
                r0.<init>()
                r0.f9643L = r1
                return
        }

        @Override // p291o1.r
        public final void i(p291o1.H r13) {
                r12 = this;
                r13.Z1()
                boolean r1 = r12.f9644M
                X0.a r3 = r13.f66522a
                if (r1 == 0) goto L22
                long r0 = V0.C2558y.f23304b
                r4 = 1050253722(0x3e99999a, float:0.3)
                long r0 = V0.C2558y.b(r0, r4)
                long r7 = r3.c()
                r9 = 0
                r10 = 0
                r5 = 0
                r11 = 122(0x7a, float:1.71E-43)
                r2 = r13
                r3 = r0
                X0.e.u1(r2, r3, r5, r7, r9, r10, r11)
                return
            L22:
                boolean r1 = r12.f9645Q
                if (r1 != 0) goto L2c
                boolean r0 = r12.f9646T
                if (r0 == 0) goto L2b
                goto L2c
            L2b:
                return
            L2c:
                long r0 = V0.C2558y.f23304b
                r2 = 1036831949(0x3dcccccd, float:0.1)
                long r0 = V0.C2558y.b(r0, r2)
                long r7 = r3.c()
                r9 = 0
                r10 = 0
                r5 = 0
                r11 = 122(0x7a, float:1.71E-43)
                r2 = r13
                r3 = r0
                X0.e.u1(r2, r3, r5, r7, r9, r10, r11)
                return
        }

        @Override // O0.i.c
        public final void j2() {
                r3 = this;
                Nj.G r0 = r3.f2()
                K.d0$a$a r1 = new K.d0$a$a
                r2 = 0
                r1.<init>(r3, r2)
                r3 = 3
                Nj.C1699g.c(r0, r2, r2, r1, r3)
                return
        }
    }

    static {
            K.d0 r0 = new K.d0
            r0.<init>()
            K.C1529d0.f9642a = r0
            return
    }

    @Override // K.I0
    public final p291o1.InterfaceC5569j a(Q.k r1) {
            r0 = this;
            K.d0$a r0 = new K.d0$a
            r0.<init>(r1)
            return r0
    }

    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            if (r1 != r0) goto L4
            r0 = 1
            return r0
        L4:
            r0 = 0
            return r0
    }

    @Override // K.I0
    public final int hashCode() {
            r0 = this;
            r0 = -1
            return r0
    }
}
