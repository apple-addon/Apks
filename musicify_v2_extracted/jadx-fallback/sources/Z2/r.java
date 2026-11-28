package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.AppWidgetUtilsKt$runGlance$1", f = "AppWidgetUtils.kt", l = {236}, m = "invokeSuspend", v = 1)
public final class r extends p150gi.i implements p308oi.p<Pj.t<? super p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, ? extends kotlin.Unit>>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f27877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Z2.AbstractC2753f0 f27878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f27879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ X2.r f27880e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.appwidget.AppWidgetUtilsKt$runGlance$1$1", f = "AppWidgetUtils.kt", l = {236}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f27881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Z2.AbstractC2753f0 f27882b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f27883c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ X2.r f27884d;

        public a(Z2.AbstractC2753f0 r1, android.content.Context r2, X2.r r3, kotlin.coroutines.Continuation<? super Z2.r.a> r4) {
                r0 = this;
                r0.f27882b = r1
                r0.f27883c = r2
                r0.f27884d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                Z2.r$a r3 = new Z2.r$a
                android.content.Context r0 = r2.f27883c
                X2.r r1 = r2.f27884d
                Z2.f0 r2 = r2.f27882b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Z2.r$a r0 = (Z2.r.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f27881a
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
                r3.f27881a = r2
                android.content.Context r4 = r3.f27883c
                X2.r r1 = r3.f27884d
                Z2.f0 r2 = r3.f27882b
                fi.a r3 = r2.e(r4, r1, r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Z2.G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.concurrent.atomic.AtomicReference<Nj.InterfaceC1705j<?>> f27885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Pj.t<p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit>> f27886b;

        public b(java.util.concurrent.atomic.AtomicReference<Nj.InterfaceC1705j<?>> r1, Pj.t<? super p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit>> r2) {
                r0 = this;
                r0.<init>()
                r0.f27885a = r1
                r0.f27886b = r2
                return
        }

        @Override // p108ei.e
        public final <R> R fold(R r1, p308oi.p<? super R, ? super ei.e.a, ? extends R> r2) {
                r0 = this;
                java.lang.Object r0 = r2.invoke(r1, r0)
                return r0
        }

        @Override // p108ei.e
        public final <E extends ei.e.a> E get(ei.e.b<E> r1) {
                r0 = this;
                ei.e$a r0 = ei.e.a.C0675a.a(r0, r1)
                return r0
        }

        @Override // Z2.G
        public final p129fi.a k(H0.h r5, p150gi.c r6) {
                r4 = this;
                boolean r0 = r6 instanceof Z2.C2779t
                if (r0 == 0) goto L13
                r0 = r6
                Z2.t r0 = (Z2.C2779t) r0
                int r1 = r0.f27905e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f27905e = r1
                goto L18
            L13:
                Z2.t r0 = new Z2.t
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.f27903c
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f27905e
                r3 = 1
                if (r2 == 0) goto L2f
                if (r2 == r3) goto L2b
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L2b:
                p020ai.r.b(r6)
                goto L66
            L2f:
                p020ai.r.b(r6)
                r0.f27901a = r5
                java.util.concurrent.atomic.AtomicReference<Nj.j<?>> r6 = r4.f27885a
                Pj.t<oi.p<? super z0.n, ? super java.lang.Integer, kotlin.Unit>> r4 = r4.f27886b
                r0.f27902b = r4
                r0.f27905e = r3
                Nj.l r2 = new Nj.l
                kotlin.coroutines.Continuation r0 = com.apple.android.music.library3.W.c(r0)
                r2.<init>(r3, r0)
                r2.s()
                Z2.s r0 = new Z2.s
                r0.<init>(r4)
                r2.u(r0)
                java.lang.Object r6 = r6.getAndSet(r2)
                Nj.j r6 = (Nj.InterfaceC1705j) r6
                if (r6 == 0) goto L5c
                r0 = 0
                r6.q(r0)
            L5c:
                r4.e(r5)
                java.lang.Object r4 = r2.r()
                if (r4 != r1) goto L66
                return r1
            L66:
                ai.h r4 = new ai.h
                r4.<init>()
                throw r4
        }

        @Override // p108ei.e
        public final p108ei.e minusKey(ei.e.b<?> r1) {
                r0 = this;
                ei.e r0 = ei.e.a.C0675a.b(r0, r1)
                return r0
        }

        @Override // p108ei.e
        public final p108ei.e plus(p108ei.e r1) {
                r0 = this;
                ei.e r0 = ei.e.a.C0675a.c(r0, r1)
                return r0
        }
    }

    public r(Z2.AbstractC2753f0 r1, android.content.Context r2, X2.r r3, kotlin.coroutines.Continuation<? super Z2.r> r4) {
            r0 = this;
            r0.f27878c = r1
            r0.f27879d = r2
            r0.f27880e = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            Z2.r r0 = new Z2.r
            android.content.Context r1 = r3.f27879d
            X2.r r2 = r3.f27880e
            Z2.f0 r3 = r3.f27878c
            r0.<init>(r3, r1, r2, r5)
            r0.f27877b = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Pj.t<? super p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, ? extends kotlin.Unit>> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Pj.t r1 = (Pj.t) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Z2.r r0 = (Z2.r) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f27876a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r8)
            goto L3b
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L15:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f27877b
            Pj.t r8 = (Pj.t) r8
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            r3 = 0
            r1.<init>(r3)
            Z2.r$b r4 = new Z2.r$b
            r4.<init>(r1, r8)
            Z2.r$a r8 = new Z2.r$a
            X2.r r1 = r7.f27880e
            Z2.f0 r5 = r7.f27878c
            android.content.Context r6 = r7.f27879d
            r8.<init>(r5, r6, r1, r3)
            r7.f27876a = r2
            java.lang.Object r7 = Nj.C1699g.f(r4, r8, r7)
            if (r7 != r0) goto L3b
            return r0
        L3b:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
