package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p446w0.i6 f82490a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1", f = "BasicTooltip.kt", l = {203}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f82491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f82492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p173i1.E f82493c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p446w0.i6 f82494d;

        /* JADX INFO: renamed from: x0.G$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1", f = "BasicTooltip.kt", l = {210, 216, 238}, m = "invokeSuspend")
        public static final class C0875a extends p150gi.h implements p308oi.p<p173i1.InterfaceC5046c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Qj.j0 f82495a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public p173i1.EnumC5059p f82496b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public long f82497c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f82498d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f82499e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ Nj.G f82500f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ p446w0.i6 f82501g;

            /* JADX INFO: renamed from: x0.G$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1$1", f = "BasicTooltip.kt", l = {217}, m = "invokeSuspend")
            public static final class C0876a extends p150gi.h implements p308oi.p<p173i1.InterfaceC5046c, kotlin.coroutines.Continuation<? super p173i1.x>, java.lang.Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f82502a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f82503b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p173i1.EnumC5059p f82504c;

                public C0876a(p173i1.EnumC5059p r1, kotlin.coroutines.Continuation<? super x0.G.a.C0875a.C0876a> r2) {
                        r0 = this;
                        r0.f82504c = r1
                        r1 = 2
                        r0.<init>(r1, r2)
                        return
                }

                @Override // p150gi.a
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                        r1 = this;
                        x0.G$a$a$a r0 = new x0.G$a$a$a
                        i1.p r1 = r1.f82504c
                        r0.<init>(r1, r3)
                        r0.f82503b = r2
                        return r0
                }

                @Override // p308oi.p
                public final java.lang.Object invoke(p173i1.InterfaceC5046c r1, kotlin.coroutines.Continuation<? super p173i1.x> r2) {
                        r0 = this;
                        i1.c r1 = (p173i1.InterfaceC5046c) r1
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                        x0.G$a$a$a r0 = (x0.G.a.C0875a.C0876a) r0
                        kotlin.Unit r1 = kotlin.Unit.f62964a
                        java.lang.Object r0 = r0.invokeSuspend(r1)
                        return r0
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                        r3 = this;
                        fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                        int r1 = r3.f82502a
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
                        java.lang.Object r4 = r3.f82503b
                        i1.c r4 = (p173i1.InterfaceC5046c) r4
                        r3.f82502a = r2
                        i1.p r1 = r3.f82504c
                        java.lang.Object r3 = O.n1.i(r4, r1, r3)
                        if (r3 != r0) goto L27
                        return r0
                    L27:
                        return r3
                }
            }

            /* JADX INFO: renamed from: x0.G$a$a$b */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1$3", f = "BasicTooltip.kt", l = {224, 227, 227}, m = "invokeSuspend")
            public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public java.lang.Throwable f82505a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f82506b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Qj.j0<java.lang.Boolean> f82507c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p446w0.i6 f82508d;

                /* JADX INFO: renamed from: x0.G$a$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1$3$1", f = "BasicTooltip.kt", l = {}, m = "invokeSuspend")
                public static final class C0877a extends p150gi.i implements p308oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ boolean f82509a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ p446w0.i6 f82510b;

                    public C0877a(p446w0.i6 r1, kotlin.coroutines.Continuation r2) {
                            r0 = this;
                            r0.f82510b = r1
                            r1 = 2
                            r0.<init>(r1, r2)
                            return
                    }

                    @Override // p150gi.a
                    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                            r1 = this;
                            x0.G$a$a$b$a r0 = new x0.G$a$a$b$a
                            w0.i6 r1 = r1.f82510b
                            r0.<init>(r1, r3)
                            java.lang.Boolean r2 = (java.lang.Boolean) r2
                            boolean r1 = r2.booleanValue()
                            r0.f82509a = r1
                            return r0
                    }

                    @Override // p308oi.p
                    public final java.lang.Object invoke(java.lang.Boolean r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                            r0 = this;
                            java.lang.Boolean r1 = (java.lang.Boolean) r1
                            r1.booleanValue()
                            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                            x0.G$a$a$b$a r0 = (x0.G.a.C0875a.b.C0877a) r0
                            kotlin.Unit r1 = kotlin.Unit.f62964a
                            java.lang.Object r0 = r0.invokeSuspend(r1)
                            return r0
                    }

                    @Override // p150gi.a
                    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                            r1 = this;
                            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                            p020ai.r.b(r2)
                            boolean r2 = r1.f82509a
                            if (r2 != 0) goto Le
                            w0.i6 r1 = r1.f82510b
                            r1.a()
                        Le:
                            kotlin.Unit r1 = kotlin.Unit.f62964a
                            return r1
                    }
                }

                public b(Qj.j0 r1, p446w0.i6 r2, kotlin.coroutines.Continuation r3) {
                        r0 = this;
                        r0.f82507c = r1
                        r0.f82508d = r2
                        r1 = 2
                        r0.<init>(r1, r3)
                        return
                }

                @Override // p150gi.a
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                        r1 = this;
                        x0.G$a$a$b r2 = new x0.G$a$a$b
                        Qj.j0<java.lang.Boolean> r0 = r1.f82507c
                        w0.i6 r1 = r1.f82508d
                        r2.<init>(r0, r1, r3)
                        return r2
                }

                @Override // p308oi.p
                public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                        r0 = this;
                        Nj.G r1 = (Nj.G) r1
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                        x0.G$a$a$b r0 = (x0.G.a.C0875a.b) r0
                        kotlin.Unit r1 = kotlin.Unit.f62964a
                        java.lang.Object r0 = r0.invokeSuspend(r1)
                        return r0
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                        r8 = this;
                        fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                        int r1 = r8.f82506b
                        r2 = 0
                        r3 = 3
                        r4 = 2
                        r5 = 1
                        Qj.j0<java.lang.Boolean> r6 = r8.f82507c
                        w0.i6 r7 = r8.f82508d
                        if (r1 == 0) goto L2c
                        if (r1 == r5) goto L26
                        if (r1 == r4) goto L22
                        if (r1 == r3) goto L1c
                        java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                        java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                        r8.<init>(r9)
                        throw r8
                    L1c:
                        java.lang.Throwable r8 = r8.f82505a
                        p020ai.r.b(r9)
                        goto L6d
                    L22:
                        p020ai.r.b(r9)
                        goto L53
                    L26:
                        p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L2a
                        goto L3f
                    L2a:
                        r9 = move-exception
                        goto L56
                    L2c:
                        p020ai.r.b(r9)
                        java.lang.Boolean r9 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L2a
                        r6.a(r9)     // Catch: java.lang.Throwable -> L2a
                        K.O0 r9 = K.O0.PreventUserInput     // Catch: java.lang.Throwable -> L2a
                        r8.f82506b = r5     // Catch: java.lang.Throwable -> L2a
                        java.lang.Object r9 = r7.c(r9, r8)     // Catch: java.lang.Throwable -> L2a
                        if (r9 != r0) goto L3f
                        goto L6b
                    L3f:
                        boolean r9 = r7.b()
                        if (r9 == 0) goto L53
                        x0.G$a$a$b$a r9 = new x0.G$a$a$b$a
                        r9.<init>(r7, r2)
                        r8.f82506b = r4
                        java.lang.Object r8 = com.apple.android.music.library3.Q0.k(r6, r9, r8)
                        if (r8 != r0) goto L53
                        goto L6b
                    L53:
                        kotlin.Unit r8 = kotlin.Unit.f62964a
                        return r8
                    L56:
                        boolean r1 = r7.b()
                        if (r1 == 0) goto L6e
                        x0.G$a$a$b$a r1 = new x0.G$a$a$b$a
                        r1.<init>(r7, r2)
                        r8.f82505a = r9
                        r8.f82506b = r3
                        java.lang.Object r8 = com.apple.android.music.library3.Q0.k(r6, r1, r8)
                        if (r8 != r0) goto L6c
                    L6b:
                        return r0
                    L6c:
                        r8 = r9
                    L6d:
                        r9 = r8
                    L6e:
                        throw r9
                }
            }

            public C0875a(Nj.G r1, p446w0.i6 r2, kotlin.coroutines.Continuation r3) {
                    r0 = this;
                    r0.f82500f = r1
                    r0.f82501g = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    x0.G$a$a r0 = new x0.G$a$a
                    Nj.G r1 = r2.f82500f
                    w0.i6 r2 = r2.f82501g
                    r0.<init>(r1, r2, r4)
                    r0.f82499e = r3
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(p173i1.InterfaceC5046c r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    i1.c r1 = (p173i1.InterfaceC5046c) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    x0.G$a$a r0 = (x0.G.a.C0875a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                    r13 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r13.f82498d
                    r2 = 0
                    r3 = 1
                    r4 = 2
                    r5 = 3
                    if (r1 == 0) goto L4d
                    if (r1 == r3) goto L39
                    if (r1 == r4) goto L24
                    if (r1 != r5) goto L1c
                    java.lang.Object r13 = r13.f82499e
                    Qj.j0 r13 = (Qj.j0) r13
                    p020ai.r.b(r14)     // Catch: java.lang.Throwable -> L19
                    goto Lbf
                L19:
                    r14 = move-exception
                    goto Lcc
                L1c:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                    r13.<init>(r14)
                    throw r13
                L24:
                    i1.p r1 = r13.f82496b
                    Qj.j0 r4 = r13.f82495a
                    java.lang.Object r6 = r13.f82499e
                    i1.c r6 = (p173i1.InterfaceC5046c) r6
                    p020ai.r.b(r14)     // Catch: java.lang.Throwable -> L31 p173i1.C5060q -> L35
                    goto L97
                L31:
                    r14 = move-exception
                    r13 = r4
                    goto Lcc
                L35:
                    r8 = r1
                    r1 = r4
                    goto La1
                L39:
                    long r6 = r13.f82497c
                    i1.p r1 = r13.f82496b
                    Qj.j0 r8 = r13.f82495a
                    java.lang.Object r9 = r13.f82499e
                    i1.c r9 = (p173i1.InterfaceC5046c) r9
                    p020ai.r.b(r14)
                    r10 = r8
                    r8 = r1
                    r1 = r10
                    r11 = r6
                    r6 = r9
                L4b:
                    r9 = r11
                    goto L79
                L4d:
                    p020ai.r.b(r14)
                    java.lang.Object r14 = r13.f82499e
                    i1.c r14 = (p173i1.InterfaceC5046c) r14
                    java.lang.Boolean r1 = java.lang.Boolean.FALSE
                    Qj.y0 r1 = Qj.z0.a(r1)
                    p1.p1 r6 = r14.getViewConfiguration()
                    long r6 = r6.b()
                    i1.p r8 = p173i1.EnumC5059p.Initial
                    r13.f82499e = r14
                    r13.f82495a = r1
                    r13.f82496b = r8
                    r13.f82497c = r6
                    r13.f82498d = r3
                    java.lang.Object r9 = O.n1.c(r14, r8, r13, r3)
                    if (r9 != r0) goto L75
                    goto Lbd
                L75:
                    r11 = r6
                    r6 = r14
                    r14 = r9
                    goto L4b
                L79:
                    i1.x r14 = (p173i1.x) r14
                    int r14 = r14.f59539i
                    if (r14 != r3) goto L80
                    goto L82
                L80:
                    if (r14 != r5) goto Ld2
                L82:
                    x0.G$a$a$a r14 = new x0.G$a$a$a     // Catch: java.lang.Throwable -> L9f p173i1.C5060q -> La1
                    r14.<init>(r8, r2)     // Catch: java.lang.Throwable -> L9f p173i1.C5060q -> La1
                    r13.f82499e = r6     // Catch: java.lang.Throwable -> L9f p173i1.C5060q -> La1
                    r13.f82495a = r1     // Catch: java.lang.Throwable -> L9f p173i1.C5060q -> La1
                    r13.f82496b = r8     // Catch: java.lang.Throwable -> L9f p173i1.C5060q -> La1
                    r13.f82498d = r4     // Catch: java.lang.Throwable -> L9f p173i1.C5060q -> La1
                    java.lang.Object r13 = r6.c1(r9, r14, r13)     // Catch: java.lang.Throwable -> L9f p173i1.C5060q -> La1
                    if (r13 != r0) goto L96
                    goto Lbd
                L96:
                    r4 = r1
                L97:
                    java.lang.Boolean r13 = java.lang.Boolean.FALSE
                    r4.a(r13)
                    goto Ld2
                L9d:
                    r13 = r1
                    goto Lcc
                L9f:
                    r14 = move-exception
                    goto L9d
                La1:
                    Nj.G r14 = r13.f82500f     // Catch: java.lang.Throwable -> L9f
                    Nj.I r4 = Nj.I.UNDISPATCHED     // Catch: java.lang.Throwable -> L9f
                    x0.G$a$a$b r7 = new x0.G$a$a$b     // Catch: java.lang.Throwable -> L9f
                    w0.i6 r9 = r13.f82501g     // Catch: java.lang.Throwable -> L9f
                    r7.<init>(r1, r9, r2)     // Catch: java.lang.Throwable -> L9f
                    Nj.C1699g.c(r14, r2, r4, r7, r3)     // Catch: java.lang.Throwable -> L9f
                    r13.f82499e = r1     // Catch: java.lang.Throwable -> L9f
                    r13.f82495a = r2     // Catch: java.lang.Throwable -> L9f
                    r13.f82496b = r2     // Catch: java.lang.Throwable -> L9f
                    r13.f82498d = r5     // Catch: java.lang.Throwable -> L9f
                    java.lang.Object r14 = O.n1.i(r6, r8, r13)     // Catch: java.lang.Throwable -> L9f
                    if (r14 != r0) goto Lbe
                Lbd:
                    return r0
                Lbe:
                    r13 = r1
                Lbf:
                    i1.x r14 = (p173i1.x) r14     // Catch: java.lang.Throwable -> L19
                    if (r14 == 0) goto Lc6
                    r14.a()     // Catch: java.lang.Throwable -> L19
                Lc6:
                    java.lang.Boolean r14 = java.lang.Boolean.FALSE
                    r13.a(r14)
                    goto Ld2
                Lcc:
                    java.lang.Boolean r0 = java.lang.Boolean.FALSE
                    r13.a(r0)
                    throw r14
                Ld2:
                    kotlin.Unit r13 = kotlin.Unit.f62964a
                    return r13
            }
        }

        public a(p173i1.E r1, p446w0.i6 r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f82493c = r1
                r0.f82494d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                x0.G$a r0 = new x0.G$a
                i1.E r1 = r2.f82493c
                w0.i6 r2 = r2.f82494d
                r0.<init>(r1, r2, r4)
                r0.f82492b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                x0.G$a r0 = (x0.G.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f82491a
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
                java.lang.Object r6 = r5.f82492b
                Nj.G r6 = (Nj.G) r6
                x0.G$a$a r1 = new x0.G$a$a
                w0.i6 r3 = r5.f82494d
                r4 = 0
                r1.<init>(r6, r3, r4)
                r5.f82491a = r2
                i1.E r6 = r5.f82493c
                java.lang.Object r5 = O.C1755i0.b(r6, r1, r5)
                if (r5 != r0) goto L2f
                return r0
            L2f:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public G(p446w0.i6 r1) {
            r0 = this;
            r0.<init>()
            r0.f82490a = r1
            return
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final java.lang.Object invoke(p173i1.E r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            x0.G$a r0 = new x0.G$a
            w0.i6 r2 = r2.f82490a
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
