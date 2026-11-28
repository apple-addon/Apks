package p233l0;

/* JADX INFO: renamed from: l0.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3", f = "AndroidTextInputSession.android.kt", l = {127}, m = "invokeSuspend", v = 1)
public final class C5284i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<?>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f63244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Qj.i0<kotlin.Unit> f63245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p233l0.m1 f63246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p233l0.l1 f63247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p233l0.C5298p f63248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p312p1.U0 f63249g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ E1.C1058q f63250h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ M.a f63251j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ l0.b1.e.a.C0750a f63252k;
    public final /* synthetic */ Ba.C0966i l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ p312p1.p1 f63253x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ S.C2064g0 f63254y;

    /* JADX INFO: renamed from: l0.i$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1", f = "AndroidTextInputSession.android.kt", l = {89}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p233l0.m1 f63256b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p233l0.C5298p f63257c;

        public a(p233l0.m1 r1, p233l0.C5298p r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f63256b = r1
                r0.f63257c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                l0.i$a r2 = new l0.i$a
                l0.m1 r0 = r1.f63256b
                l0.p r1 = r1.f63257c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                l0.i$a r0 = (p233l0.C5284i.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f63255a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 == r2) goto L11
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L11:
                p020ai.r.b(r4)
                goto L2a
            L15:
                p020ai.r.b(r4)
                l0.h r4 = new l0.h
                l0.p r1 = r3.f63257c
                r4.<init>(r1)
                r3.f63255a = r2
                l0.m1 r1 = r3.f63256b
                fi.a r3 = r1.b(r4, r3)
                if (r3 != r0) goto L2a
                return r0
            L2a:
                ai.h r3 = new ai.h
                r3.<init>()
                throw r3
        }
    }

    /* JADX INFO: renamed from: l0.i$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$2$1", f = "AndroidTextInputSession.android.kt", l = {114, 115}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Qj.i0<kotlin.Unit> f63259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p233l0.C5298p f63260c;

        /* JADX INFO: renamed from: l0.i$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p233l0.C5298p f63261a;

            public a(p233l0.C5298p r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f63261a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    kotlin.Unit r1 = (kotlin.Unit) r1
                    l0.p r0 = r0.f63261a
                    r0.b()
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public b(Qj.i0 r1, p233l0.C5298p r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f63259b = r1
                r0.f63260c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                l0.i$b r2 = new l0.i$b
                Qj.i0<kotlin.Unit> r0 = r1.f63259b
                l0.p r1 = r1.f63260c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                l0.i$b r0 = (p233l0.C5284i.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f63258a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 == r2) goto L14
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L14:
                p020ai.r.b(r5)
                goto L41
            L18:
                p020ai.r.b(r5)
                goto L2f
            L1c:
                p020ai.r.b(r5)
                I.W0 r5 = new I.W0
                r1 = 8
                r5.<init>(r1)
                r4.f63258a = r3
                java.lang.Object r5 = p506z0.C6987m0.b(r5, r4)
                if (r5 != r0) goto L2f
                goto L40
            L2f:
                l0.i$b$a r5 = new l0.i$b$a
                l0.p r1 = r4.f63260c
                r5.<init>(r1)
                r4.f63258a = r2
                Qj.i0<kotlin.Unit> r1 = r4.f63259b
                java.lang.Object r4 = r1.collect(r5, r4)
                if (r4 != r0) goto L41
            L40:
                return r0
            L41:
                ai.h r4 = new ai.h
                r4.<init>()
                throw r4
        }
    }

    /* JADX INFO: renamed from: l0.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p233l0.E f63262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p233l0.m1 f63263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p233l0.C5298p f63264c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ l0.b1.e.a.C0750a f63265d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ M.a f63266e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p233l0.B f63267f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p233l0.l1 f63268g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ Ba.C0966i f63269h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ p312p1.p1 f63270i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ S.C2064g0 f63271j;

        public c(p233l0.E r1, p233l0.m1 r2, p233l0.C5298p r3, l0.b1.e.a.C0750a r4, M.a r5, p233l0.B r6, p233l0.l1 r7, Ba.C0966i r8, p312p1.p1 r9, S.C2064g0 r10) {
                r0 = this;
                r0.<init>()
                r0.f63263b = r2
                r0.f63264c = r3
                r0.f63265d = r4
                r0.f63266e = r5
                r0.f63267f = r6
                r0.f63268g = r7
                r0.f63269h = r8
                r0.f63270i = r9
                r0.f63271j = r10
                r0.f63262a = r1
                return
        }

        public final void a(p308oi.l<? super p213k0.a, kotlin.Unit> r2) {
                r1 = this;
                l0.E r1 = r1.f63262a
                r1.a()
                B0.c<oi.l<k0.a, kotlin.Unit>> r0 = r1.f63030c
                r0.e(r2)
                r1.b()
                return
        }

        public final long b(long r1) {
                r0 = this;
                l0.E r0 = r0.f63262a
                l0.m1 r0 = r0.f63028a
                long r0 = r0.e(r1)
                return r0
        }

        public final long c(long r1) {
                r0 = this;
                l0.E r0 = r0.f63262a
                l0.m1 r0 = r0.f63028a
                long r0 = r0.f(r1)
                return r0
        }
    }

    public C5284i(Qj.i0 r1, p233l0.m1 r2, p233l0.l1 r3, p233l0.C5298p r4, p312p1.U0 r5, E1.C1058q r6, M.a r7, l0.b1.e.a.C0750a r8, Ba.C0966i r9, p312p1.p1 r10, S.C2064g0 r11, kotlin.coroutines.Continuation r12) {
            r0 = this;
            r0.f63245c = r1
            r0.f63246d = r2
            r0.f63247e = r3
            r0.f63248f = r4
            r0.f63249g = r5
            r0.f63250h = r6
            r0.f63251j = r7
            r0.f63252k = r8
            r0.l = r9
            r0.f63253x = r10
            r0.f63254y = r11
            r1 = 2
            r0.<init>(r1, r12)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r14, kotlin.coroutines.Continuation<?> r15) {
            r13 = this;
            l0.i r0 = new l0.i
            l0.b1$e$a$a r8 = r13.f63252k
            Ba.i r9 = r13.l
            Qj.i0<kotlin.Unit> r1 = r13.f63245c
            l0.m1 r2 = r13.f63246d
            l0.l1 r3 = r13.f63247e
            l0.p r4 = r13.f63248f
            p1.U0 r5 = r13.f63249g
            E1.q r6 = r13.f63250h
            M.a r7 = r13.f63251j
            p1.p1 r10 = r13.f63253x
            S.g0 r11 = r13.f63254y
            r12 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r0.f63244b = r14
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            l0.i r0 = (p233l0.C5284i) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            r20 = this;
            r0 = r20
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f63243a
            r3 = 1
            if (r2 == 0) goto L17
            if (r2 == r3) goto L13
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L13:
            p020ai.r.b(r21)
            goto L6b
        L17:
            p020ai.r.b(r21)
            java.lang.Object r2 = r0.f63244b
            Nj.G r2 = (Nj.G) r2
            Nj.I r4 = Nj.I.UNDISPATCHED
            l0.i$a r5 = new l0.i$a
            l0.m1 r6 = r0.f63246d
            l0.p r7 = r0.f63248f
            r8 = 0
            r5.<init>(r6, r7, r8)
            Nj.C1699g.c(r2, r8, r4, r5, r3)
            Qj.i0<kotlin.Unit> r4 = r0.f63245c
            if (r4 == 0) goto L3a
            l0.i$b r5 = new l0.i$b
            r5.<init>(r4, r7, r8)
            r4 = 3
            Nj.C1699g.c(r2, r8, r8, r5, r4)
        L3a:
            l0.B r15 = new l0.B
            l0.l1 r4 = r0.f63247e
            r15.<init>(r6, r4, r7, r2)
            l0.g r9 = new l0.g
            p1.p1 r2 = r0.f63253x
            S.g0 r4 = r0.f63254y
            l0.m1 r10 = r0.f63246d
            E1.q r11 = r0.f63250h
            M.a r12 = r0.f63251j
            l0.p r13 = r0.f63248f
            l0.b1$e$a$a r14 = r0.f63252k
            l0.l1 r5 = r0.f63247e
            Ba.i r6 = r0.l
            r18 = r2
            r19 = r4
            r16 = r5
            r17 = r6
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r0.f63243a = r3
            p1.U0 r2 = r0.f63249g
            fi.a r0 = r2.a(r9, r0)
            if (r0 != r1) goto L6b
            return r1
        L6b:
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
    }
}
