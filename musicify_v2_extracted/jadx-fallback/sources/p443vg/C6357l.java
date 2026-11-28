package p443vg;

/* JADX INFO: renamed from: vg.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6357l implements p019ah.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p443vg.E f77823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p443vg.C6356k f77824b;

    public C6357l(p443vg.E r1, Bg.g r2) {
            r0 = this;
            r0.<init>()
            r0.f77823a = r1
            vg.k r1 = new vg.k
            r1.<init>(r2)
            r0.f77824b = r1
            return
    }

    @Override // p019ah.c
    public final boolean a() {
            r0 = this;
            vg.E r0 = r0.f77823a
            boolean r0 = r0.b()
            return r0
    }

    @Override // p019ah.c
    public final ah.c.a b() {
            r0 = this;
            ah.c$a r0 = ah.c.a.CRASHLYTICS
            return r0
    }

    @Override // p019ah.c
    public final void c(ah.c.b r4) {
            r3 = this;
            java.util.Objects.toString(r4)
            java.lang.String r0 = "FirebaseCrashlytics"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)
            vg.k r3 = r3.f77824b
            java.lang.String r4 = r4.f29088a
            monitor-enter(r3)
            java.lang.String r0 = r3.f77822c     // Catch: java.lang.Throwable -> L2c
            boolean r0 = java.util.Objects.equals(r0, r4)     // Catch: java.lang.Throwable -> L2c
            if (r0 != 0) goto L2e
            Bg.g r0 = r3.f77820a     // Catch: java.lang.Throwable -> L2c
            java.lang.String r1 = r3.f77821b     // Catch: java.lang.Throwable -> L2c
            java.lang.String r2 = "aqs."
            if (r1 == 0) goto L29
            java.lang.String r2 = r2.concat(r4)     // Catch: java.io.IOException -> L29 java.lang.Throwable -> L2c
            java.io.File r0 = r0.c(r1, r2)     // Catch: java.io.IOException -> L29 java.lang.Throwable -> L2c
            r0.createNewFile()     // Catch: java.io.IOException -> L29 java.lang.Throwable -> L2c
        L29:
            r3.f77822c = r4     // Catch: java.lang.Throwable -> L2c
            goto L2e
        L2c:
            r4 = move-exception
            goto L30
        L2e:
            monitor-exit(r3)
            return
        L30:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2c
            throw r4
    }

    public final java.lang.String d(java.lang.String r4) {
            r3 = this;
            vg.k r3 = r3.f77824b
            monitor-enter(r3)
            java.lang.String r0 = r3.f77821b     // Catch: java.lang.Throwable -> Lf
            boolean r0 = java.util.Objects.equals(r0, r4)     // Catch: java.lang.Throwable -> Lf
            if (r0 == 0) goto L11
            java.lang.String r4 = r3.f77822c     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r3)
            return r4
        Lf:
            r4 = move-exception
            goto L42
        L11:
            Bg.g r0 = r3.f77820a     // Catch: java.lang.Throwable -> Lf
            vg.i r1 = p443vg.C6356k.f77818d     // Catch: java.lang.Throwable -> Lf
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> Lf
            java.io.File r0 = r0.f1437d     // Catch: java.lang.Throwable -> Lf
            r2.<init>(r0, r4)     // Catch: java.lang.Throwable -> Lf
            r2.mkdirs()     // Catch: java.lang.Throwable -> Lf
            java.io.File[] r4 = r2.listFiles(r1)     // Catch: java.lang.Throwable -> Lf
            java.util.List r4 = Bg.g.f(r4)     // Catch: java.lang.Throwable -> Lf
            boolean r0 = r4.isEmpty()     // Catch: java.lang.Throwable -> Lf
            if (r0 == 0) goto L2f
            r4 = 0
            goto L40
        L2f:
            vg.j r0 = p443vg.C6356k.f77819e     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r4 = java.util.Collections.min(r4, r0)     // Catch: java.lang.Throwable -> Lf
            java.io.File r4 = (java.io.File) r4     // Catch: java.lang.Throwable -> Lf
            java.lang.String r4 = r4.getName()     // Catch: java.lang.Throwable -> Lf
            r0 = 4
            java.lang.String r4 = r4.substring(r0)     // Catch: java.lang.Throwable -> Lf
        L40:
            monitor-exit(r3)
            return r4
        L42:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lf
            throw r4
    }

    public final void e(java.lang.String r4) {
            r3 = this;
            vg.k r3 = r3.f77824b
            monitor-enter(r3)
            java.lang.String r0 = r3.f77821b     // Catch: java.lang.Throwable -> L23
            boolean r0 = java.util.Objects.equals(r0, r4)     // Catch: java.lang.Throwable -> L23
            if (r0 != 0) goto L25
            Bg.g r0 = r3.f77820a     // Catch: java.lang.Throwable -> L23
            java.lang.String r1 = r3.f77822c     // Catch: java.lang.Throwable -> L23
            java.lang.String r2 = "aqs."
            if (r4 == 0) goto L20
            if (r1 == 0) goto L20
            java.lang.String r1 = r2.concat(r1)     // Catch: java.io.IOException -> L20 java.lang.Throwable -> L23
            java.io.File r0 = r0.c(r4, r1)     // Catch: java.io.IOException -> L20 java.lang.Throwable -> L23
            r0.createNewFile()     // Catch: java.io.IOException -> L20 java.lang.Throwable -> L23
        L20:
            r3.f77821b = r4     // Catch: java.lang.Throwable -> L23
            goto L25
        L23:
            r4 = move-exception
            goto L27
        L25:
            monitor-exit(r3)
            return
        L27:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L23
            throw r4
    }
}
