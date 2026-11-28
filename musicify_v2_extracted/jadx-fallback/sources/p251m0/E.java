package p251m0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt$defaultDetectTextFieldTapGestures$2", f = "TextFieldSelectionState.kt", l = {1795}, m = "invokeSuspend", v = 1)
public final class E extends p150gi.i implements p308oi.q<O.E0, U0.c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ O.E0 f64648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f64649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q.k f64650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p251m0.q f64651e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt$defaultDetectTextFieldTapGestures$2$1$1", f = "TextFieldSelectionState.kt", l = {1808, 1816}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f64653b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ O.E0 f64654c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p251m0.q f64655d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f64656e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Q.k f64657f;

        /* JADX INFO: renamed from: m0.E$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt$defaultDetectTextFieldTapGestures$2$1$1$1", f = "TextFieldSelectionState.kt", l = {1800, 1805}, m = "invokeSuspend", v = 1)
        public static final class C0766a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public java.lang.Object f64658a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f64659b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ p251m0.q f64660c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ long f64661d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ Q.k f64662e;

            public C0766a(p251m0.q r1, long r2, Q.k r4, kotlin.coroutines.Continuation<? super m0.E.a.C0766a> r5) {
                    r0 = this;
                    r0.f64660c = r1
                    r0.f64661d = r2
                    r0.f64662e = r4
                    r1 = 2
                    r0.<init>(r1, r5)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                    r6 = this;
                    m0.E$a$a r0 = new m0.E$a$a
                    long r2 = r6.f64661d
                    Q.k r4 = r6.f64662e
                    m0.q r1 = r6.f64660c
                    r5 = r8
                    r0.<init>(r1, r2, r4, r5)
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    m0.E$a$a r0 = (m0.E.a.C0766a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                    r7 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r7.f64659b
                    Q.k r2 = r7.f64662e
                    m0.q r3 = r7.f64660c
                    r4 = 2
                    r5 = 1
                    if (r1 == 0) goto L28
                    if (r1 == r5) goto L20
                    if (r1 != r4) goto L18
                    java.lang.Object r7 = r7.f64658a
                    Q.m$b r7 = (Q.m.b) r7
                    p020ai.r.b(r8)
                    goto L56
                L18:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L20:
                    java.lang.Object r1 = r7.f64658a
                    m0.q r1 = (p251m0.q) r1
                    p020ai.r.b(r8)
                    goto L40
                L28:
                    p020ai.r.b(r8)
                    Q.m$b r8 = r3.f64761x
                    if (r8 == 0) goto L43
                    Q.m$a r1 = new Q.m$a
                    r1.<init>(r8)
                    r7.f64658a = r3
                    r7.f64659b = r5
                    java.lang.Object r8 = r2.b(r1, r7)
                    if (r8 != r0) goto L3f
                    goto L54
                L3f:
                    r1 = r3
                L40:
                    r8 = 0
                    r1.f64761x = r8
                L43:
                    Q.m$b r8 = new Q.m$b
                    long r5 = r7.f64661d
                    r8.<init>(r5)
                    r7.f64658a = r8
                    r7.f64659b = r4
                    java.lang.Object r7 = r2.b(r8, r7)
                    if (r7 != r0) goto L55
                L54:
                    return r0
                L55:
                    r7 = r8
                L56:
                    r3.f64761x = r7
                    kotlin.Unit r7 = kotlin.Unit.f62964a
                    return r7
            }
        }

        public a(O.E0 r1, p251m0.q r2, long r3, Q.k r5, kotlin.coroutines.Continuation<? super m0.E.a> r6) {
                r0 = this;
                r0.f64654c = r1
                r0.f64655d = r2
                r0.f64656e = r3
                r0.f64657f = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                m0.E$a r0 = new m0.E$a
                long r3 = r7.f64656e
                Q.k r5 = r7.f64657f
                O.E0 r1 = r7.f64654c
                m0.q r2 = r7.f64655d
                r6 = r9
                r0.<init>(r1, r2, r3, r5, r6)
                r0.f64653b = r8
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                m0.E$a r0 = (m0.E.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r12.f64652a
                r2 = 0
                m0.q r3 = r12.f64655d
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L1f
                if (r1 == r5) goto L1b
                if (r1 != r4) goto L13
                p020ai.r.b(r13)
                goto L63
            L13:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1b:
                p020ai.r.b(r13)
                goto L41
            L1f:
                p020ai.r.b(r13)
                java.lang.Object r13 = r12.f64653b
                Nj.G r13 = (Nj.G) r13
                m0.E$a$a r6 = new m0.E$a$a
                m0.q r7 = r12.f64655d
                long r8 = r12.f64656e
                Q.k r10 = r12.f64657f
                r11 = 0
                r6.<init>(r7, r8, r10, r11)
                r1 = 3
                Nj.C1699g.c(r13, r2, r2, r6, r1)
                r12.f64652a = r5
                O.E0 r13 = r12.f64654c
                java.lang.Object r13 = r13.m0(r12)
                if (r13 != r0) goto L41
                goto L62
            L41:
                java.lang.Boolean r13 = (java.lang.Boolean) r13
                boolean r13 = r13.booleanValue()
                Q.m$b r1 = r3.f64761x
                if (r1 == 0) goto L63
                if (r13 == 0) goto L53
                Q.m$c r13 = new Q.m$c
                r13.<init>(r1)
                goto L58
            L53:
                Q.m$a r13 = new Q.m$a
                r13.<init>(r1)
            L58:
                r12.f64652a = r4
                Q.k r1 = r12.f64657f
                java.lang.Object r12 = r1.b(r13, r12)
                if (r12 != r0) goto L63
            L62:
                return r0
            L63:
                r3.f64761x = r2
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    public E(Q.k r1, p251m0.q r2, kotlin.coroutines.Continuation<? super p251m0.E> r3) {
            r0 = this;
            r0.f64650d = r1
            r0.f64651e = r2
            r1 = 3
            r0.<init>(r1, r3)
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(O.E0 r4, U0.c r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r3 = this;
            O.E0 r4 = (O.E0) r4
            U0.c r5 = (U0.c) r5
            long r0 = r5.f21743a
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            m0.E r5 = new m0.E
            Q.k r2 = r3.f64650d
            m0.q r3 = r3.f64651e
            r5.<init>(r2, r3, r6)
            r5.f64648b = r4
            r5.f64649c = r0
            kotlin.Unit r3 = kotlin.Unit.f62964a
            java.lang.Object r3 = r5.invokeSuspend(r3)
            return r3
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f64647a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r11)
            goto L31
        Ld:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L15:
            p020ai.r.b(r11)
            O.E0 r4 = r10.f64648b
            long r6 = r10.f64649c
            Q.k r8 = r10.f64650d
            if (r8 == 0) goto L31
            m0.E$a r3 = new m0.E$a
            r9 = 0
            m0.q r5 = r10.f64651e
            r3.<init>(r4, r5, r6, r8, r9)
            r10.f64647a = r2
            java.lang.Object r10 = Nj.H.e(r3, r10)
            if (r10 != r0) goto L31
            return r0
        L31:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
