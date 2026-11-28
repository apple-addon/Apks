package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2", f = "CursorAnimationState.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f63006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p233l0.D f63007b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2$1", f = "CursorAnimationState.kt", l = {72, 77, 79, 81}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Nj.InterfaceC1721r0 f63009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p233l0.D f63010c;

        public a(Nj.InterfaceC1721r0 r1, p233l0.D r2, kotlin.coroutines.Continuation<? super l0.C.a> r3) {
                r0 = this;
                r0.f63009b = r1
                r0.f63010c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                l0.C$a r2 = new l0.C$a
                Nj.r0 r0 = r1.f63009b
                l0.D r1 = r1.f63010c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                l0.C$a r0 = (l0.C.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f63008a
                r2 = 0
                r3 = 500(0x1f4, double:2.47E-321)
                r5 = 1065353216(0x3f800000, float:1.0)
                r6 = 4
                r7 = 3
                r8 = 2
                r9 = 1
                l0.D r10 = r11.f63010c
                if (r1 == 0) goto L33
                if (r1 == r9) goto L2f
                if (r1 == r8) goto L2b
                if (r1 == r7) goto L27
                if (r1 != r6) goto L1f
                p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L1d
                goto L72
            L1d:
                r11 = move-exception
                goto L78
            L1f:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L27:
                p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L1d
                goto L64
            L2b:
                p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L1d
                goto L55
            L2f:
                p020ai.r.b(r12)
                goto L43
            L33:
                p020ai.r.b(r12)
                Nj.r0 r12 = r11.f63009b
                if (r12 == 0) goto L43
                r11.f63008a = r9
                java.lang.Object r12 = Nj.C1727u0.g(r12, r11)
                if (r12 != r0) goto L43
                goto L71
            L43:
                z0.z0 r12 = r10.f63025c     // Catch: java.lang.Throwable -> L1d
                r12.o(r5)     // Catch: java.lang.Throwable -> L1d
                boolean r12 = r10.f63023a     // Catch: java.lang.Throwable -> L1d
                if (r12 != 0) goto L5b
                r11.f63008a = r8     // Catch: java.lang.Throwable -> L1d
                fi.a r11 = Nj.S.a(r11)     // Catch: java.lang.Throwable -> L1d
                if (r11 != r0) goto L55
                goto L71
            L55:
                ai.h r11 = new ai.h     // Catch: java.lang.Throwable -> L1d
                r11.<init>()     // Catch: java.lang.Throwable -> L1d
                throw r11     // Catch: java.lang.Throwable -> L1d
            L5b:
                r11.f63008a = r7     // Catch: java.lang.Throwable -> L1d
                java.lang.Object r12 = Nj.S.b(r3, r11)     // Catch: java.lang.Throwable -> L1d
                if (r12 != r0) goto L64
                goto L71
            L64:
                z0.z0 r12 = r10.f63025c     // Catch: java.lang.Throwable -> L1d
                r12.o(r2)     // Catch: java.lang.Throwable -> L1d
                r11.f63008a = r6     // Catch: java.lang.Throwable -> L1d
                java.lang.Object r12 = Nj.S.b(r3, r11)     // Catch: java.lang.Throwable -> L1d
                if (r12 != r0) goto L72
            L71:
                return r0
            L72:
                z0.z0 r12 = r10.f63025c     // Catch: java.lang.Throwable -> L1d
                r12.o(r5)     // Catch: java.lang.Throwable -> L1d
                goto L5b
            L78:
                z0.z0 r12 = r10.f63025c
                r12.o(r2)
                throw r11
        }
    }

    public C(p233l0.D r1, kotlin.coroutines.Continuation<? super p233l0.C> r2) {
            r0 = this;
            r0.f63007b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            l0.C r0 = new l0.C
            l0.D r1 = r1.f63007b
            r0.<init>(r1, r3)
            r0.f63006a = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            l0.C r0 = (p233l0.C) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r5)
            java.lang.Object r5 = r4.f63006a
            Nj.G r5 = (Nj.G) r5
            l0.D r4 = r4.f63007b
            java.util.concurrent.atomic.AtomicReference<Nj.r0> r0 = r4.f63024b
            r1 = 0
            java.lang.Object r0 = r0.getAndSet(r1)
            Nj.r0 r0 = (Nj.InterfaceC1721r0) r0
            java.util.concurrent.atomic.AtomicReference<Nj.r0> r2 = r4.f63024b
            l0.C$a r3 = new l0.C$a
            r3.<init>(r0, r4, r1)
            r4 = 3
            Nj.J0 r4 = Nj.C1699g.c(r5, r1, r1, r3, r4)
        L20:
            boolean r5 = r2.compareAndSet(r1, r4)
            if (r5 == 0) goto L28
            r4 = 1
            goto L2f
        L28:
            java.lang.Object r5 = r2.get()
            if (r5 == 0) goto L20
            r4 = 0
        L2f:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
    }
}
