package X;

/* JADX INFO: renamed from: X.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2681h implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X.C2677d f25304a;

    /* JADX INFO: renamed from: X.h$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1", f = "LazyLayoutPager.kt", l = {285}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p173i1.E f25306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ X.C2677d f25307c;

        /* JADX INFO: renamed from: X.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1$1", f = "LazyLayoutPager.kt", l = {287, 291}, m = "invokeSuspend", v = 1)
        public static final class C0266a extends p150gi.h implements p308oi.p<p173i1.InterfaceC5046c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public p173i1.x f25308a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public p173i1.x f25309b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f25310c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f25311d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ X.C2677d f25312e;

            public C0266a(X.C2677d r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    r0.f25312e = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    X.h$a$a r0 = new X.h$a$a
                    X.d r1 = r1.f25312e
                    r0.<init>(r1, r3)
                    r0.f25311d = r2
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(p173i1.InterfaceC5046c r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    i1.c r1 = (p173i1.InterfaceC5046c) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    X.h$a$a r0 = (X.C2681h.a.C0266a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                    r11 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r11.f25310c
                    r2 = 1
                    X.d r3 = r11.f25312e
                    r4 = 2
                    r5 = 0
                    if (r1 == 0) goto L2b
                    if (r1 == r2) goto L23
                    if (r1 != r4) goto L1b
                    i1.x r1 = r11.f25309b
                    i1.x r2 = r11.f25308a
                    java.lang.Object r6 = r11.f25311d
                    i1.c r6 = (p173i1.InterfaceC5046c) r6
                    p020ai.r.b(r12)
                    goto L68
                L1b:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r12)
                    throw r11
                L23:
                    java.lang.Object r1 = r11.f25311d
                    i1.c r1 = (p173i1.InterfaceC5046c) r1
                    p020ai.r.b(r12)
                    goto L40
                L2b:
                    p020ai.r.b(r12)
                    java.lang.Object r12 = r11.f25311d
                    r1 = r12
                    i1.c r1 = (p173i1.InterfaceC5046c) r1
                    i1.p r12 = p173i1.EnumC5059p.Initial
                    r11.f25311d = r1
                    r11.f25310c = r2
                    java.lang.Object r12 = O.n1.b(r1, r5, r12, r11)
                    if (r12 != r0) goto L40
                    goto L67
                L40:
                    i1.x r12 = (p173i1.x) r12
                    r3.getClass()
                    U0.c r2 = new U0.c
                    r6 = 0
                    r2.<init>(r6)
                    z0.C0 r6 = r3.f25234c
                    r6.setValue(r2)
                    r2 = 0
                    r6 = r1
                    r1 = r2
                    r2 = r12
                L55:
                    if (r1 != 0) goto L90
                    i1.p r12 = p173i1.EnumC5059p.Initial
                    r11.f25311d = r6
                    r11.f25308a = r2
                    r11.f25309b = r1
                    r11.f25310c = r4
                    java.lang.Object r12 = r6.H1(r12, r11)
                    if (r12 != r0) goto L68
                L67:
                    return r0
                L68:
                    i1.o r12 = (p173i1.C5058o) r12
                    java.lang.Object r7 = r12.f59518a
                    r8 = r7
                    java.util.Collection r8 = (java.util.Collection) r8
                    int r8 = r8.size()
                    r9 = r5
                L74:
                    if (r9 >= r8) goto L86
                    java.lang.Object r10 = r7.get(r9)
                    i1.x r10 = (p173i1.x) r10
                    boolean r10 = Oc.c.f(r10)
                    if (r10 != 0) goto L83
                    goto L55
                L83:
                    int r9 = r9 + 1
                    goto L74
                L86:
                    java.lang.Object r12 = r12.f59518a
                    java.lang.Object r12 = r12.get(r5)
                    r1 = r12
                    i1.x r1 = (p173i1.x) r1
                    goto L55
                L90:
                    long r11 = r2.f59533c
                    long r0 = r1.f59533c
                    long r11 = U0.c.e(r0, r11)
                    r3.getClass()
                    U0.c r0 = new U0.c
                    r0.<init>(r11)
                    z0.C0 r11 = r3.f25234c
                    r11.setValue(r0)
                    kotlin.Unit r11 = kotlin.Unit.f62964a
                    return r11
            }
        }

        public a(p173i1.E r1, X.C2677d r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f25306b = r1
                r0.f25307c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                X.h$a r2 = new X.h$a
                i1.E r0 = r1.f25306b
                X.d r1 = r1.f25307c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                X.h$a r0 = (X.C2681h.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f25305a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L2b
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                X.h$a$a r5 = new X.h$a$a
                X.d r1 = r4.f25307c
                r3 = 0
                r5.<init>(r1, r3)
                r4.f25305a = r2
                i1.E r1 = r4.f25306b
                java.lang.Object r4 = O.C1755i0.b(r1, r5, r4)
                if (r4 != r0) goto L2b
                return r0
            L2b:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public C2681h(X.C2677d r1) {
            r0 = this;
            r0.<init>()
            r0.f25304a = r1
            return
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final java.lang.Object invoke(p173i1.E r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            X.h$a r0 = new X.h$a
            X.d r2 = r2.f25304a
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
