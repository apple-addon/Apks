package Qj;

/* JADX INFO: renamed from: Qj.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", f = "Delay.kt", l = {215, 415}, m = "invokeSuspend")
public final class C1841p extends p150gi.i implements p308oi.q<Nj.G, Qj.InterfaceC1833h<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.F f16155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.E f16156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f16158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f16159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Qj.C1840o f16160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Qj.C1822a0 f16161g;

    /* JADX INFO: renamed from: Qj.p$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$1", f = "Delay.kt", l = {226}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h<java.lang.Object> f16163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<java.lang.Object> f16164c;

        public a(Qj.InterfaceC1833h r1, kotlin.coroutines.Continuation r2, kotlin.jvm.internal.F r3) {
                r0 = this;
                r0.f16163b = r1
                r0.f16164c = r3
                r1 = 1
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
                r2 = this;
                Qj.p$a r0 = new Qj.p$a
                Qj.h<java.lang.Object> r1 = r2.f16163b
                kotlin.jvm.internal.F<java.lang.Object> r2 = r2.f16164c
                r0.<init>(r1, r3, r2)
                return r0
        }

        @Override // p308oi.l
        public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                kotlin.coroutines.Continuation r0 = r0.create(r1)
                Qj.p$a r0 = (Qj.C1841p.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f16162a
                kotlin.jvm.internal.F<java.lang.Object> r2 = r5.f16164c
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L18
                if (r1 != r4) goto L10
                p020ai.r.b(r6)
                goto L2d
            L10:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L18:
                p020ai.r.b(r6)
                Uj.y r6 = Rj.u.f18532a
                T r1 = r2.f62969a
                if (r1 != r6) goto L22
                r1 = r3
            L22:
                r5.f16162a = r4
                Qj.h<java.lang.Object> r6 = r5.f16163b
                java.lang.Object r5 = r6.emit(r1, r5)
                if (r5 != r0) goto L2d
                return r0
            L2d:
                r2.f62969a = r3
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: renamed from: Qj.p$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2", f = "Delay.kt", l = {236}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Pj.l<? extends java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlin.jvm.internal.F f16165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f16167c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<java.lang.Object> f16168d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h<java.lang.Object> f16169e;

        public b(Qj.InterfaceC1833h r1, kotlin.coroutines.Continuation r2, kotlin.jvm.internal.F r3) {
                r0 = this;
                r0.f16168d = r3
                r0.f16169e = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                Qj.p$b r0 = new Qj.p$b
                kotlin.jvm.internal.F<java.lang.Object> r1 = r2.f16168d
                Qj.h<java.lang.Object> r2 = r2.f16169e
                r0.<init>(r2, r4, r1)
                r0.f16167c = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Pj.l<? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r1 = this;
                Pj.l r2 = (Pj.l) r2
                java.lang.Object r2 = r2.f15546a
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                Pj.l r0 = new Pj.l
                r0.<init>(r2)
                kotlin.coroutines.Continuation r1 = r1.create(r0, r3)
                Qj.p$b r1 = (Qj.C1841p.b) r1
                kotlin.Unit r2 = kotlin.Unit.f62964a
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f16166b
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.jvm.internal.F r5 = r5.f16165a
                p020ai.r.b(r6)
                goto L49
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L17:
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.f16167c
                Pj.l r6 = (Pj.l) r6
                java.lang.Object r6 = r6.f15546a
                boolean r1 = r6 instanceof Pj.l.b
                kotlin.jvm.internal.F<java.lang.Object> r3 = r5.f16168d
                if (r1 != 0) goto L28
                r3.f62969a = r6
            L28:
                if (r1 == 0) goto L50
                java.lang.Throwable r1 = Pj.l.a(r6)
                if (r1 != 0) goto L4f
                T r1 = r3.f62969a
                if (r1 == 0) goto L4a
                Uj.y r4 = Rj.u.f18532a
                if (r1 != r4) goto L39
                r1 = 0
            L39:
                r5.f16167c = r6
                r5.f16165a = r3
                r5.f16166b = r2
                Qj.h<java.lang.Object> r6 = r5.f16169e
                java.lang.Object r5 = r6.emit(r1, r5)
                if (r5 != r0) goto L48
                return r0
            L48:
                r5 = r3
            L49:
                r3 = r5
            L4a:
                Uj.y r5 = Rj.u.f18534c
                r3.f62969a = r5
                goto L50
            L4f:
                throw r1
            L50:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: renamed from: Qj.p$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1", f = "Delay.kt", l = {204}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Pj.t<? super java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f16171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Qj.C1822a0 f16172c;

        /* JADX INFO: renamed from: Qj.p$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Pj.t<java.lang.Object> f16173a;

            /* JADX INFO: renamed from: Qj.p$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1$1", f = "Delay.kt", l = {204}, m = "emit")
            public static final class C0177a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f16174a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ Qj.C1841p.c.a<T> f16175b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public int f16176c;

                public C0177a(Qj.C1841p.c.a<? super T> r1, kotlin.coroutines.Continuation<? super Qj.C1841p.c.a.C0177a> r2) {
                        r0 = this;
                        r0.f16175b = r1
                        r0.<init>(r2)
                        return
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        r1.f16174a = r2
                        int r2 = r1.f16176c
                        r0 = -2147483648(0xffffffff80000000, float:-0.0)
                        r2 = r2 | r0
                        r1.f16176c = r2
                        Qj.p$c$a<T> r2 = r1.f16175b
                        r0 = 0
                        java.lang.Object r1 = r2.emit(r0, r1)
                        return r1
                }
            }

            public a(Pj.t<java.lang.Object> r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f16173a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(T r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                    r4 = this;
                    boolean r0 = r6 instanceof Qj.C1841p.c.a.C0177a
                    if (r0 == 0) goto L13
                    r0 = r6
                    Qj.p$c$a$a r0 = (Qj.C1841p.c.a.C0177a) r0
                    int r1 = r0.f16176c
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f16176c = r1
                    goto L18
                L13:
                    Qj.p$c$a$a r0 = new Qj.p$c$a$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f16174a
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f16176c
                    r3 = 1
                    if (r2 == 0) goto L2f
                    if (r2 != r3) goto L27
                    p020ai.r.b(r6)
                    goto L41
                L27:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L2f:
                    p020ai.r.b(r6)
                    if (r5 != 0) goto L36
                    Uj.y r5 = Rj.u.f18532a
                L36:
                    r0.f16176c = r3
                    Pj.t<java.lang.Object> r4 = r4.f16173a
                    java.lang.Object r4 = r4.I(r5, r0)
                    if (r4 != r1) goto L41
                    return r1
                L41:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public c(Qj.C1822a0 r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f16172c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Qj.p$c r0 = new Qj.p$c
                Qj.a0 r1 = r1.f16172c
                r0.<init>(r1, r3)
                r0.f16171b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Pj.t<? super java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Pj.t r1 = (Pj.t) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Qj.p$c r0 = (Qj.C1841p.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f16170a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L2c
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.f16171b
                Pj.t r4 = (Pj.t) r4
                Qj.p$c$a r1 = new Qj.p$c$a
                r1.<init>(r4)
                r3.f16170a = r2
                Qj.a0 r4 = r3.f16172c
                java.lang.Object r3 = r4.collect(r1, r3)
                if (r3 != r0) goto L2c
                return r0
            L2c:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public C1841p(Qj.C1840o r1, Qj.C1822a0 r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f16160f = r1
            r0.f16161g = r2
            r1 = 3
            r0.<init>(r1, r3)
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(Nj.G r3, Qj.InterfaceC1833h<java.lang.Object> r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r2 = this;
            Nj.G r3 = (Nj.G) r3
            Qj.h r4 = (Qj.InterfaceC1833h) r4
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            Qj.p r0 = new Qj.p
            Qj.o r1 = r2.f16160f
            Qj.a0 r2 = r2.f16161g
            r0.<init>(r1, r2, r5)
            r0.f16158d = r3
            r0.f16159e = r4
            kotlin.Unit r2 = kotlin.Unit.f62964a
            java.lang.Object r2 = r0.invokeSuspend(r2)
            return r2
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            r20 = this;
            r0 = r20
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f16157c
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L3a
            if (r2 == r6) goto L2a
            if (r2 != r5) goto L22
            kotlin.jvm.internal.F r2 = r0.f16155a
            java.lang.Object r8 = r0.f16159e
            Pj.v r8 = (Pj.v) r8
            java.lang.Object r9 = r0.f16158d
            Qj.h r9 = (Qj.InterfaceC1833h) r9
            p020ai.r.b(r21)
            r10 = r9
            r9 = r8
        L20:
            r8 = r2
            goto L58
        L22:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2a:
            kotlin.jvm.internal.E r2 = r0.f16156b
            kotlin.jvm.internal.F r8 = r0.f16155a
            java.lang.Object r9 = r0.f16159e
            Pj.v r9 = (Pj.v) r9
            java.lang.Object r10 = r0.f16158d
            Qj.h r10 = (Qj.InterfaceC1833h) r10
            p020ai.r.b(r21)
            goto L96
        L3a:
            p020ai.r.b(r21)
            java.lang.Object r2 = r0.f16158d
            Nj.G r2 = (Nj.G) r2
            java.lang.Object r8 = r0.f16159e
            Qj.h r8 = (Qj.InterfaceC1833h) r8
            Qj.p$c r9 = new Qj.p$c
            Qj.a0 r10 = r0.f16161g
            r9.<init>(r10, r7)
            Pj.s r2 = Pj.r.b(r2, r3, r9, r4)
            kotlin.jvm.internal.F r9 = new kotlin.jvm.internal.F
            r9.<init>()
            r10 = r8
            r8 = r9
            r9 = r2
        L58:
            T r2 = r8.f62969a
            Uj.y r11 = Rj.u.f18534c
            if (r2 == r11) goto L106
            kotlin.jvm.internal.E r2 = new kotlin.jvm.internal.E
            r2.<init>()
            T r11 = r8.f62969a
            if (r11 == 0) goto L98
            Uj.y r11 = Rj.u.f18532a
            Qj.o r12 = r0.f16160f
            long r12 = r12.f16142b
            java.lang.Long r12 = java.lang.Long.valueOf(r12)
            long r12 = r12.longValue()
            r2.f62968a = r12
            r14 = 0
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 < 0) goto L9e
            if (r12 != 0) goto L98
            T r12 = r8.f62969a
            if (r12 != r11) goto L84
            r12 = r7
        L84:
            r0.f16158d = r10
            r0.f16159e = r9
            r0.f16155a = r8
            r0.f16156b = r2
            r0.f16157c = r6
            java.lang.Object r11 = r10.emit(r12, r0)
            if (r11 != r1) goto L96
            goto L105
        L96:
            r8.f62969a = r7
        L98:
            r19 = r8
            r8 = r2
            r2 = r19
            goto La6
        L9e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Debounce timeout should not be negative"
            r0.<init>(r1)
            throw r0
        La6:
            Yj.d r12 = new Yj.d
            ei.e r11 = r0.getContext()
            r12.<init>(r11)
            T r11 = r2.f62969a
            if (r11 == 0) goto Lda
            long r13 = r8.f62968a
            Qj.p$a r8 = new Qj.p$a
            r8.<init>(r10, r7, r2)
            Yj.b r11 = new Yj.b
            r11.<init>(r13)
            Yj.a r14 = Yj.a.f27430a
            java.lang.String r13 = "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>"
            kotlin.jvm.internal.l.e(r14, r13)
            kotlin.jvm.internal.J.d(r4, r14)
            Yj.g$a r15 = Yj.g.a.f27459a
            r13 = r11
            Yj.d$a r11 = new Yj.d$a
            Uj.y r16 = Yj.g.f27458e
            r18 = 0
            r17 = r8
            r11.<init>(r12, r13, r14, r15, r16, r17, r18)
            r12.i(r11, r3)
        Lda:
            Yj.c r8 = r9.A()
            Qj.p$b r11 = new Qj.p$b
            r11.<init>(r10, r7, r2)
            r12.h(r8, r11)
            r0.f16158d = r10
            r0.f16159e = r9
            r0.f16155a = r2
            r0.f16156b = r7
            r0.f16157c = r5
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = Yj.d.f27435f
            java.lang.Object r8 = r8.get(r12)
            boolean r8 = r8 instanceof Yj.d.a
            if (r8 == 0) goto Lff
            java.lang.Object r8 = r12.e(r0)
            goto L103
        Lff:
            java.lang.Object r8 = r12.f(r0)
        L103:
            if (r8 != r1) goto L20
        L105:
            return r1
        L106:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
