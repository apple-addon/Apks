package Bg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f1434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.io.File f1435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.io.File f1436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.io.File f1437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.io.File f1438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.io.File f1439f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.io.File f1440g;

    public g(android.content.Context r5) {
            r4 = this;
            r4.<init>()
            sg.g r0 = p385sg.g.f75698a
            yg.F$e$d$a$c r0 = r0.c(r5)
            java.lang.String r0 = r0.c()
            r4.f1434a = r0
            java.io.File r5 = r5.getFilesDir()
            r4.f1435b = r5
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L44
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = ".crashlytics.v3"
            r1.<init>(r2)
            java.lang.String r2 = java.io.File.separator
            r1.append(r2)
            int r2 = r0.length()
            r3 = 40
            if (r2 <= r3) goto L34
            java.lang.String r0 = p443vg.C6353h.i(r0)
            goto L3c
        L34:
            java.lang.String r2 = "[^a-zA-Z0-9.]"
            java.lang.String r3 = "_"
            java.lang.String r0 = r0.replaceAll(r2, r3)
        L3c:
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            goto L46
        L44:
            java.lang.String r0 = ".com.google.firebase.crashlytics.files.v1"
        L46:
            java.io.File r1 = new java.io.File
            r1.<init>(r5, r0)
            d(r1)
            r4.f1436c = r1
            java.io.File r5 = new java.io.File
            java.lang.String r0 = "open-sessions"
            r5.<init>(r1, r0)
            d(r5)
            r4.f1437d = r5
            java.io.File r5 = new java.io.File
            java.lang.String r0 = "reports"
            r5.<init>(r1, r0)
            d(r5)
            r4.f1438e = r5
            java.io.File r5 = new java.io.File
            java.lang.String r0 = "priority-reports"
            r5.<init>(r1, r0)
            d(r5)
            r4.f1439f = r5
            java.io.File r5 = new java.io.File
            java.lang.String r0 = "native-reports"
            r5.<init>(r1, r0)
            d(r5)
            r4.f1440g = r5
            return
    }

    public static synchronized void d(java.io.File r3) {
            java.lang.Class<Bg.g> r0 = Bg.g.class
            monitor-enter(r0)
            boolean r1 = r3.exists()     // Catch: java.lang.Throwable -> L1e
            if (r1 == 0) goto L20
            boolean r1 = r3.isDirectory()     // Catch: java.lang.Throwable -> L1e
            if (r1 == 0) goto L11
            monitor-exit(r0)
            return
        L11:
            r3.toString()     // Catch: java.lang.Throwable -> L1e
            java.lang.String r1 = "FirebaseCrashlytics"
            r2 = 3
            android.util.Log.isLoggable(r1, r2)     // Catch: java.lang.Throwable -> L1e
            r3.delete()     // Catch: java.lang.Throwable -> L1e
            goto L20
        L1e:
            r3 = move-exception
            goto L2b
        L20:
            boolean r1 = r3.mkdirs()     // Catch: java.lang.Throwable -> L1e
            if (r1 != 0) goto L29
            r3.toString()     // Catch: java.lang.Throwable -> L1e
        L29:
            monitor-exit(r0)
            return
        L2b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1e
            throw r3
    }

    public static boolean e(java.io.File r4) {
            java.io.File[] r0 = r4.listFiles()
            if (r0 == 0) goto L12
            int r1 = r0.length
            r2 = 0
        L8:
            if (r2 >= r1) goto L12
            r3 = r0[r2]
            e(r3)
            int r2 = r2 + 1
            goto L8
        L12:
            boolean r4 = r4.delete()
            return r4
    }

    public static <T> java.util.List<T> f(T[] r0) {
            if (r0 != 0) goto L5
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
        L5:
            java.util.List r0 = java.util.Arrays.asList(r0)
            return r0
    }

    public final void a(java.lang.String r2) {
            r1 = this;
            java.io.File r0 = new java.io.File
            java.io.File r1 = r1.f1435b
            r0.<init>(r1, r2)
            boolean r1 = r0.exists()
            if (r1 == 0) goto L1c
            boolean r1 = e(r0)
            if (r1 == 0) goto L1c
            r0.getPath()
            java.lang.String r1 = "FirebaseCrashlytics"
            r2 = 3
            android.util.Log.isLoggable(r1, r2)
        L1c:
            return
    }

    public final java.io.File b(java.lang.String r3) {
            r2 = this;
            java.io.File r0 = new java.io.File
            java.io.File r1 = new java.io.File
            java.io.File r2 = r2.f1437d
            r1.<init>(r2, r3)
            r1.mkdirs()
            java.lang.String r2 = "native"
            r0.<init>(r1, r2)
            r0.mkdirs()
            return r0
    }

    public final java.io.File c(java.lang.String r3, java.lang.String r4) {
            r2 = this;
            java.io.File r0 = new java.io.File
            java.io.File r1 = new java.io.File
            java.io.File r2 = r2.f1437d
            r1.<init>(r2, r3)
            r1.mkdirs()
            r0.<init>(r1, r4)
            return r0
    }
}
