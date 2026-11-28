package p212k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k.f.c f61551a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f61552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static p352r2.f f61553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static p352r2.f f61554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static java.lang.Boolean f61555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f61556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final F.C1094b<java.lang.ref.WeakReference<p212k.f>> f61557g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.lang.Object f61558h = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.lang.Object f61559j = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static android.os.LocaleList a(java.lang.String r0) {
                android.os.LocaleList r0 = android.os.LocaleList.forLanguageTags(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public static android.os.LocaleList a(java.lang.Object r0) {
                android.app.LocaleManager r0 = (android.app.LocaleManager) r0
                android.os.LocaleList r0 = r0.getApplicationLocales()
                return r0
        }

        public static void b(java.lang.Object r0, android.os.LocaleList r1) {
                android.app.LocaleManager r0 = (android.app.LocaleManager) r0
                r0.setApplicationLocales(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements java.util.concurrent.Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f61560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayDeque f61561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final k.f.d f61562c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.Runnable f61563d;

        public c(k.f.d r2) {
                r1 = this;
                r1.<init>()
                java.lang.Object r0 = new java.lang.Object
                r0.<init>()
                r1.f61560a = r0
                java.util.ArrayDeque r0 = new java.util.ArrayDeque
                r0.<init>()
                r1.f61561b = r0
                r1.f61562c = r2
                return
        }

        public final void a() {
                r2 = this;
                java.lang.Object r0 = r2.f61560a
                monitor-enter(r0)
                java.util.ArrayDeque r1 = r2.f61561b     // Catch: java.lang.Throwable -> L15
                java.lang.Object r1 = r1.poll()     // Catch: java.lang.Throwable -> L15
                java.lang.Runnable r1 = (java.lang.Runnable) r1     // Catch: java.lang.Throwable -> L15
                r2.f61563d = r1     // Catch: java.lang.Throwable -> L15
                if (r1 == 0) goto L17
                k.f$d r2 = r2.f61562c     // Catch: java.lang.Throwable -> L15
                r2.execute(r1)     // Catch: java.lang.Throwable -> L15
                goto L17
            L15:
                r2 = move-exception
                goto L19
            L17:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
                return
            L19:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
                throw r2
        }

        @Override // java.util.concurrent.Executor
        public final void execute(java.lang.Runnable r4) {
                r3 = this;
                java.lang.Object r0 = r3.f61560a
                monitor-enter(r0)
                java.util.ArrayDeque r1 = r3.f61561b     // Catch: java.lang.Throwable -> L15
                k.g r2 = new k.g     // Catch: java.lang.Throwable -> L15
                r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L15
                r1.add(r2)     // Catch: java.lang.Throwable -> L15
                java.lang.Runnable r4 = r3.f61563d     // Catch: java.lang.Throwable -> L15
                if (r4 != 0) goto L17
                r3.a()     // Catch: java.lang.Throwable -> L15
                goto L17
            L15:
                r3 = move-exception
                goto L19
            L17:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
                return
            L19:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d implements java.util.concurrent.Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(java.lang.Runnable r1) {
                r0 = this;
                java.lang.Thread r0 = new java.lang.Thread
                r0.<init>(r1)
                r0.start()
                return
        }
    }

    static {
            k.f$c r0 = new k.f$c
            k.f$d r1 = new k.f$d
            r1.<init>()
            r0.<init>(r1)
            p212k.f.f61551a = r0
            r0 = -100
            p212k.f.f61552b = r0
            r0 = 0
            p212k.f.f61553c = r0
            p212k.f.f61554d = r0
            p212k.f.f61555e = r0
            r1 = 0
            p212k.f.f61556f = r1
            F.b r1 = new F.b
            r1.<init>(r0)
            p212k.f.f61557g = r1
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            p212k.f.f61558h = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            p212k.f.f61559j = r0
            return
    }

    public f() {
            r0 = this;
            r0.<init>()
            return
    }

    public static boolean i(android.content.Context r4) {
            java.lang.Boolean r0 = p212k.f.f61555e
            if (r0 != 0) goto L30
            int r0 = p212k.u.f61672a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2c
            int r0 = k.u.a.a()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2c
            r0 = r0 | 128(0x80, float:1.8E-43)
            android.content.pm.PackageManager r1 = r4.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2c
            android.content.ComponentName r2 = new android.content.ComponentName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2c
            java.lang.Class<k.u> r3 = p212k.u.class
            r2.<init>(r4, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2c
            android.content.pm.ServiceInfo r4 = r1.getServiceInfo(r2, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2c
            android.os.Bundle r4 = r4.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2c
            if (r4 == 0) goto L30
            java.lang.String r0 = "autoStoreLocales"
            boolean r4 = r4.getBoolean(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2c
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2c
            p212k.f.f61555e = r4     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2c
            goto L30
        L2c:
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            p212k.f.f61555e = r4
        L30:
            java.lang.Boolean r4 = p212k.f.f61555e
            boolean r4 = r4.booleanValue()
            return r4
    }

    public static void m(p212k.h r3) {
            java.lang.Object r0 = p212k.f.f61558h
            monitor-enter(r0)
            F.b<java.lang.ref.WeakReference<k.f>> r1 = p212k.f.f61557g     // Catch: java.lang.Throwable -> L27
            r1.getClass()     // Catch: java.lang.Throwable -> L27
            F.b$a r2 = new F.b$a     // Catch: java.lang.Throwable -> L27
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L27
        Ld:
            boolean r1 = r2.hasNext()     // Catch: java.lang.Throwable -> L27
            if (r1 == 0) goto L29
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L27
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1     // Catch: java.lang.Throwable -> L27
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L27
            k.f r1 = (p212k.f) r1     // Catch: java.lang.Throwable -> L27
            if (r1 == r3) goto L23
            if (r1 != 0) goto Ld
        L23:
            r2.remove()     // Catch: java.lang.Throwable -> L27
            goto Ld
        L27:
            r3 = move-exception
            goto L2b
        L29:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            return
        L2b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            throw r3
    }

    public abstract void c(android.view.View r1, android.view.ViewGroup.LayoutParams r2);

    public abstract boolean d();

    public abstract <T extends android.view.View> T e(int r1);

    public android.content.Context f() {
            r0 = this;
            r0 = 0
            return r0
    }

    public abstract void g();

    public abstract void h();

    public abstract void j();

    public abstract void k();

    public abstract void l();

    public abstract boolean n(int r1);

    public abstract void o(int r1);

    public abstract void p(android.view.View r1);

    public abstract void q(android.view.View r1, android.view.ViewGroup.LayoutParams r2);

    public abstract void r(java.lang.CharSequence r1);

    public abstract p289o.b s(o.b.a r1);
}
