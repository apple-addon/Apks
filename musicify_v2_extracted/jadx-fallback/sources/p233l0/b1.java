package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b1 extends p291o1.AbstractC5575m implements p291o1.r, p312p1.Q0, p291o1.G0, p291o1.InterfaceC5584t, p291o1.D0, p133g1.f, p291o1.InterfaceC5565h, p271n1.f, p291o1.InterfaceC5572k0, p291o1.A, T0.z {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p233l0.m1 f63153Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public p233l0.l1 f63154T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public p251m0.q f63155U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public p024b0.C2991b1 f63156V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f63157W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public p024b0.T0 f63158X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f63159Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public Q.k f63160Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f63161a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Qj.i0<kotlin.Unit> f63162b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final K.C1545l0 f63163c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final p173i1.O f63164d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Q.g f63165e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final R0.l f63166f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public p312p1.r1 f63167g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Nj.J0 f63168h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final p233l0.C5274d f63169i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final K.C1525b0 f63170j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public Nj.J0 f63171k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final Q9.f f63172l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final p506z0.C0 f63173m0;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$10$1", f = "TextFieldDecoratorModifier.kt", l = {666}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p233l0.b1 f63175b;

        public a(p233l0.b1 r1, kotlin.coroutines.Continuation<? super l0.b1.a> r2) {
                r0 = this;
                r0.f63175b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                l0.b1$a r1 = new l0.b1$a
                l0.b1 r0 = r0.f63175b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                l0.b1$a r0 = (l0.b1.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f63174a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                l0.b1 r4 = r3.f63175b
                m0.q r4 = r4.f63155U
                r3.f63174a = r2
                java.lang.Object r3 = r4.e(r2, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$11$1", f = "TextFieldDecoratorModifier.kt", l = {671}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p233l0.b1 f63177b;

        public b(p233l0.b1 r1, kotlin.coroutines.Continuation<? super l0.b1.b> r2) {
                r0 = this;
                r0.f63177b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                l0.b1$b r1 = new l0.b1$b
                l0.b1 r0 = r0.f63177b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                l0.b1$b r0 = (l0.b1.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f63176a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                l0.b1 r4 = r3.f63177b
                m0.q r4 = r4.f63155U
                r3.f63176a = r2
                java.lang.Object r3 = r4.f(r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$12$1", f = "TextFieldDecoratorModifier.kt", l = {678}, m = "invokeSuspend", v = 1)
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p233l0.b1 f63179b;

        public c(p233l0.b1 r1, kotlin.coroutines.Continuation<? super l0.b1.c> r2) {
                r0 = this;
                r0.f63179b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                l0.b1$c r1 = new l0.b1$c
                l0.b1 r0 = r0.f63179b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                l0.b1$c r0 = (l0.b1.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f63178a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                l0.b1 r4 = r3.f63179b
                m0.q r4 = r4.f63155U
                r3.f63178a = r2
                java.lang.Object r3 = r4.s(r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$2$2", f = "TextFieldDecoratorModifier.kt", l = {565}, m = "invokeSuspend", v = 1)
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p233l0.b1 f63181b;

        public d(p233l0.b1 r1, kotlin.coroutines.Continuation<? super l0.b1.d> r2) {
                r0 = this;
                r0.f63181b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                l0.b1$d r1 = new l0.b1$d
                l0.b1 r0 = r0.f63181b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                l0.b1$d r0 = (l0.b1.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f63180a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L44
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                r4.f63180a = r2
                l0.b1 r5 = r4.f63181b
                r5.getClass()
                N5.Y r1 = new N5.Y
                r3 = 8
                r1.<init>(r5, r3)
                Qj.m0 r1 = C4.f.l(r1)
                Qj.D r1 = com.apple.android.music.library3.Q0.p(r1, r2)
                Qj.I r1 = com.apple.android.music.library3.Q0.F(r1, r2)
                I9.l r2 = new I9.l
                r3 = 1
                r2.<init>(r5, r3)
                java.lang.Object r4 = r1.collect(r2, r4)
                if (r4 != r0) goto L3f
                goto L41
            L3f:
                kotlin.Unit r4 = kotlin.Unit.f62964a
            L41:
                if (r4 != r0) goto L44
                return r0
            L44:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1", f = "TextFieldDecoratorModifier.kt", l = {810}, m = "invokeSuspend", v = 1)
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p233l0.b1 f63183b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ M.a f63184c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1$1", f = "TextFieldDecoratorModifier.kt", l = {811}, m = "invokeSuspend", v = 1)
        public static final class a extends p150gi.i implements p308oi.p<p312p1.V0, kotlin.coroutines.Continuation<?>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f63185a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f63186b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ p233l0.b1 f63187c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ M.a f63188d;

            /* JADX INFO: renamed from: l0.b1$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final /* synthetic */ class C0750a extends kotlin.jvm.internal.C5257a implements p308oi.l<E1.C1057p, kotlin.Unit> {
                @Override // p308oi.l
                public final kotlin.Unit invoke(E1.C1057p r2) {
                        r1 = this;
                        E1.p r2 = (E1.C1057p) r2
                        int r2 = r2.f3146a
                        java.lang.Object r1 = r1.f62973a
                        l0.b1 r1 = (p233l0.b1) r1
                        r1.getClass()
                        r0 = 6
                        if (r2 != r0) goto L1b
                        z0.E1 r2 = p312p1.C5675o0.f67967i
                        java.lang.Object r1 = p291o1.C5567i.a(r1, r2)
                        T0.o r1 = (T0.InterfaceC2347o) r1
                        r2 = 1
                        r1.d(r2)
                        goto L35
                    L1b:
                        r0 = 5
                        if (r2 != r0) goto L2b
                        z0.E1 r2 = p312p1.C5675o0.f67967i
                        java.lang.Object r1 = p291o1.C5567i.a(r1, r2)
                        T0.o r1 = (T0.InterfaceC2347o) r1
                        r2 = 2
                        r1.d(r2)
                        goto L35
                    L2b:
                        r0 = 7
                        if (r2 != r0) goto L35
                        p1.a1 r1 = r1.x2()
                        r1.b()
                    L35:
                        kotlin.Unit r1 = kotlin.Unit.f62964a
                        return r1
                }
            }

            public a(p233l0.b1 r1, M.a r2, kotlin.coroutines.Continuation<? super l0.b1.e.a> r3) {
                    r0 = this;
                    r0.f63187c = r1
                    r0.f63188d = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    l0.b1$e$a r0 = new l0.b1$e$a
                    l0.b1 r1 = r2.f63187c
                    M.a r2 = r2.f63188d
                    r0.<init>(r1, r2, r4)
                    r0.f63186b = r3
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(p312p1.V0 r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    p1.V0 r1 = (p312p1.V0) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    l0.b1$e$a r0 = (l0.b1.e.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                    r14 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r14.f63185a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 == r2) goto L11
                    java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                    java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                    r14.<init>(r15)
                    throw r14
                L11:
                    p020ai.r.b(r15)
                    goto L61
                L15:
                    p020ai.r.b(r15)
                    java.lang.Object r15 = r14.f63186b
                    r3 = r15
                    p1.V0 r3 = (p312p1.V0) r3
                    l0.b1 r15 = r14.f63187c
                    l0.m1 r4 = r15.f63153Q
                    l0.l1 r5 = r15.f63154T
                    b0.T0 r1 = r15.f63158X
                    boolean r6 = r15.f63159Y
                    E1.q r6 = r1.c(r6)
                    l0.b1$e$a$a r7 = new l0.b1$e$a$a
                    java.lang.String r12 = "onImeActionPerformed-KlQnJC8(I)Z"
                    r13 = 8
                    r8 = 1
                    l0.b1 r9 = r14.f63187c
                    java.lang.Class<l0.b1> r10 = p233l0.b1.class
                    java.lang.String r11 = "onImeActionPerformed"
                    r7.<init>(r8, r9, r10, r11, r12, r13)
                    r1 = r9
                    Ba.i r9 = new Ba.i
                    r8 = 8
                    r9.<init>(r1, r8)
                    Qj.i0<kotlin.Unit> r10 = r1.f63162b0
                    z0.E1 r8 = p312p1.C5675o0.f67976s
                    java.lang.Object r1 = p291o1.C5567i.a(r1, r8)
                    r11 = r1
                    p1.p1 r11 = (p312p1.p1) r11
                    S.g0 r12 = new S.g0
                    r1 = 6
                    r12.<init>(r15, r1)
                    r14.f63185a = r2
                    r8 = r7
                    M.a r7 = r14.f63188d
                    r13 = r14
                    fi.a r14 = p233l0.C5286j.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                    if (r14 != r0) goto L61
                    return r0
                L61:
                    ai.h r14 = new ai.h
                    r14.<init>()
                    throw r14
            }
        }

        public e(p233l0.b1 r1, M.a r2, kotlin.coroutines.Continuation<? super l0.b1.e> r3) {
                r0 = this;
                r0.f63183b = r1
                r0.f63184c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                l0.b1$e r2 = new l0.b1$e
                l0.b1 r0 = r1.f63183b
                M.a r1 = r1.f63184c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                l0.b1$e r0 = (l0.b1.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f63182a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 == r2) goto L11
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L11:
                p020ai.r.b(r6)
                goto L2b
            L15:
                p020ai.r.b(r6)
                l0.b1$e$a r6 = new l0.b1$e$a
                l0.b1 r1 = r5.f63183b
                M.a r3 = r5.f63184c
                r4 = 0
                r6.<init>(r1, r3, r4)
                r5.f63182a = r2
                fi.a r5 = p312p1.R0.a(r1, r6, r5)
                if (r5 != r0) goto L2b
                return r0
            L2b:
                ai.h r5 = new ai.h
                r5.<init>()
                throw r5
        }
    }

    public b1(p233l0.m1 r1, p233l0.l1 r2, p251m0.q r3, p024b0.C2991b1 r4, boolean r5, p024b0.T0 r6, boolean r7, Q.k r8, boolean r9, Qj.i0 r10) {
            r0 = this;
            r0.<init>()
            r0.f63153Q = r1
            r0.f63154T = r2
            r0.f63155U = r3
            r0.f63156V = r4
            r0.f63157W = r5
            r0.f63158X = r6
            r0.f63159Y = r7
            r0.f63160Z = r8
            r0.f63161a0 = r9
            r0.f63162b0 = r10
            Ck.h0 r1 = new Ck.h0
            r2 = 12
            r1.<init>(r0, r2)
            r3.f64751m = r1
            K.l0 r1 = new K.l0
            Ck.j0 r2 = new Ck.j0
            r3 = 3
            r2.<init>(r0, r3)
            r3 = 2
            r1.<init>(r8, r2, r3)
            r0.f63163c0 = r1
            l0.e1 r1 = new l0.e1
            r1.<init>(r0)
            i1.T r1 = p173i1.M.a(r1)
            r0.r2(r1)
            r0.f63164d0 = r1
            Yb.a r1 = new Yb.a
            r2 = 5
            r1.<init>(r0, r2)
            l0.W0 r5 = new l0.W0
            r2 = 0
            r5.<init>(r0, r2)
            K.P r4 = new K.P
            r2 = 8
            r4.<init>(r0, r2)
            b9.a r6 = new b9.a
            r2 = 5
            r6.<init>(r0, r2)
            Vb.B r7 = new Vb.B
            r2 = 8
            r7.<init>(r0, r2)
            Fj.n r8 = new Fj.n
            r2 = 9
            r8.<init>(r0, r2)
            D0.b r9 = new D0.b
            r2 = 8
            r9.<init>(r0, r2)
            U5.G r2 = new U5.G
            r3 = 9
            r2.<init>(r1, r3)
            l0.g1 r3 = new l0.g1
            r3.<init>(r4, r5, r6, r7, r8, r9)
            R0.h r1 = new R0.h
            R0.i r4 = new R0.i
            r4.<init>(r2, r3)
            r2 = 1
            r1.<init>(r4, r2)
            r0.r2(r1)
            r0.f63166f0 = r1
            l0.d r1 = new l0.d
            r1.<init>()
            r0.f63169i0 = r1
            K.b0 r1 = new K.b0
            r2 = 8
            r1.<init>(r0, r2)
            r0.f63170j0 = r1
            Q9.f r1 = new Q9.f
            r2 = 9
            r1.<init>(r0, r2)
            r0.f63172l0 = r1
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            z0.C0 r1 = C4.f.h(r1)
            r0.f63173m0 = r1
            return
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L r11) {
            r10 = this;
            r0 = 9
            r1 = 4
            r2 = 7
            l0.m1 r3 = r10.f63153Q
            k0.e r3 = r3.f63325a
            k0.b r3 = r3.b()
            long r4 = r3.f61739d
            z1.c r6 = new z1.c
            l0.m1 r7 = r10.f63153Q
            k0.e r7 = r7.f63325a
            k0.b r7 = r7.b()
            java.lang.CharSequence r7 = r7.f61738c
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            vi.l<java.lang.Object>[] r7 = p447w1.H.f80111a
            w1.K<z1.c> r7 = p447w1.D.f80054E
            vi.l<java.lang.Object>[] r8 = p447w1.H.f80111a
            r9 = 18
            r9 = r8[r9]
            r11.d(r7, r6)
            z1.c r6 = new z1.c
            java.lang.CharSequence r7 = r3.f61738c
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            w1.K<z1.c> r7 = p447w1.D.f80055F
            r9 = 19
            r9 = r8[r9]
            r11.d(r7, r6)
            w1.K<z1.W> r6 = p447w1.D.f80056G
            r7 = 20
            r7 = r8[r7]
            z1.W r7 = new z1.W
            r7.<init>(r4)
            r11.d(r6, r7)
            boolean r6 = r10.f63157W
            if (r6 != 0) goto L57
            p447w1.H.a(r11)
        L57:
            boolean r6 = r10.f63161a0
            if (r6 == 0) goto L62
            w1.K<kotlin.Unit> r6 = p447w1.D.f80060K
            kotlin.Unit r7 = kotlin.Unit.f62964a
            r11.d(r6, r7)
        L62:
            boolean r6 = r10.f63157W
            w1.K<java.lang.Boolean> r7 = p447w1.D.f80063N
            r9 = 26
            r8 = r8[r9]
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r6)
            r11.d(r7, r8)
            P0.e r7 = P0.m.a.f15268a
            p447w1.H.g(r11, r7)
            P0.g r7 = new P0.g
            android.view.autofill.AutofillValue r3 = android.view.autofill.AutofillValue.forText(r3)
            r7.<init>(r3)
            p447w1.H.j(r11, r7)
            l0.V0 r3 = new l0.V0
            r3.<init>(r6, r10)
            p447w1.H.d(r11, r3)
            b0.T0 r3 = r10.f63158X
            int r3 = r3.f34372c
            r7 = 6
            if (r3 != r7) goto L9c
            P0.n$a r3 = P0.n.f15270a
            r3.getClass()
            P0.f r3 = P0.n.a.f15273c
            p447w1.H.i(r11, r3)
            goto Lc4
        L9c:
            if (r3 != r2) goto La9
            P0.n$a r3 = P0.n.f15270a
            r3.getClass()
            P0.f r3 = P0.n.a.f15272b
            p447w1.H.i(r11, r3)
            goto Lc4
        La9:
            r7 = 8
            if (r3 != r7) goto Lb8
            P0.n$a r3 = P0.n.f15270a
            r3.getClass()
            P0.f r3 = P0.n.a.f15272b
            p447w1.H.i(r11, r3)
            goto Lc4
        Lb8:
            if (r3 != r1) goto Lc4
            P0.n$a r3 = P0.n.f15270a
            r3.getClass()
            P0.f r3 = P0.n.a.f15274d
            p447w1.H.i(r11, r3)
        Lc4:
            D0.g r3 = new D0.g
            r3.<init>(r10, r2)
            p447w1.H.b(r11, r3)
            r2 = 0
            if (r6 == 0) goto Led
            l0.X0 r3 = new l0.X0
            r3.<init>(r6, r10)
            w1.K<w1.a<oi.l<z1.c, java.lang.Boolean>>> r7 = p447w1.C6561p.f80163k
            w1.a r8 = new w1.a
            r8.<init>(r2, r3)
            r11.d(r7, r8)
            l0.Y0 r3 = new l0.Y0
            r3.<init>(r6, r10)
            w1.K<w1.a<oi.l<z1.c, java.lang.Boolean>>> r7 = p447w1.C6561p.f80166o
            w1.a r8 = new w1.a
            r8.<init>(r2, r3)
            r11.d(r7, r8)
        Led:
            l0.Z0 r3 = new l0.Z0
            r7 = 0
            r3.<init>(r10, r7)
            w1.K<w1.a<oi.q<java.lang.Integer, java.lang.Integer, java.lang.Boolean, java.lang.Boolean>>> r7 = p447w1.C6561p.f80162j
            w1.a r8 = new w1.a
            r8.<init>(r2, r3)
            r11.d(r7, r8)
            b0.T0 r3 = r10.f63158X
            int r3 = r3.a()
            l0.a1 r7 = new l0.a1
            r7.<init>(r10, r3)
            p447w1.H.e(r11, r3, r7)
            F7.f r3 = new F7.f
            r7 = 12
            r3.<init>(r10, r7)
            w1.K<w1.a<oi.a<java.lang.Boolean>>> r7 = p447w1.C6561p.f80154b
            w1.a r8 = new w1.a
            r8.<init>(r2, r3)
            r11.d(r7, r8)
            F7.g r3 = new F7.g
            r3.<init>(r10, r0)
            w1.K<w1.a<oi.a<java.lang.Boolean>>> r7 = p447w1.C6561p.f80155c
            w1.a r8 = new w1.a
            r8.<init>(r2, r3)
            r11.d(r7, r8)
            boolean r3 = p507z1.W.d(r4)
            if (r3 != 0) goto L157
            boolean r3 = r10.f63161a0
            if (r3 != 0) goto L157
            com.apple.android.music.library2.q r3 = new com.apple.android.music.library2.q
            r3.<init>(r10, r1)
            w1.K<w1.a<oi.a<java.lang.Boolean>>> r1 = p447w1.C6561p.f80168q
            w1.a r4 = new w1.a
            r4.<init>(r2, r3)
            r11.d(r1, r4)
            boolean r1 = r10.f63157W
            if (r1 == 0) goto L157
            Ck.e0 r1 = new Ck.e0
            r1.<init>(r10, r0)
            w1.K<w1.a<oi.a<java.lang.Boolean>>> r0 = p447w1.C6561p.f80169r
            w1.a r3 = new w1.a
            r3.<init>(r2, r1)
            r11.d(r0, r3)
        L157:
            if (r6 == 0) goto L16a
            N5.T r0 = new N5.T
            r1 = 11
            r0.<init>(r10, r1)
            w1.K<w1.a<oi.a<java.lang.Boolean>>> r1 = p447w1.C6561p.f80170s
            w1.a r3 = new w1.a
            r3.<init>(r2, r0)
            r11.d(r1, r3)
        L16a:
            b0.b1 r0 = r10.f63156V
            if (r0 == 0) goto L171
            r0.getClass()
        L171:
            boolean r0 = r10.f63157W
            if (r0 == 0) goto L17a
            K.l0 r10 = r10.f63163c0
            r10.I0(r11)
        L17a:
            return
    }

    @Override // p133g1.f
    public final boolean O0(android.view.KeyEvent r10) {
            r9 = this;
            l0.m1 r0 = r9.f63153Q
            m0.q r1 = r9.f63155U
            z0.E1 r2 = p312p1.C5675o0.f67967i
            java.lang.Object r2 = p291o1.C5567i.a(r9, r2)
            T0.o r2 = (T0.InterfaceC2347o) r2
            r9.x2()
            l0.d r9 = r9.f63169i0
            r9.getClass()
            k0.b r9 = r0.d()
            long r2 = r9.f61739d
            boolean r9 = p507z1.W.d(r2)
            r0 = 0
            if (r9 != 0) goto L66
            int r9 = r10.getKeyCode()
            r2 = 4
            if (r9 != r2) goto L66
            int r9 = p133g1.c.j(r10)
            r10 = 1
            if (r9 != r10) goto L66
            l0.m1 r9 = r1.f64740a
            k0.b r2 = r9.d()
            long r2 = r2.f61739d
            boolean r2 = p507z1.W.d(r2)
            if (r2 != 0) goto L5d
            b0.b1 r2 = r9.f63326b
            n0.c r3 = p270n0.c.MergeIfPossible
            k0.e r9 = r9.f63325a
            k0.a r4 = r9.f61749b
            l0.n r4 = r4.a()
            r4.b()
            k0.a r4 = r9.f61749b
            long r5 = r4.f61732d
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r7
            int r5 = (int) r5
            Re.M.g(r4, r5, r5)
            p213k0.e.a(r9, r2, r10, r3)
        L5d:
            r1.v(r0)
            m0.L r9 = p251m0.L.None
            r1.w(r9)
            r0 = r10
        L66:
            return r0
    }

    @Override // p291o1.G0
    public final boolean X1() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p291o1.A
    public final void f(long r1) {
            r0 = this;
            R0.l r0 = r0.f63166f0
            r0.f(r1)
            return
    }

    @Override // p133g1.f
    public final boolean g1(android.view.KeyEvent r11) {
            r10 = this;
            l0.m1 r2 = r10.f63153Q
            l0.l1 r3 = r10.f63154T
            m0.q r4 = r10.f63155U
            p1.a1 r6 = r10.x2()
            boolean r7 = r10.f63157W
            boolean r8 = r10.f63159Y
            I.s0 r9 = new I.s0
            r0 = 7
            r9.<init>(r10, r0)
            l0.d r0 = r10.f63169i0
            K.b0 r5 = r10.f63170j0
            r1 = r11
            boolean r10 = r0.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    @Override // p291o1.r
    public final void i(p291o1.H r15) {
            r14 = this;
            r15.Z1()
            z0.C0 r0 = r14.f63173m0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L44
            z0.T r0 = p024b0.C3010i.f34527a
            java.lang.Object r0 = p291o1.C5567i.a(r14, r0)
            V0.v r0 = (V0.AbstractC2555v) r0
            z0.T r1 = p024b0.C3010i.f34528b
            java.lang.Object r14 = p291o1.C5567i.a(r14, r1)
            V0.y r14 = (V0.C2558y) r14
            long r1 = r14.f23313a
            r14 = 1308617531(0x4dffeb3b, float:5.3670077E8)
            long r3 = F3.m.c(r14)
            boolean r14 = V0.C2558y.c(r1, r3)
            if (r14 != 0) goto L35
            V0.i0 r0 = new V0.i0
            r0.<init>(r1)
        L35:
            r4 = r0
            r11 = 0
            r12 = 0
            r5 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r13 = 126(0x7e, float:1.77E-43)
            r3 = r15
            X0.e.J1(r3, r4, r5, r7, r9, r10, r11, r12, r13)
        L44:
            return
    }

    @Override // p291o1.A
    public final void j(p252m1.A r1) {
            r0 = this;
            R0.l r0 = r0.f63166f0
            r0.j(r1)
            return
    }

    @Override // O0.i.c
    public final void j2() {
            r2 = this;
            I.Q r0 = new I.Q
            r1 = 11
            r0.<init>(r2, r1)
            p291o1.C5574l0.a(r2, r0)
            m0.q r0 = r2.f63155U
            Q9.f r1 = r2.f63172l0
            r0.f64752n = r1
            boolean r0 = r2.f63157W
            if (r0 == 0) goto L19
            K.l0 r0 = r2.f63163c0
            r2.r2(r0)
        L19:
            return
    }

    @Override // O0.i.c
    public final void k2() {
            r1 = this;
            r1.u2()
            m0.q r1 = r1.f63155U
            r0 = 0
            r1.f64752n = r0
            return
    }

    @Override // p291o1.InterfaceC5584t
    public final void m(p291o1.AbstractC5558d0 r2) {
            r1 = this;
            l0.l1 r0 = r1.f63154T
            z0.C0 r0 = r0.f63320e
            r0.setValue(r2)
            boolean r0 = r1.f63157W
            if (r0 == 0) goto L10
            K.l0 r1 = r1.f63163c0
            r1.m(r2)
        L10:
            return
    }

    @Override // p291o1.D0
    public final void m1() {
            r0 = this;
            i1.O r0 = r0.f63164d0
            r0.m1()
            return
    }

    @Override // p291o1.D0
    public final void p0(p173i1.C5058o r1, p173i1.EnumC5059p r2, long r3) {
            r0 = this;
            i1.O r0 = r0.f63164d0
            r0.p0(r1, r2, r3)
            return
    }

    @Override // p291o1.InterfaceC5572k0
    public final void u0() {
            r2 = this;
            I.Q r0 = new I.Q
            r1 = 11
            r0.<init>(r2, r1)
            p291o1.C5574l0.a(r2, r0)
            return
    }

    public final void u2() {
            r2 = this;
            Nj.J0 r0 = r2.f63171k0
            r1 = 0
            if (r0 == 0) goto L8
            r0.a(r1)
        L8:
            r2.f63171k0 = r1
            Qj.i0<kotlin.Unit> r2 = r2.f63162b0
            if (r2 == 0) goto L11
            r2.h()
        L11:
            return
    }

    public final void v2() {
            r3 = this;
            Q.g r0 = r3.f63165e0
            if (r0 == 0) goto L11
            Q.k r1 = r3.f63160Z
            Q.h r2 = new Q.h
            r2.<init>(r0)
            r1.a(r2)
            r0 = 0
            r3.f63165e0 = r0
        L11:
            return
    }

    public final boolean w2() {
            r1 = this;
            K.l0 r0 = r1.f63163c0
            T0.I r0 = r0.f9735X
            T0.G r0 = r0.H()
            T0.H r0 = (T0.H) r0
            boolean r0 = r0.a()
            if (r0 == 0) goto L1c
            p1.r1 r1 = r1.f63167g0
            if (r1 == 0) goto L1c
            boolean r1 = r1.b()
            r0 = 1
            if (r1 != r0) goto L1c
            return r0
        L1c:
            r1 = 0
            return r1
    }

    @Override // T0.z
    public final void x1(T0.v r9) {
            r8 = this;
            m0.q r8 = r8.f63155U
            l0.l1 r0 = r8.f64741b
            z1.Q r1 = r0.c()
            U0.d r2 = U0.d.f21744e
            if (r1 != 0) goto Le
            goto Laa
        Le:
            boolean r3 = r8.f64743d
            if (r3 != 0) goto L16
            U0.d r2 = T0.v.a.f20743a
            goto Laa
        L16:
            l0.m1 r3 = r8.f64740a
            k0.b r3 = r3.d()
            long r4 = r3.f61739d
            boolean r4 = p507z1.W.d(r4)
            if (r4 == 0) goto L2a
            U0.d r8 = r8.c(r1, r3)
            r2 = r8
            goto L7b
        L2a:
            long r3 = r3.f61739d
            boolean r8 = p507z1.W.d(r3)
            if (r8 == 0) goto L33
            goto L7b
        L33:
            r8 = 32
            long r5 = r3 >> r8
            int r8 = (int) r5
            z1.s r2 = r1.f86314b
            int r5 = r2.d(r8)
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r3
            int r6 = (int) r6
            int r7 = r2.d(r6)
            if (r5 != r7) goto L6b
            r3 = 1
            float r8 = r1.e(r8, r3)
            float r1 = r1.e(r6, r3)
            U0.d r3 = new U0.d
            float r4 = java.lang.Math.min(r8, r1)
            float r5 = r2.f(r5)
            float r8 = java.lang.Math.max(r8, r1)
            float r1 = r2.b(r7)
            r3.<init>(r4, r5, r8, r1)
            r2 = r3
            goto L7b
        L6b:
            int r8 = p507z1.W.g(r3)
            int r2 = p507z1.W.f(r3)
            V0.k r8 = r1.j(r8, r2)
            U0.d r2 = r8.a()
        L7b:
            m1.A r8 = r0.e()
            if (r8 == 0) goto Laa
            boolean r1 = r8.b()
            r3 = 0
            if (r1 == 0) goto L89
            goto L8a
        L89:
            r8 = r3
        L8a:
            if (r8 != 0) goto L8d
            goto Laa
        L8d:
            m1.A r0 = r0.b()
            if (r0 == 0) goto Laa
            boolean r1 = r0.b()
            if (r1 == 0) goto L9a
            r3 = r0
        L9a:
            if (r3 != 0) goto L9d
            goto Laa
        L9d:
            r0 = 0
            U0.d r8 = r3.N(r8, r0)
            long r0 = r8.f()
            U0.d r2 = r2.k(r0)
        Laa:
            r9.e(r2)
            return
    }

    public final p312p1.InterfaceC5645a1 x2() {
            r1 = this;
            z0.E1 r0 = p312p1.C5675o0.f67973p
            java.lang.Object r1 = p291o1.C5567i.a(r1, r0)
            p1.a1 r1 = (p312p1.InterfaceC5645a1) r1
            if (r1 == 0) goto Lb
            return r1
        Lb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "No software keyboard controller"
            r1.<init>(r0)
            throw r1
    }

    public final void y2(boolean r4) {
            r3 = this;
            if (r4 != 0) goto L11
            b0.T0 r4 = r3.f63158X
            java.lang.Boolean r4 = r4.f34374e
            if (r4 == 0) goto Ld
            boolean r4 = r4.booleanValue()
            goto Le
        Ld:
            r4 = 1
        Le:
            if (r4 != 0) goto L11
            return
        L11:
            M.a r4 = M.c.a(r3)
            Nj.G r0 = r3.f2()
            l0.b1$e r1 = new l0.b1$e
            r2 = 0
            r1.<init>(r3, r4, r2)
            r4 = 3
            Nj.J0 r4 = Nj.C1699g.c(r0, r2, r2, r1, r4)
            r3.f63171k0 = r4
            return
    }
}
