package J3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C implements C3.C1004w.a, J4.i4.c, Dh.g, Dh.e {
    public static int a(int r0, int r1, java.lang.String r2) {
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            return r2
    }

    public static int c(int r0, int r1, p507z1.X r2) {
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            return r2
    }

    public static java.lang.Object d(int r0, p506z0.C6994q r1, boolean r2) {
            r1.Y(r2)
            r1.P(r0)
            java.lang.Object r0 = r1.A()
            return r0
    }

    public static java.lang.String e(android.net.Uri r1, java.lang.String r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static java.lang.String f(com.apple.android.music.settings2.model.InternalDebugSettingsViewModel r0, int r1, java.lang.String r2) {
            android.app.Application r0 = r0.getApplication()
            android.content.Context r0 = r0.getApplicationContext()
            java.lang.String r0 = r0.getString(r1)
            kotlin.jvm.internal.l.f(r0, r2)
            return r0
    }

    @Override // Dh.e
    public void accept(java.lang.Object r13) {
            r12 = this;
            java.lang.Integer r13 = (java.lang.Integer) r13
            java.lang.Class<s8.k> r12 = p379s8.k.class
            monitor-enter(r12)
            java.lang.String r13 = "0"
            java.io.File r13 = p379s8.k.a(r13)     // Catch: java.lang.Throwable -> L57
            if (r13 == 0) goto L59
            java.io.File[] r0 = r13.listFiles()     // Catch: java.lang.Throwable -> L57
            if (r0 == 0) goto L59
            java.io.File[] r13 = r13.listFiles()     // Catch: java.lang.Throwable -> L57
            int r0 = r13.length     // Catch: java.lang.Throwable -> L57
            r1 = 0
            r2 = r1
        L1a:
            if (r2 >= r0) goto L59
            r3 = r13[r2]     // Catch: java.lang.Throwable -> L57
            java.lang.String r4 = r3.getName()     // Catch: java.lang.Throwable -> L57
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L57
            long r4 = r4.longValue()     // Catch: java.lang.Throwable -> L57
            java.io.File r4 = p179i7.a.d(r4)     // Catch: java.lang.Throwable -> L57
            java.io.File[] r5 = r3.listFiles()     // Catch: java.lang.Throwable -> L57
            if (r5 == 0) goto L54
            int r6 = r5.length     // Catch: java.lang.Throwable -> L57
            if (r6 == 0) goto L54
            int r6 = r5.length     // Catch: java.lang.Throwable -> L57
            r7 = 1
            r8 = r1
        L3a:
            if (r8 >= r6) goto L4f
            r9 = r5[r8]     // Catch: java.lang.Throwable -> L57
            java.io.File r10 = new java.io.File     // Catch: java.io.IOException -> L4c java.lang.Throwable -> L57
            java.lang.String r11 = r9.getName()     // Catch: java.io.IOException -> L4c java.lang.Throwable -> L57
            r10.<init>(r4, r11)     // Catch: java.io.IOException -> L4c java.lang.Throwable -> L57
            boolean r9 = p379s8.k.c(r9, r10)     // Catch: java.io.IOException -> L4c java.lang.Throwable -> L57
            r7 = r7 & r9
        L4c:
            int r8 = r8 + 1
            goto L3a
        L4f:
            if (r7 == 0) goto L54
            r3.delete()     // Catch: java.lang.Throwable -> L57
        L54:
            int r2 = r2 + 1
            goto L1a
        L57:
            r13 = move-exception
            goto L5b
        L59:
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L57
            return
        L5b:
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L57
            throw r13
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r2) {
            r1 = this;
            com.apple.android.music.model.UrlVariants r2 = (com.apple.android.music.model.UrlVariants) r2
            java.lang.String r1 = r2.getShortUrl()
            if (r1 == 0) goto Lf
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Lf
            return r1
        Lf:
            java.lang.String r1 = r2.getUrl()
            return r1
    }

    @Override // J4.i4.c
    public void b(J4.n4 r1, J4.C1452q2.e r2, java.util.List r3) {
            r0 = this;
            r1.c0(r3)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
