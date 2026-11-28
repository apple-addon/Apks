package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j0 implements K2.Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Zj.c f10022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E1.S f10023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Qj.m0 f10024c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.datastore.core.SingleProcessCoordinator$updateNotifications$1", f = "SingleProcessCoordinator.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super kotlin.Unit>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                K2.j0$a r0 = new K2.j0$a
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super kotlin.Unit> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                K2.j0$a r0 = (K2.j0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r1) {
                r0 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public j0(java.lang.String r3) {
            r2 = this;
            r2.<init>()
            Zj.c r3 = Zj.d.a()
            r2.f10022a = r3
            E1.S r3 = new E1.S
            r3.<init>()
            r2.f10023b = r3
            K2.j0$a r3 = new K2.j0$a
            r0 = 2
            r1 = 0
            r3.<init>(r0, r1)
            Qj.m0 r0 = new Qj.m0
            r0.<init>(r3)
            r2.f10024c = r0
            return
    }

    @Override // K2.Y
    public final java.lang.Integer a() {
            r1 = this;
            E1.S r1 = r1.f10023b
            java.lang.Object r1 = r1.f3096a
            java.util.concurrent.atomic.AtomicInteger r1 = (java.util.concurrent.atomic.AtomicInteger) r1
            int r1 = r1.incrementAndGet()
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r1)
            return r0
    }

    @Override // K2.Y
    public final Qj.m0 b() {
            r0 = this;
            Qj.m0 r0 = r0.f10024c
            return r0
    }

    @Override // K2.Y
    public final java.lang.Object c(p308oi.l r7, p150gi.c r8) {
            r6 = this;
            boolean r0 = r8 instanceof K2.h0
            if (r0 == 0) goto L13
            r0 = r8
            K2.h0 r0 = (K2.h0) r0
            int r1 = r0.f10012e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10012e = r1
            goto L18
        L13:
            K2.h0 r0 = new K2.h0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f10010c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f10012e
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L43
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r6 = r0.f10008a
            Zj.a r6 = (Zj.a) r6
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L2f
            goto L62
        L2f:
            r7 = move-exception
            goto L66
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            Zj.c r6 = r0.f10009b
            java.lang.Object r7 = r0.f10008a
            oi.l r7 = (p308oi.l) r7
            p020ai.r.b(r8)
            goto L55
        L43:
            p020ai.r.b(r8)
            r0.f10008a = r7
            Zj.c r6 = r6.f10022a
            r0.f10009b = r6
            r0.f10012e = r4
            java.lang.Object r8 = r6.a(r0)
            if (r8 != r1) goto L55
            goto L61
        L55:
            r0.f10008a = r6     // Catch: java.lang.Throwable -> L2f
            r0.f10009b = r5     // Catch: java.lang.Throwable -> L2f
            r0.f10012e = r3     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r8 = r7.invoke(r0)     // Catch: java.lang.Throwable -> L2f
            if (r8 != r1) goto L62
        L61:
            return r1
        L62:
            r6.b(r5)
            return r8
        L66:
            r6.b(r5)
            throw r7
    }

    @Override // K2.Y
    public final java.lang.Object d(p308oi.p r7, p150gi.c r8) {
            r6 = this;
            boolean r0 = r8 instanceof K2.i0
            if (r0 == 0) goto L13
            r0 = r8
            K2.i0 r0 = (K2.i0) r0
            int r1 = r0.f10017e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10017e = r1
            goto L18
        L13:
            K2.i0 r0 = new K2.i0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f10015c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f10017e
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            boolean r6 = r0.f10014b
            Zj.c r7 = r0.f10013a
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L2c
            goto L54
        L2c:
            r8 = move-exception
            goto L5f
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            p020ai.r.b(r8)
            Zj.c r6 = r6.f10022a
            boolean r8 = r6.f()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r8)     // Catch: java.lang.Throwable -> L5a
            r0.f10013a = r6     // Catch: java.lang.Throwable -> L5a
            r0.f10014b = r8     // Catch: java.lang.Throwable -> L5a
            r0.f10017e = r3     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r7 = r7.invoke(r2, r0)     // Catch: java.lang.Throwable -> L5a
            if (r7 != r1) goto L50
            return r1
        L50:
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r5
        L54:
            if (r6 == 0) goto L59
            r7.b(r4)
        L59:
            return r8
        L5a:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r5
        L5f:
            if (r6 == 0) goto L64
            r7.b(r4)
        L64:
            throw r8
    }

    @Override // K2.Y
    public final java.lang.Integer getVersion() {
            r1 = this;
            E1.S r1 = r1.f10023b
            java.lang.Object r1 = r1.f3096a
            java.util.concurrent.atomic.AtomicInteger r1 = (java.util.concurrent.atomic.AtomicInteger) r1
            int r1 = r1.get()
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r1)
            return r0
    }
}
