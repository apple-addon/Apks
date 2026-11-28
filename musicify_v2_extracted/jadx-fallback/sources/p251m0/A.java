package p251m0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2", f = "TextFieldSelectionState.kt", l = {}, m = "invokeSuspend", v = 1)
public final class A extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super Nj.InterfaceC1721r0>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f64618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p251m0.q f64619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p173i1.E f64620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f64621d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$1", f = "TextFieldSelectionState.kt", l = {506}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p251m0.q f64623b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p173i1.E f64624c;

        public a(p173i1.E r1, kotlin.coroutines.Continuation r2, p251m0.q r3) {
                r0 = this;
                r0.f64623b = r3
                r0.f64624c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                m0.A$a r2 = new m0.A$a
                m0.q r0 = r1.f64623b
                i1.E r1 = r1.f64624c
                r2.<init>(r1, r3, r0)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                m0.A$a r0 = (m0.A.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f64622a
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
                r3.f64622a = r2
                m0.q r4 = r3.f64623b
                i1.E r1 = r3.f64624c
                java.lang.Object r3 = r4.i(r1, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$2", f = "TextFieldSelectionState.kt", l = {508}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p173i1.E f64626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p251m0.q f64627c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f64628d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p251m0.q f64629a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ boolean f64630b;

            public a(p251m0.q r1, boolean r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f64629a = r1
                    r0.f64630b = r2
                    return
            }
        }

        public b(p173i1.E r1, kotlin.coroutines.Continuation r2, p251m0.q r3, boolean r4) {
                r0 = this;
                r0.f64626b = r1
                r0.f64627c = r3
                r0.f64628d = r4
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                m0.A$b r3 = new m0.A$b
                boolean r0 = r2.f64628d
                i1.E r1 = r2.f64626b
                m0.q r2 = r2.f64627c
                r3.<init>(r1, r4, r2, r0)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                m0.A$b r0 = (m0.A.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f64625a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L3d
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                m0.A$b$a r6 = new m0.A$b$a
                m0.q r1 = r5.f64627c
                boolean r3 = r5.f64628d
                r6.<init>(r1, r3)
                F7.v r3 = new F7.v
                r4 = 5
                r3.<init>(r1, r4)
                r5.f64625a = r2
                m0.c r1 = new m0.c
                r2 = 0
                r1.<init>(r6, r3, r2)
                i1.E r6 = r5.f64626b
                java.lang.Object r5 = O.C1755i0.b(r6, r1, r5)
                if (r5 != r0) goto L38
                goto L3a
            L38:
                kotlin.Unit r5 = kotlin.Unit.f62964a
            L3a:
                if (r5 != r0) goto L3d
                return r0
            L3d:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$4", f = "TextFieldSelectionState.kt", l = {526}, m = "invokeSuspend", v = 1)
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p251m0.q f64632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p173i1.E f64633c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f64634d;

        public c(p173i1.E r1, kotlin.coroutines.Continuation r2, p251m0.q r3, boolean r4) {
                r0 = this;
                r0.f64632b = r3
                r0.f64633c = r1
                r0.f64634d = r4
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                m0.A$c r3 = new m0.A$c
                boolean r0 = r2.f64634d
                m0.q r1 = r2.f64632b
                i1.E r2 = r2.f64633c
                r3.<init>(r2, r4, r1, r0)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                m0.A$c r0 = (m0.A.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f64631a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L27
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f64631a = r2
                i1.E r4 = r3.f64633c
                boolean r1 = r3.f64634d
                m0.q r2 = r3.f64632b
                java.lang.Object r3 = p251m0.q.b(r2, r4, r1, r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public A(p173i1.E r1, kotlin.coroutines.Continuation r2, p251m0.q r3, boolean r4) {
            r0 = this;
            r0.f64619b = r3
            r0.f64620c = r1
            r0.f64621d = r4
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            m0.A r0 = new m0.A
            boolean r1 = r3.f64621d
            m0.q r2 = r3.f64619b
            i1.E r3 = r3.f64620c
            r0.<init>(r3, r5, r2, r1)
            r0.f64618a = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super Nj.InterfaceC1721r0> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            m0.A r0 = (p251m0.A) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r9)
            java.lang.Object r9 = r8.f64618a
            Nj.G r9 = (Nj.G) r9
            Nj.I r0 = Nj.I.UNDISPATCHED
            m0.A$a r1 = new m0.A$a
            m0.q r2 = r8.f64619b
            i1.E r3 = r8.f64620c
            r4 = 0
            r1.<init>(r3, r4, r2)
            r5 = 1
            Nj.C1699g.c(r9, r4, r0, r1, r5)
            m0.A$b r1 = new m0.A$b
            boolean r8 = r8.f64621d
            r1.<init>(r3, r4, r2, r8)
            Nj.J0 r1 = Nj.C1699g.c(r9, r4, r0, r1, r5)
            Aa.a r6 = new Aa.a
            r7 = 15
            r6.<init>(r2, r7)
            r1.G(r6)
            m0.A$c r1 = new m0.A$c
            r1.<init>(r3, r4, r2, r8)
            Nj.J0 r8 = Nj.C1699g.c(r9, r4, r0, r1, r5)
            return r8
    }
}
