package androidx.emoji2.text;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends androidx.emoji2.text.c.AbstractC0355c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.emoji2.text.e.a f30839d = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements androidx.emoji2.text.c.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f30840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p392t2.f f30841b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.emoji2.text.e.a f30842c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.Object f30843d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public android.os.Handler f30844e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public java.util.concurrent.ThreadPoolExecutor f30845f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public java.util.concurrent.ThreadPoolExecutor f30846g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public androidx.emoji2.text.c.h f30847h;

        public b(android.content.Context r3, p392t2.f r4) {
                r2 = this;
                androidx.emoji2.text.e$a r0 = androidx.emoji2.text.e.f30839d
                r2.<init>()
                java.lang.Object r1 = new java.lang.Object
                r1.<init>()
                r2.f30843d = r1
                java.lang.String r1 = "Context cannot be null"
                p133g1.c.f(r3, r1)
                android.content.Context r3 = r3.getApplicationContext()
                r2.f30840a = r3
                r2.f30841b = r4
                r2.f30842c = r0
                return
        }

        @Override // androidx.emoji2.text.c.g
        public final void a(androidx.emoji2.text.c.h r10) {
                r9 = this;
                java.lang.Object r1 = r9.f30843d
                monitor-enter(r1)
                r9.f30847h = r10     // Catch: java.lang.Throwable -> L44
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L44
                java.lang.Object r10 = r9.f30843d
                monitor-enter(r10)
                androidx.emoji2.text.c$h r0 = r9.f30847h     // Catch: java.lang.Throwable -> Lf
                if (r0 != 0) goto L12
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lf
                return
            Lf:
                r0 = move-exception
                r9 = r0
                goto L42
            L12:
                java.util.concurrent.ThreadPoolExecutor r0 = r9.f30845f     // Catch: java.lang.Throwable -> Lf
                if (r0 != 0) goto L35
                java.lang.String r0 = "emojiCompat"
                R2.a r8 = new R2.a     // Catch: java.lang.Throwable -> Lf
                r8.<init>(r0)     // Catch: java.lang.Throwable -> Lf
                java.util.concurrent.ThreadPoolExecutor r1 = new java.util.concurrent.ThreadPoolExecutor     // Catch: java.lang.Throwable -> Lf
                java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> Lf
                java.util.concurrent.LinkedBlockingDeque r7 = new java.util.concurrent.LinkedBlockingDeque     // Catch: java.lang.Throwable -> Lf
                r7.<init>()     // Catch: java.lang.Throwable -> Lf
                r2 = 0
                r3 = 1
                r4 = 15
                r1.<init>(r2, r3, r4, r6, r7, r8)     // Catch: java.lang.Throwable -> Lf
                r0 = 1
                r1.allowCoreThreadTimeOut(r0)     // Catch: java.lang.Throwable -> Lf
                r9.f30846g = r1     // Catch: java.lang.Throwable -> Lf
                r9.f30845f = r1     // Catch: java.lang.Throwable -> Lf
            L35:
                java.util.concurrent.ThreadPoolExecutor r0 = r9.f30845f     // Catch: java.lang.Throwable -> Lf
                R2.j r1 = new R2.j     // Catch: java.lang.Throwable -> Lf
                r2 = 0
                r1.<init>(r9, r2)     // Catch: java.lang.Throwable -> Lf
                r0.execute(r1)     // Catch: java.lang.Throwable -> Lf
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lf
                return
            L42:
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lf
                throw r9
            L44:
                r0 = move-exception
                r9 = r0
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L44
                throw r9
        }

        public final void b() {
                r4 = this;
                java.lang.Object r0 = r4.f30843d
                monitor-enter(r0)
                r1 = 0
                r4.f30847h = r1     // Catch: java.lang.Throwable -> Lf
                android.os.Handler r2 = r4.f30844e     // Catch: java.lang.Throwable -> Lf
                if (r2 == 0) goto L11
                r3 = 0
                r2.removeCallbacks(r3)     // Catch: java.lang.Throwable -> Lf
                goto L11
            Lf:
                r4 = move-exception
                goto L20
            L11:
                r4.f30844e = r1     // Catch: java.lang.Throwable -> Lf
                java.util.concurrent.ThreadPoolExecutor r2 = r4.f30846g     // Catch: java.lang.Throwable -> Lf
                if (r2 == 0) goto L1a
                r2.shutdown()     // Catch: java.lang.Throwable -> Lf
            L1a:
                r4.f30845f = r1     // Catch: java.lang.Throwable -> Lf
                r4.f30846g = r1     // Catch: java.lang.Throwable -> Lf
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
                return
            L20:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
                throw r4
        }

        public final p392t2.m c() {
                r3 = this;
                androidx.emoji2.text.e$a r0 = r3.f30842c     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3c
                android.content.Context r1 = r3.f30840a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3c
                t2.f r3 = r3.f30841b     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3c
                r0.getClass()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3c
                java.util.List r3 = java.util.List.of(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3c
                t2.l r3 = p392t2.e.a(r1, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3c
                int r0 = r3.f75856a
                if (r0 != 0) goto L2e
                java.util.List<t2.m[]> r3 = r3.f75857b
                r0 = 0
                java.lang.Object r3 = r3.get(r0)
                t2.m[] r3 = (p392t2.m[]) r3
                if (r3 == 0) goto L26
                int r1 = r3.length
                if (r1 == 0) goto L26
                r3 = r3[r0]
                return r3
            L26:
                java.lang.RuntimeException r3 = new java.lang.RuntimeException
                java.lang.String r0 = "fetchFonts failed (empty result)"
                r3.<init>(r0)
                throw r3
            L2e:
                java.lang.RuntimeException r3 = new java.lang.RuntimeException
                java.lang.String r1 = "fetchFonts failed ("
                java.lang.String r2 = ")"
                java.lang.String r0 = J3.C1358q.d(r0, r1, r2)
                r3.<init>(r0)
                throw r3
            L3c:
                r3 = move-exception
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                java.lang.String r1 = "provider not found"
                r0.<init>(r1, r3)
                throw r0
        }
    }

    static {
            androidx.emoji2.text.e$a r0 = new androidx.emoji2.text.e$a
            r0.<init>()
            androidx.emoji2.text.e.f30839d = r0
            return
    }
}
