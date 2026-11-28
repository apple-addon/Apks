package p041bh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final bh.f.b f36181c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final N2.c f36182d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Dg.a f36183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p041bh.b f36184b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<K2.C1574b, O2.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final bh.f.a f36185a = null;

        static {
                bh.f$a r0 = new bh.f$a
                r1 = 1
                r0.<init>(r1)
                bh.f.a.f36185a = r0
                return
        }

        @Override // p308oi.l
        public final O2.e invoke(K2.C1574b r1) {
                r0 = this;
                K2.b r1 = (K2.C1574b) r1
                java.lang.String r0 = "ex"
                kotlin.jvm.internal.l.g(r1, r0)
                int r0 = android.os.Build.VERSION.SDK_INT
                r1 = 33
                if (r0 < r1) goto L17
                java.lang.String r0 = p385sg.f.a()
                java.lang.String r1 = "myProcessName()"
                kotlin.jvm.internal.l.f(r0, r1)
                goto L21
            L17:
                java.lang.String r0 = android.app.Application.getProcessName()
                if (r0 == 0) goto L1e
                goto L21
            L1e:
                p384se.f.a()
            L21:
                O2.a r0 = O2.f.a()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ p445vi.l<java.lang.Object>[] f36186a = null;

        static {
                kotlin.jvm.internal.z r0 = new kotlin.jvm.internal.z
                java.lang.Class<bh.f$b> r1 = bh.f.b.class
                java.lang.String r2 = "dataStore"
                java.lang.String r3 = "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;"
                r0.<init>(r2, r3, r1)
                kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
                vi.o r0 = r1.h(r0)
                r1 = 1
                vi.l[] r1 = new p445vi.l[r1]
                r2 = 0
                r1[r2] = r0
                bh.f.b.f36186a = r1
                return
        }

        public b() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            bh.f$b r0 = new bh.f$b
            r0.<init>()
            p041bh.f.f36181c = r0
            java.lang.String r0 = Zg.s.f28541b
            L2.b r1 = new L2.b
            bh.f$a r2 = bh.f.a.f36185a
            r1.<init>(r2)
            r2 = 12
            r3 = 0
            N2.c r0 = Eg.b.e(r0, r1, r3, r2)
            p041bh.f.f36182d = r0
            return
    }

    public f(p229kg.f r9, p108ei.e r10, p108ei.e r11, Qg.g r12) {
            r8 = this;
            r9.a()
            android.content.Context r0 = r9.f62893a
            java.lang.String r1 = "firebaseApp.applicationContext"
            kotlin.jvm.internal.l.f(r0, r1)
            Zg.x r1 = Zg.x.f28575a
            r1.getClass()
            Zg.b r5 = Zg.x.a(r9)
            Dg.a r9 = new Dg.a
            r9.<init>(r0)
            bh.b r2 = new bh.b
            bh.d r6 = new bh.d
            r6.<init>(r5, r10)
            bh.f$b r10 = p041bh.f.f36181c
            r10.getClass()
            vi.l<java.lang.Object>[] r10 = bh.f.b.f36186a
            r1 = 0
            r10 = r10[r1]
            N2.c r1 = p041bh.f.f36182d
            java.lang.Object r10 = r1.a(r0, r10)
            r7 = r10
            K2.i r7 = (K2.InterfaceC1581i) r7
            r3 = r11
            r4 = r12
            r2.<init>(r3, r4, r5, r6, r7)
            r8.<init>()
            r8.f36183a = r9
            r8.f36184b = r2
            return
    }

    public final double a() {
            r7 = this;
            Dg.a r0 = r7.f36183a
            java.lang.Object r0 = r0.f2865a
            android.os.Bundle r0 = (android.os.Bundle) r0
            java.lang.String r1 = "firebase_sessions_sampling_rate"
            boolean r2 = r0.containsKey(r1)
            if (r2 == 0) goto L17
            double r0 = r0.getDouble(r1)
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            goto L18
        L17:
            r0 = 0
        L18:
            r1 = 0
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            if (r0 == 0) goto L2b
            double r5 = r0.doubleValue()
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 > 0) goto L2b
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 > 0) goto L2b
            return r5
        L2b:
            bh.b r7 = r7.f36184b
            bh.h r7 = r7.b()
            bh.e r7 = r7.f36197b
            if (r7 == 0) goto L47
            java.lang.Double r7 = r7.f36177b
            if (r7 == 0) goto L46
            double r5 = r7.doubleValue()
            int r7 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r7 > 0) goto L46
            int r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r7 > 0) goto L46
            return r5
        L46:
            return r3
        L47:
            java.lang.String r7 = "sessionConfigs"
            kotlin.jvm.internal.l.m(r7)
            r7 = 0
            throw r7
    }

    public final java.lang.Object b(p150gi.c r6) {
            r5 = this;
            boolean r0 = r6 instanceof p041bh.g
            if (r0 == 0) goto L13
            r0 = r6
            bh.g r0 = (p041bh.g) r0
            int r1 = r0.f36190d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f36190d = r1
            goto L18
        L13:
            bh.g r0 = new bh.g
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f36188b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f36190d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r6)
            goto L57
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            bh.f r5 = r0.f36187a
            p020ai.r.b(r6)
            goto L49
        L38:
            p020ai.r.b(r6)
            r0.f36187a = r5
            r0.f36190d = r4
            Dg.a r6 = r5.f36183a
            r6.getClass()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            if (r6 != r1) goto L49
            goto L56
        L49:
            bh.b r5 = r5.f36184b
            r6 = 0
            r0.f36187a = r6
            r0.f36190d = r3
            java.lang.Object r5 = r5.d(r0)
            if (r5 != r1) goto L57
        L56:
            return r1
        L57:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
