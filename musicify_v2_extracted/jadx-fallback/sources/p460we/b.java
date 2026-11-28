package p460we;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static java.lang.ClassLoader f82324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static java.lang.Thread f82325b;

    public static synchronized java.lang.ClassLoader a() {
            java.lang.Class<we.b> r0 = p460we.b.class
            monitor-enter(r0)
            java.lang.ClassLoader r1 = p460we.b.f82324a     // Catch: java.lang.Throwable -> La0
            if (r1 != 0) goto Lc8
            java.lang.Thread r1 = p460we.b.f82325b     // Catch: java.lang.Throwable -> La0
            r2 = 0
            if (r1 != 0) goto La4
            android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> La0
            java.lang.Thread r1 = r1.getThread()     // Catch: java.lang.Throwable -> La0
            java.lang.ThreadGroup r1 = r1.getThreadGroup()     // Catch: java.lang.Throwable -> La0
            if (r1 != 0) goto L1d
            r1 = r2
            goto L9b
        L1d:
            java.lang.Class<java.lang.Void> r3 = java.lang.Void.class
            monitor-enter(r3)     // Catch: java.lang.Throwable -> La0
            int r4 = r1.activeGroupCount()     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            java.lang.ThreadGroup[] r5 = new java.lang.ThreadGroup[r4]     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            r1.enumerate(r5)     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            r6 = 0
            r7 = r6
        L2b:
            if (r7 >= r4) goto L44
            r8 = r5[r7]     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            java.lang.String r9 = "dynamiteLoader"
            java.lang.String r10 = r8.getName()     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            boolean r9 = r9.equals(r10)     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            if (r9 == 0) goto L3c
            goto L45
        L3c:
            int r7 = r7 + 1
            goto L2b
        L3f:
            r1 = move-exception
            goto La2
        L42:
            r1 = move-exception
            goto L84
        L44:
            r8 = r2
        L45:
            if (r8 != 0) goto L4e
            java.lang.ThreadGroup r8 = new java.lang.ThreadGroup     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            java.lang.String r4 = "dynamiteLoader"
            r8.<init>(r1, r4)     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
        L4e:
            int r1 = r8.activeCount()     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            java.lang.Thread[] r4 = new java.lang.Thread[r1]     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            r8.enumerate(r4)     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
        L57:
            if (r6 >= r1) goto L6b
            r5 = r4[r6]     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            java.lang.String r7 = "GmsDynamite"
            java.lang.String r9 = r5.getName()     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            boolean r7 = r7.equals(r9)     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L42
            if (r7 == 0) goto L68
            goto L6c
        L68:
            int r6 = r6 + 1
            goto L57
        L6b:
            r5 = r2
        L6c:
            if (r5 != 0) goto L99
            we.a r1 = new we.a     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L82
            java.lang.String r4 = "GmsDynamite"
            r1.<init>(r8, r4)     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L82
            r1.setContextClassLoader(r2)     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L7d
            r1.start()     // Catch: java.lang.Throwable -> L3f java.lang.SecurityException -> L7d
            r5 = r1
            goto L99
        L7d:
            r4 = move-exception
            r5 = r1
            goto L86
        L80:
            r4 = r1
            goto L86
        L82:
            r1 = move-exception
            goto L80
        L84:
            r4 = r1
            r5 = r2
        L86:
            java.lang.String r1 = r4.getMessage()     // Catch: java.lang.Throwable -> L3f
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> L3f
            int r1 = r1.length()     // Catch: java.lang.Throwable -> L3f
            int r1 = r1 + 39
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3f
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L3f
        L99:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3f
            r1 = r5
        L9b:
            p460we.b.f82325b = r1     // Catch: java.lang.Throwable -> La0
            if (r1 != 0) goto La4
            goto Lc3
        La0:
            r1 = move-exception
            goto Lcc
        La2:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3f
            throw r1     // Catch: java.lang.Throwable -> La0
        La4:
            monitor-enter(r1)     // Catch: java.lang.Throwable -> La0
            java.lang.Thread r3 = p460we.b.f82325b     // Catch: java.lang.Throwable -> Lac java.lang.SecurityException -> Lae
            java.lang.ClassLoader r2 = r3.getContextClassLoader()     // Catch: java.lang.Throwable -> Lac java.lang.SecurityException -> Lae
            goto Lc2
        Lac:
            r2 = move-exception
            goto Lc6
        Lae:
            r3 = move-exception
            java.lang.String r3 = r3.getMessage()     // Catch: java.lang.Throwable -> Lac
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch: java.lang.Throwable -> Lac
            int r3 = r3.length()     // Catch: java.lang.Throwable -> Lac
            int r3 = r3 + 41
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lac
            r4.<init>(r3)     // Catch: java.lang.Throwable -> Lac
        Lc2:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lac
        Lc3:
            p460we.b.f82324a = r2     // Catch: java.lang.Throwable -> La0
            goto Lc8
        Lc6:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lac
            throw r2     // Catch: java.lang.Throwable -> La0
        Lc8:
            java.lang.ClassLoader r1 = p460we.b.f82324a     // Catch: java.lang.Throwable -> La0
            monitor-exit(r0)
            return r1
        Lcc:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La0
            throw r1
    }
}
