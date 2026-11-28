package N4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f12794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N4.i.d f12795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final N4.i.c f12796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public N4.i.a f12797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public N4.h f12798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public N4.k f12800g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12801h;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b extends N4.i.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f12802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.concurrent.Executor f12803b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public N4.a.C0122a f12804c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public N4.g f12805d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.util.ArrayList f12806e;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final N4.g f12807a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f12808b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final boolean f12809c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final boolean f12810d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final boolean f12811e;

            public a(N4.g r1, int r2, boolean r3, boolean r4, boolean r5) {
                    r0 = this;
                    r0.<init>()
                    r0.f12807a = r1
                    r0.f12808b = r2
                    r0.f12809c = r3
                    r0.f12810d = r4
                    r0.f12811e = r5
                    return
            }
        }

        public b() {
                r1 = this;
                r1.<init>()
                java.lang.Object r0 = new java.lang.Object
                r0.<init>()
                r1.f12802a = r0
                return
        }

        public java.lang.String j() {
                r0 = this;
                r0 = 0
                return r0
        }

        public java.lang.String k() {
                r0 = this;
                r0 = 0
                return r0
        }

        public final void l(N4.g r5, java.util.ArrayList r6) {
                r4 = this;
                if (r5 == 0) goto L23
                java.lang.Object r0 = r4.f12802a
                monitor-enter(r0)
                java.util.concurrent.Executor r1 = r4.f12803b     // Catch: java.lang.Throwable -> L14
                if (r1 == 0) goto L16
                N4.a$a r2 = r4.f12804c     // Catch: java.lang.Throwable -> L14
                N4.j r3 = new N4.j     // Catch: java.lang.Throwable -> L14
                r3.<init>(r4, r2, r5, r6)     // Catch: java.lang.Throwable -> L14
                r1.execute(r3)     // Catch: java.lang.Throwable -> L14
                goto L1f
            L14:
                r4 = move-exception
                goto L21
            L16:
                r4.f12805d = r5     // Catch: java.lang.Throwable -> L14
                java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L14
                r5.<init>(r6)     // Catch: java.lang.Throwable -> L14
                r4.f12806e = r5     // Catch: java.lang.Throwable -> L14
            L1f:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
                return
            L21:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
                throw r4
            L23:
                java.lang.NullPointerException r4 = new java.lang.NullPointerException
                java.lang.String r5 = "groupRoute must not be null"
                r4.<init>(r5)
                throw r4
        }

        public abstract void m(java.lang.String r1);

        public abstract void n(java.lang.String r1);

        public abstract void o(java.util.ArrayList r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c extends android.os.Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ N4.i f12812a;

        public c(N4.i r1) {
                r0 = this;
                r0.f12812a = r1
                r0.<init>()
                return
        }

        @Override // android.os.Handler
        public final void handleMessage(android.os.Message r3) {
                r2 = this;
                int r3 = r3.what
                r0 = 1
                r1 = 0
                N4.i r2 = r2.f12812a
                if (r3 == r0) goto L14
                r0 = 2
                if (r3 == r0) goto Lc
                goto L29
            Lc:
                r2.f12799f = r1
                N4.h r3 = r2.f12798e
                r2.e(r3)
                return
            L14:
                r2.f12801h = r1
                N4.i$a r3 = r2.f12797d
                if (r3 == 0) goto L29
                N4.k r0 = r2.f12800g
                N4.a$e r3 = (N4.a.e) r3
                N4.a r3 = r3.f12749a
                N4.m$f r2 = r3.d(r2)
                if (r2 == 0) goto L29
                r3.p(r2, r0)
            L29:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.ComponentName f12813a;

        public d(android.content.ComponentName r1) {
                r0 = this;
                r0.<init>()
                r0.f12813a = r1
                return
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ProviderMetadata{ componentName="
                r0.<init>(r1)
                android.content.ComponentName r2 = r2.f12813a
                java.lang.String r2 = r2.flattenToShortString()
                r0.append(r2)
                java.lang.String r2 = " }"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {
        public e() {
                r0 = this;
                r0.<init>()
                return
        }

        public void d() {
                r0 = this;
                return
        }

        public void e() {
                r0 = this;
                return
        }

        public void f(int r1) {
                r0 = this;
                return
        }

        @java.lang.Deprecated
        public void g() {
                r0 = this;
                return
        }

        public void h(int r1) {
                r0 = this;
                r0.g()
                return
        }

        public void i(int r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final N4.i.f f12814b = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.Bundle f12815a;

        static {
                android.os.Bundle r0 = new android.os.Bundle
                r0.<init>()
                N4.i$f r1 = new N4.i$f
                r1.<init>(r0)
                N4.i.f.f12814b = r1
                return
        }

        public f(android.os.Bundle r2) {
                r1 = this;
                r1.<init>()
                android.os.Bundle r0 = new android.os.Bundle
                r0.<init>(r2)
                r1.f12815a = r0
                return
        }
    }

    public i(android.content.Context r3, N4.i.d r4) {
            r2 = this;
            r2.<init>()
            N4.i$c r0 = new N4.i$c
            r0.<init>(r2)
            r2.f12796c = r0
            if (r3 == 0) goto L24
            r2.f12794a = r3
            if (r4 != 0) goto L21
            N4.i$d r4 = new N4.i$d
            android.content.ComponentName r0 = new android.content.ComponentName
            java.lang.Class r1 = r2.getClass()
            r0.<init>(r3, r1)
            r4.<init>(r0)
            r2.f12795b = r4
            return
        L21:
            r2.f12795b = r4
            return
        L24:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "context must not be null"
            r2.<init>(r3)
            throw r2
    }

    public N4.i.b a(java.lang.String r1, N4.i.f r2) {
            r0 = this;
            if (r1 == 0) goto L4
            r0 = 0
            return r0
        L4:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "initialMemberRouteId cannot be null."
            r0.<init>(r1)
            throw r0
    }

    public N4.i.e b(java.lang.String r1) {
            r0 = this;
            if (r1 == 0) goto L4
            r0 = 0
            return r0
        L4:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "routeId cannot be null"
            r0.<init>(r1)
            throw r0
    }

    public N4.i.e c(java.lang.String r1, N4.i.f r2) {
            r0 = this;
            N4.i$e r0 = r0.b(r1)
            return r0
    }

    public N4.i.e d(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            if (r1 == 0) goto L13
            if (r2 == 0) goto Lb
            N4.i$f r2 = N4.i.f.f12814b
            N4.i$e r0 = r0.c(r1, r2)
            return r0
        Lb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "routeGroupId cannot be null"
            r0.<init>(r1)
            throw r0
        L13:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "routeId cannot be null"
            r0.<init>(r1)
            throw r0
    }

    public void e(N4.h r1) {
            r0 = this;
            return
    }

    public final void f(N4.k r2) {
            r1 = this;
            N4.m.b()
            N4.k r0 = r1.f12800g
            if (r0 == r2) goto L15
            r1.f12800g = r2
            boolean r2 = r1.f12801h
            if (r2 != 0) goto L15
            r2 = 1
            r1.f12801h = r2
            N4.i$c r1 = r1.f12796c
            r1.sendEmptyMessage(r2)
        L15:
            return
    }

    public final void g(N4.h r2) {
            r1 = this;
            N4.m.b()
            N4.h r0 = r1.f12798e
            boolean r0 = java.util.Objects.equals(r0, r2)
            if (r0 == 0) goto Lc
            goto L1b
        Lc:
            r1.f12798e = r2
            boolean r2 = r1.f12799f
            if (r2 != 0) goto L1b
            r2 = 1
            r1.f12799f = r2
            N4.i$c r1 = r1.f12796c
            r2 = 2
            r1.sendEmptyMessage(r2)
        L1b:
            return
    }
}
