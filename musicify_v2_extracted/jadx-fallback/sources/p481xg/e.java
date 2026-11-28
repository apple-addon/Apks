package p481xg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap f83861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f83862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f83863c;

    public e(int r2) {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f83861a = r0
            r0 = 64
            r1.f83862b = r0
            r1.f83863c = r2
            return
    }

    public static java.lang.String a(int r1, java.lang.String r2) {
            if (r2 == 0) goto L12
            java.lang.String r2 = r2.trim()
            int r0 = r2.length()
            if (r0 <= r1) goto L12
            r0 = 0
            java.lang.String r1 = r2.substring(r0, r1)
            return r1
        L12:
            return r2
    }

    public final synchronized boolean b(java.lang.String r5, java.lang.String r6) {
            r4 = this;
            monitor-enter(r4)
            if (r5 == 0) goto L4b
            int r0 = r4.f83863c     // Catch: java.lang.Throwable -> L1f
            java.lang.String r5 = a(r0, r5)     // Catch: java.lang.Throwable -> L1f
            java.util.HashMap r0 = r4.f83861a     // Catch: java.lang.Throwable -> L1f
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L1f
            int r1 = r4.f83862b     // Catch: java.lang.Throwable -> L1f
            r2 = 0
            if (r0 < r1) goto L21
            java.util.HashMap r0 = r4.f83861a     // Catch: java.lang.Throwable -> L1f
            boolean r0 = r0.containsKey(r5)     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto L1d
            goto L21
        L1d:
            monitor-exit(r4)
            return r2
        L1f:
            r5 = move-exception
            goto L53
        L21:
            int r0 = r4.f83863c     // Catch: java.lang.Throwable -> L1f
            java.lang.String r0 = a(r0, r6)     // Catch: java.lang.Throwable -> L1f
            java.util.HashMap r1 = r4.f83861a     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r1 = r1.get(r5)     // Catch: java.lang.Throwable -> L1f
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L1f
            r3 = 1
            if (r1 != 0) goto L38
            if (r0 != 0) goto L36
            r1 = r3
            goto L3c
        L36:
            r1 = r2
            goto L3c
        L38:
            boolean r1 = r1.equals(r0)     // Catch: java.lang.Throwable -> L1f
        L3c:
            if (r1 == 0) goto L40
            monitor-exit(r4)
            return r2
        L40:
            java.util.HashMap r1 = r4.f83861a     // Catch: java.lang.Throwable -> L1f
            if (r6 != 0) goto L46
            java.lang.String r0 = ""
        L46:
            r1.put(r5, r0)     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r4)
            return r3
        L4b:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L1f
            java.lang.String r6 = "Custom attribute key must not be null."
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L1f
            throw r5     // Catch: java.lang.Throwable -> L1f
        L53:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1f
            throw r5
    }

    public final synchronized void c(java.util.Map<java.lang.String, java.lang.String> r5) {
            r4 = this;
            monitor-enter(r4)
            java.util.Set r5 = r5.entrySet()     // Catch: java.lang.Throwable -> L36
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L36
        L9:
            boolean r0 = r5.hasNext()     // Catch: java.lang.Throwable -> L36
            if (r0 == 0) goto L57
            java.lang.Object r0 = r5.next()     // Catch: java.lang.Throwable -> L36
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L36
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L36
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L36
            if (r1 == 0) goto L4f
            int r2 = r4.f83863c     // Catch: java.lang.Throwable -> L36
            java.lang.String r1 = a(r2, r1)     // Catch: java.lang.Throwable -> L36
            java.util.HashMap r2 = r4.f83861a     // Catch: java.lang.Throwable -> L36
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L36
            int r3 = r4.f83862b     // Catch: java.lang.Throwable -> L36
            if (r2 < r3) goto L38
            java.util.HashMap r2 = r4.f83861a     // Catch: java.lang.Throwable -> L36
            boolean r2 = r2.containsKey(r1)     // Catch: java.lang.Throwable -> L36
            if (r2 == 0) goto L9
            goto L38
        L36:
            r5 = move-exception
            goto L59
        L38:
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L36
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L36
            java.util.HashMap r2 = r4.f83861a     // Catch: java.lang.Throwable -> L36
            if (r0 != 0) goto L45
            java.lang.String r0 = ""
            goto L4b
        L45:
            int r3 = r4.f83863c     // Catch: java.lang.Throwable -> L36
            java.lang.String r0 = a(r3, r0)     // Catch: java.lang.Throwable -> L36
        L4b:
            r2.put(r1, r0)     // Catch: java.lang.Throwable -> L36
            goto L9
        L4f:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L36
            java.lang.String r0 = "Custom attribute key must not be null."
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L36
            throw r5     // Catch: java.lang.Throwable -> L36
        L57:
            monitor-exit(r4)
            return
        L59:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L36
            throw r5
    }
}
