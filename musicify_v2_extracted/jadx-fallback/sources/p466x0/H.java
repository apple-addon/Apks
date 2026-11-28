package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p446w0.i6 f82522a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$2$1", f = "BasicTooltip.kt", l = {249}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f82523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f82524b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p173i1.E f82525c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p446w0.i6 f82526d;

        /* JADX INFO: renamed from: x0.H$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$2$1$1", f = "BasicTooltip.kt", l = {253}, m = "invokeSuspend")
        public static final class C0878a extends p150gi.h implements p308oi.p<p173i1.InterfaceC5046c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public p173i1.EnumC5059p f82527a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f82528b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f82529c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Nj.G f82530d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ p446w0.i6 f82531e;

            /* JADX INFO: renamed from: x0.H$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$2$1$1$1", f = "BasicTooltip.kt", l = {258}, m = "invokeSuspend")
            public static final class C0879a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f82532a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ p446w0.i6 f82533b;

                public C0879a(p446w0.i6 r1, kotlin.coroutines.Continuation r2) {
                        r0 = this;
                        r0.f82533b = r1
                        r1 = 2
                        r0.<init>(r1, r2)
                        return
                }

                @Override // p150gi.a
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                        r0 = this;
                        x0.H$a$a$a r1 = new x0.H$a$a$a
                        w0.i6 r0 = r0.f82533b
                        r1.<init>(r0, r2)
                        return r1
                }

                @Override // p308oi.p
                public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                        r0 = this;
                        Nj.G r1 = (Nj.G) r1
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                        x0.H$a$a$a r0 = (x0.H.a.C0878a.C0879a) r0
                        kotlin.Unit r1 = kotlin.Unit.f62964a
                        java.lang.Object r0 = r0.invokeSuspend(r1)
                        return r0
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                        r3 = this;
                        fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                        int r1 = r3.f82532a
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
                        K.O0 r4 = K.O0.UserInput
                        r3.f82532a = r2
                        w0.i6 r1 = r3.f82533b
                        java.lang.Object r3 = r1.c(r4, r3)
                        if (r3 != r0) goto L25
                        return r0
                    L25:
                        kotlin.Unit r3 = kotlin.Unit.f62964a
                        return r3
                }
            }

            public C0878a(Nj.G r1, p446w0.i6 r2, kotlin.coroutines.Continuation r3) {
                    r0 = this;
                    r0.f82530d = r1
                    r0.f82531e = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    x0.H$a$a r0 = new x0.H$a$a
                    Nj.G r1 = r2.f82530d
                    w0.i6 r2 = r2.f82531e
                    r0.<init>(r1, r2, r4)
                    r0.f82529c = r3
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(p173i1.InterfaceC5046c r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    i1.c r1 = (p173i1.InterfaceC5046c) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    x0.H$a$a r0 = (x0.H.a.C0878a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                    r7 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r7.f82528b
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    i1.p r1 = r7.f82527a
                    java.lang.Object r3 = r7.f82529c
                    i1.c r3 = (p173i1.InterfaceC5046c) r3
                    p020ai.r.b(r8)
                    goto L32
                L13:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L1b:
                    p020ai.r.b(r8)
                    java.lang.Object r8 = r7.f82529c
                    i1.c r8 = (p173i1.InterfaceC5046c) r8
                    i1.p r1 = p173i1.EnumC5059p.Main
                    r3 = r8
                L25:
                    r7.f82529c = r3
                    r7.f82527a = r1
                    r7.f82528b = r2
                    java.lang.Object r8 = r3.H1(r1, r7)
                    if (r8 != r0) goto L32
                    return r0
                L32:
                    i1.o r8 = (p173i1.C5058o) r8
                    java.lang.Object r4 = r8.f59518a
                    r5 = 0
                    java.lang.Object r4 = r4.get(r5)
                    i1.x r4 = (p173i1.x) r4
                    int r4 = r4.f59539i
                    r5 = 2
                    if (r4 != r5) goto L25
                    int r8 = r8.f59523f
                    r4 = 4
                    w0.i6 r5 = r7.f82531e
                    if (r8 != r4) goto L56
                    x0.H$a$a$a r8 = new x0.H$a$a$a
                    r4 = 0
                    r8.<init>(r5, r4)
                    r5 = 3
                    Nj.G r6 = r7.f82530d
                    Nj.C1699g.c(r6, r4, r4, r8, r5)
                    goto L25
                L56:
                    r4 = 5
                    if (r8 != r4) goto L25
                    r5.a()
                    goto L25
            }
        }

        public a(p173i1.E r1, p446w0.i6 r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f82525c = r1
                r0.f82526d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                x0.H$a r0 = new x0.H$a
                i1.E r1 = r2.f82525c
                w0.i6 r2 = r2.f82526d
                r0.<init>(r1, r2, r4)
                r0.f82524b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                x0.H$a r0 = (x0.H.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f82523a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L2f
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.f82524b
                Nj.G r6 = (Nj.G) r6
                x0.H$a$a r1 = new x0.H$a$a
                w0.i6 r3 = r5.f82526d
                r4 = 0
                r1.<init>(r6, r3, r4)
                r5.f82523a = r2
                i1.E r6 = r5.f82525c
                java.lang.Object r5 = r6.F0(r1, r5)
                if (r5 != r0) goto L2f
                return r0
            L2f:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public H(p446w0.i6 r1) {
            r0 = this;
            r0.<init>()
            r0.f82522a = r1
            return
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final java.lang.Object invoke(p173i1.E r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            x0.H$a r0 = new x0.H$a
            w0.i6 r2 = r2.f82522a
            r1 = 0
            r0.<init>(r3, r2, r1)
            java.lang.Object r2 = Nj.H.e(r0, r4)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L11
            return r2
        L11:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
