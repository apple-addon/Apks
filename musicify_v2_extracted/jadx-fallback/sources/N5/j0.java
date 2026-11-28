package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U5.z f13051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.Context f13052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f13053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.work.WorkerParameters.a f13054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V5.c f13055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.work.a f13056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C4.f f13057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final T5.a f13058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.work.impl.WorkDatabase f13059i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final U5.A f13060j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final U5.InterfaceC2428b f13061k;
    public final java.util.ArrayList l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Nj.C1725t0 f13062m;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.work.a f13063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final V5.c f13064b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final T5.a f13065c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final androidx.work.impl.WorkDatabase f13066d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final U5.z f13067e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.util.ArrayList f13068f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final android.content.Context f13069g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public androidx.work.WorkerParameters.a f13070h;

        @android.annotation.SuppressLint({"LambdaLast"})
        public a(android.content.Context r2, androidx.work.a r3, V5.c r4, T5.a r5, androidx.work.impl.WorkDatabase r6, U5.z r7, java.util.ArrayList r8) {
                r1 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "configuration"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "foregroundProcessor"
                kotlin.jvm.internal.l.g(r5, r0)
                r1.<init>()
                r1.f13063a = r3
                r1.f13064b = r4
                r1.f13065c = r5
                r1.f13066d = r6
                r1.f13067e = r7
                r1.f13068f = r8
                android.content.Context r2 = r2.getApplicationContext()
                java.lang.String r3 = "getApplicationContext(...)"
                kotlin.jvm.internal.l.f(r2, r3)
                r1.f13069g = r2
                androidx.work.WorkerParameters$a r2 = new androidx.work.WorkerParameters$a
                r2.<init>()
                r1.f13070h = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends N5.j0.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final androidx.work.c.a f13071a;

            public a() {
                    r1 = this;
                    r0 = 0
                    r1.<init>(r0)
                    return
            }

            public a(int r1) {
                    r0 = this;
                    androidx.work.c$a$a r1 = new androidx.work.c$a$a
                    r1.<init>()
                    r0.<init>()
                    r0.f13071a = r1
                    return
            }
        }

        /* JADX INFO: renamed from: N5.j0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0126b extends N5.j0.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final androidx.work.c.a f13072a;

            public C0126b(androidx.work.c.a r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f13072a = r1
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends N5.j0.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f13073a;

            public c() {
                    r1 = this;
                    r0 = 0
                    r1.<init>(r0)
                    return
            }

            public c(int r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f13073a = r1
                    return
            }

            public /* synthetic */ c(java.lang.Object r1) {
                    r0 = this;
                    r1 = -256(0xffffffffffffff00, float:NaN)
                    r0.<init>(r1)
                    return
            }
        }

        public b() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    public j0(N5.j0.a r8) {
            r7 = this;
            r7.<init>()
            U5.z r0 = r8.f13067e
            r7.f13051a = r0
            android.content.Context r1 = r8.f13069g
            r7.f13052b = r1
            java.lang.String r0 = r0.f22169a
            r7.f13053c = r0
            androidx.work.WorkerParameters$a r0 = r8.f13070h
            r7.f13054d = r0
            V5.c r0 = r8.f13064b
            r7.f13055e = r0
            androidx.work.a r0 = r8.f13063a
            r7.f13056f = r0
            C4.f r0 = r0.f34053d
            r7.f13057g = r0
            T5.a r0 = r8.f13065c
            r7.f13058h = r0
            androidx.work.impl.WorkDatabase r0 = r8.f13066d
            r7.f13059i = r0
            U5.A r1 = r0.g()
            r7.f13060j = r1
            U5.b r0 = r0.b()
            r7.f13061k = r0
            java.util.ArrayList r1 = r8.f13068f
            r7.l = r1
            r4 = 0
            r6 = 62
            java.lang.String r2 = ","
            r3 = 0
            r5 = 0
            p042bi.v.j0(r1, r2, r3, r4, r5, r6)
            Nj.t0 r8 = Nj.C1727u0.c()
            r7.f13062m = r8
            return
    }

    public static final java.lang.Object a(N5.j0 r16, p150gi.c r17) {
            r0 = r16
            r1 = r17
            boolean r2 = r1 instanceof N5.m0
            if (r2 == 0) goto L17
            r2 = r1
            N5.m0 r2 = (N5.m0) r2
            int r3 = r2.f13087c
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f13087c = r3
            goto L1c
        L17:
            N5.m0 r2 = new N5.m0
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.f13085a
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f13087c
            r5 = 0
            androidx.work.a r6 = r0.f13056f
            r7 = 1
            if (r4 == 0) goto L37
            if (r4 != r7) goto L2f
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L183 java.util.concurrent.CancellationException -> L196
            goto L178
        L2f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L37:
            p020ai.r.b(r1)
            M5.c r1 = r6.f34061m
            r1.getClass()
            boolean r1 = android.os.Trace.isEnabled()
            U5.z r4 = r0.f13051a
            java.lang.String r8 = r4.f22190x
            if (r1 == 0) goto L57
            if (r8 == 0) goto L57
            int r9 = r4.hashCode()
            M5.c r10 = r6.f34061m
            r10.getClass()
            p415u5.a.a(r9, r8)
        L57:
            N5.g0 r9 = new N5.g0
            r9.<init>(r0)
            androidx.work.impl.WorkDatabase r10 = r0.f13059i
            java.lang.Object r9 = r10.runInTransaction(r9)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            r11 = 0
            if (r9 == 0) goto L71
            N5.j0$b$c r0 = new N5.j0$b$c
            r0.<init>(r11)
            return r0
        L71:
            boolean r9 = r4.c()
            java.lang.String r12 = r0.f13053c
            if (r9 == 0) goto L7c
            androidx.work.b r9 = r4.f22173e
            goto Ld4
        L7c:
            M5.t r9 = r6.f34055f
            r9.getClass()
            java.lang.String r9 = r4.f22172d
            java.lang.String r13 = "className"
            kotlin.jvm.internal.l.g(r9, r13)
            int r13 = M5.m.f12271a
            java.lang.Class r9 = java.lang.Class.forName(r9)     // Catch: java.lang.Exception -> La2
            java.lang.Class[] r13 = new java.lang.Class[r5]     // Catch: java.lang.Exception -> La2
            java.lang.reflect.Constructor r9 = r9.getDeclaredConstructor(r13)     // Catch: java.lang.Exception -> La2
            java.lang.Object[] r13 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> La2
            java.lang.Object r9 = r9.newInstance(r13)     // Catch: java.lang.Exception -> La2
            java.lang.String r13 = "null cannot be cast to non-null type androidx.work.InputMerger"
            kotlin.jvm.internal.l.e(r9, r13)     // Catch: java.lang.Exception -> La2
            M5.l r9 = (M5.l) r9     // Catch: java.lang.Exception -> La2
            goto Laa
        La2:
            M5.r r9 = M5.r.a()
            r9.getClass()
            r9 = r11
        Laa:
            if (r9 != 0) goto Lbc
            int r0 = N5.p0.f13110a
            M5.r r0 = M5.r.a()
            r0.getClass()
            N5.j0$b$a r3 = new N5.j0$b$a
            r3.<init>(r5)
            goto L1b0
        Lbc:
            androidx.work.b r13 = r4.f22173e
            java.util.List r13 = Bd.c.l(r13)
            java.util.Collection r13 = (java.util.Collection) r13
            U5.A r14 = r0.f13060j
            java.util.List r14 = r14.l(r12)
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.ArrayList r13 = p042bi.v.u0(r14, r13)
            androidx.work.b r9 = r9.a(r13)
        Ld4:
            androidx.work.WorkerParameters r13 = new androidx.work.WorkerParameters
            java.util.UUID r12 = java.util.UUID.fromString(r12)
            java.util.ArrayList r14 = r0.l
            androidx.work.impl.utils.w r15 = new androidx.work.impl.utils.w
            V5.c r5 = r0.f13055e
            r15.<init>(r10, r5)
            androidx.work.impl.utils.u r7 = new androidx.work.impl.utils.u
            T5.a r11 = r0.f13058h
            r7.<init>(r10, r11, r5)
            r13.<init>()
            r13.f34036a = r12
            r13.f34037b = r9
            java.util.HashSet r9 = new java.util.HashSet
            r9.<init>(r14)
            r13.f34038c = r9
            androidx.work.WorkerParameters$a r9 = r0.f13054d
            r13.f34039d = r9
            int r9 = r4.f22179k
            r13.f34040e = r9
            java.util.concurrent.ExecutorService r9 = r6.f34050a
            r13.f34041f = r9
            Xj.c r9 = r6.f34051b
            r13.f34042g = r9
            r13.f34043h = r5
            M5.g r9 = r6.f34054e
            r13.f34044i = r9
            r13.f34045j = r15
            r13.f34046k = r7
            android.content.Context r11 = r0.f13052b     // Catch: java.lang.Throwable -> L1a1
            java.lang.String r4 = r4.f22171c     // Catch: java.lang.Throwable -> L1a1
            androidx.work.c r4 = r9.b(r11, r4, r13)     // Catch: java.lang.Throwable -> L1a1
            r4.setUsed()
            ei.e r9 = r2.getContext()
            Nj.r0$a r11 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r9 = r9.get(r11)
            kotlin.jvm.internal.l.d(r9)
            Nj.r0 r9 = (Nj.InterfaceC1721r0) r9
            N5.h0 r11 = new N5.h0
            r11.<init>(r4, r1, r8, r0)
            r9.G(r11)
            N5.i0 r1 = new N5.i0
            r1.<init>(r0)
            java.lang.Object r1 = r10.runInTransaction(r1)
            java.lang.String r8 = "runInTransaction(...)"
            kotlin.jvm.internal.l.f(r1, r8)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L151
            N5.j0$b$c r3 = new N5.j0$b$c
            r1 = 0
            r3.<init>(r1)
            goto L1b0
        L151:
            r1 = 0
            boolean r8 = r9.e0()
            if (r8 == 0) goto L15e
            N5.j0$b$c r3 = new N5.j0$b$c
            r3.<init>(r1)
            goto L1b0
        L15e:
            java.lang.String r8 = "getMainThreadExecutor(...)"
            V5.c$a r5 = r5.f23502d
            kotlin.jvm.internal.l.f(r5, r8)
            Nj.C r5 = Ei.N.d(r5)
            N5.n0 r8 = new N5.n0     // Catch: java.lang.Throwable -> L183 java.util.concurrent.CancellationException -> L196
            r8.<init>(r0, r4, r7, r1)     // Catch: java.lang.Throwable -> L183 java.util.concurrent.CancellationException -> L196
            r0 = 1
            r2.f13087c = r0     // Catch: java.lang.Throwable -> L183 java.util.concurrent.CancellationException -> L196
            java.lang.Object r1 = Nj.C1699g.f(r5, r8, r2)     // Catch: java.lang.Throwable -> L183 java.util.concurrent.CancellationException -> L196
            if (r1 != r3) goto L178
            goto L1b0
        L178:
            androidx.work.c$a r1 = (androidx.work.c.a) r1     // Catch: java.lang.Throwable -> L183 java.util.concurrent.CancellationException -> L196
            N5.j0$b$b r3 = new N5.j0$b$b     // Catch: java.lang.Throwable -> L183 java.util.concurrent.CancellationException -> L196
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> L183 java.util.concurrent.CancellationException -> L196
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L183 java.util.concurrent.CancellationException -> L196
            goto L1b0
        L183:
            int r0 = N5.p0.f13110a
            M5.r r0 = M5.r.a()
            r0.getClass()
            r6.getClass()
            N5.j0$b$a r3 = new N5.j0$b$a
            r0 = 0
            r3.<init>(r0)
            goto L1b0
        L196:
            r0 = move-exception
            int r1 = N5.p0.f13110a
            M5.r r1 = M5.r.a()
            r1.getClass()
            throw r0
        L1a1:
            int r0 = N5.p0.f13110a
            M5.r r0 = M5.r.a()
            r0.getClass()
            N5.j0$b$a r3 = new N5.j0$b$a
            r0 = 0
            r3.<init>(r0)
        L1b0:
            return r3
    }

    public final void b(int r6) {
            r5 = this;
            M5.C$b r0 = M5.C.b.ENQUEUED
            U5.A r1 = r5.f13060j
            java.lang.String r2 = r5.f13053c
            r1.o(r0, r2)
            C4.f r0 = r5.f13057g
            r0.getClass()
            long r3 = java.lang.System.currentTimeMillis()
            r1.t(r3, r2)
            U5.z r5 = r5.f13051a
            int r5 = r5.f22189v
            r1.e(r5, r2)
            r3 = -1
            r1.c(r3, r2)
            r1.setStopReason(r2, r6)
            return
    }

    public final void c() {
            r4 = this;
            C4.f r0 = r4.f13057g
            r0.getClass()
            long r0 = java.lang.System.currentTimeMillis()
            U5.A r2 = r4.f13060j
            java.lang.String r3 = r4.f13053c
            r2.t(r0, r3)
            M5.C$b r0 = M5.C.b.ENQUEUED
            r2.o(r0, r3)
            r2.z(r3)
            U5.z r4 = r4.f13051a
            int r4 = r4.f22189v
            r2.e(r4, r3)
            r2.b(r3)
            r0 = -1
            r2.c(r0, r3)
            return
    }

    public final void d(androidx.work.c.a r7) {
            r6 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = r6.f13053c
            java.lang.String[] r1 = new java.lang.String[]{r0}
            java.util.ArrayList r1 = p042bi.o.v(r1)
        Lf:
            boolean r2 = r1.isEmpty()
            U5.A r3 = r6.f13060j
            if (r2 != 0) goto L36
            java.lang.Object r2 = p042bi.s.M(r1)
            java.lang.String r2 = (java.lang.String) r2
            M5.C$b r4 = r3.h(r2)
            M5.C$b r5 = M5.C.b.CANCELLED
            if (r4 == r5) goto L2a
            M5.C$b r4 = M5.C.b.FAILED
            r3.o(r4, r2)
        L2a:
            U5.b r3 = r6.f13061k
            java.util.List r2 = r3.a(r2)
            java.util.Collection r2 = (java.util.Collection) r2
            r1.addAll(r2)
            goto Lf
        L36:
            androidx.work.c$a$a r7 = (androidx.work.c.a.C0408a) r7
            androidx.work.b r7 = r7.f34065a
            java.lang.String r1 = "getOutputData(...)"
            kotlin.jvm.internal.l.f(r7, r1)
            U5.z r6 = r6.f13051a
            int r6 = r6.f22189v
            r3.e(r6, r0)
            r3.u(r0, r7)
            return
    }
}
