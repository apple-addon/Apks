package Z2;

/* JADX INFO: renamed from: Z2.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2792z0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Z2.C2792z0.a f27935g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f27936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedHashMap f27937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f27939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.LinkedHashSet f27940e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.Set<java.lang.Integer> f27941f;

    /* JADX INFO: renamed from: Z2.z0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final java.lang.Object a(android.content.Context r7, int r8, p150gi.c r9) {
                r6 = this;
                boolean r0 = r9 instanceof Z2.C2790y0
                if (r0 == 0) goto L13
                r0 = r9
                Z2.y0 r0 = (Z2.C2790y0) r0
                int r1 = r0.f27934e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f27934e = r1
                goto L18
            L13:
                Z2.y0 r0 = new Z2.y0
                r0.<init>(r6, r9)
            L18:
                java.lang.Object r6 = r0.f27932c
                fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r0.f27934e
                r2 = 1
                if (r1 == 0) goto L33
                if (r1 != r2) goto L2b
                int r8 = r0.f27931b
                android.content.Context r7 = r0.f27930a
                p020ai.r.b(r6)     // Catch: java.io.IOException -> L50 K2.C1574b -> L55
                goto L4b
            L2b:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L33:
                p020ai.r.b(r6)
                k3.f r6 = p216k3.f.f61860a     // Catch: java.io.IOException -> L50 K2.C1574b -> L55
                Z2.F0 r1 = Z2.F0.f27644a     // Catch: java.io.IOException -> L50 K2.C1574b -> L55
                java.lang.String r3 = Z2.q1.b(r8)     // Catch: java.io.IOException -> L50 K2.C1574b -> L55
                r0.f27930a = r7     // Catch: java.io.IOException -> L50 K2.C1574b -> L55
                r0.f27931b = r8     // Catch: java.io.IOException -> L50 K2.C1574b -> L55
                r0.f27934e = r2     // Catch: java.io.IOException -> L50 K2.C1574b -> L55
                java.lang.Object r6 = r6.a(r7, r1, r3, r0)     // Catch: java.io.IOException -> L50 K2.C1574b -> L55
                if (r6 != r9) goto L4b
                return r9
            L4b:
                c3.f r6 = (p049c3.f) r6     // Catch: java.io.IOException -> L50 K2.C1574b -> L55
            L4d:
                r1 = r7
                r4 = r8
                goto L5a
            L50:
                c3.f r6 = p049c3.f.u()
                goto L4d
            L55:
                c3.f r6 = p049c3.f.u()
                goto L4d
            L5a:
                androidx.glance.appwidget.protobuf.z$e r7 = r6.v()
                r8 = 10
                int r8 = p042bi.p.A(r7, r8)
                int r8 = p042bi.G.n(r8)
                r9 = 16
                if (r8 >= r9) goto L6d
                r8 = r9
            L6d:
                java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
                r9.<init>(r8)
                java.util.Iterator r7 = r7.iterator()
            L76:
                boolean r8 = r7.hasNext()
                if (r8 == 0) goto La0
                java.lang.Object r8 = r7.next()
                c3.g r8 = (p049c3.g) r8
                c3.h r0 = r8.t()
                int r8 = r8.u()
                java.lang.Integer r2 = new java.lang.Integer
                r2.<init>(r8)
                kotlin.Pair r8 = new kotlin.Pair
                r8.<init>(r0, r2)
                java.lang.Object r0 = r8.getFirst()
                java.lang.Object r8 = r8.getSecond()
                r9.put(r0, r8)
                goto L76
            La0:
                java.util.LinkedHashMap r2 = p042bi.H.B(r9)
                Z2.z0 r0 = new Z2.z0
                int r3 = r6.w()
                java.util.Collection r6 = r2.values()
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                java.util.Set r5 = p042bi.v.Q0(r6)
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }
    }

    static {
            Z2.z0$a r0 = new Z2.z0$a
            r0.<init>()
            Z2.C2792z0.f27935g = r0
            return
    }

    public C2792z0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C2792z0(android.content.Context r2, java.util.LinkedHashMap r3, int r4, int r5, java.util.Set r6) {
            r1 = this;
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r1.<init>()
            r1.f27936a = r2
            r1.f27937b = r3
            r1.f27938c = r4
            r1.f27939d = r5
            r1.f27940e = r0
            r1.f27941f = r6
            return
    }

    public final int a(X2.k r4) {
            r3 = this;
            android.content.Context r0 = r3.f27936a
            c3.h r4 = Z2.q1.a(r0, r4)
            monitor-enter(r3)
            java.util.LinkedHashMap r0 = r3.f27937b     // Catch: java.lang.Throwable -> L20
            java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Throwable -> L20
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L22
            int r4 = r0.intValue()     // Catch: java.lang.Throwable -> L20
            java.util.LinkedHashSet r0 = r3.f27940e     // Catch: java.lang.Throwable -> L20
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L20
            r0.add(r1)     // Catch: java.lang.Throwable -> L20
            monitor-exit(r3)
            return r4
        L20:
            r4 = move-exception
            goto L68
        L22:
            int r0 = r3.f27938c     // Catch: java.lang.Throwable -> L20
        L24:
            java.util.Set<java.lang.Integer> r1 = r3.f27941f     // Catch: java.lang.Throwable -> L20
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L20
            boolean r1 = r1.contains(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L42
            int r0 = r0 + 1
            int r1 = Z2.D0.f27629c     // Catch: java.lang.Throwable -> L20
            int r0 = r0 % r1
            int r1 = r3.f27938c     // Catch: java.lang.Throwable -> L20
            if (r0 == r1) goto L3a
            goto L24
        L3a:
            java.lang.String r4 = "Cannot assign a valid layout index to the new layout: no free index left."
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L20
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L20
            throw r0     // Catch: java.lang.Throwable -> L20
        L42:
            int r1 = r0 + 1
            int r2 = Z2.D0.f27629c     // Catch: java.lang.Throwable -> L20
            int r1 = r1 % r2
            r3.f27938c = r1     // Catch: java.lang.Throwable -> L20
            java.util.LinkedHashSet r1 = r3.f27940e     // Catch: java.lang.Throwable -> L20
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L20
            r1.add(r2)     // Catch: java.lang.Throwable -> L20
            java.util.Set<java.lang.Integer> r1 = r3.f27941f     // Catch: java.lang.Throwable -> L20
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L20
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L20
            r1.add(r2)     // Catch: java.lang.Throwable -> L20
            java.util.LinkedHashMap r1 = r3.f27937b     // Catch: java.lang.Throwable -> L20
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L20
            r1.put(r4, r2)     // Catch: java.lang.Throwable -> L20
            monitor-exit(r3)
            return r0
        L68:
            monitor-exit(r3)
            throw r4
    }

    public final java.lang.Object b(Z2.C2766m r7) {
            r6 = this;
            k3.f r0 = p216k3.f.f61860a
            Z2.F0 r2 = Z2.F0.f27644a
            int r1 = r6.f27939d
            java.lang.String r3 = Z2.q1.b(r1)
            Z2.A0 r4 = new Z2.A0
            r1 = 0
            r4.<init>(r6, r1)
            android.content.Context r1 = r6.f27936a
            r5 = r7
            java.lang.Object r6 = r0.d(r1, r2, r3, r4, r5)
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            if (r6 != r7) goto L1c
            return r6
        L1c:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
