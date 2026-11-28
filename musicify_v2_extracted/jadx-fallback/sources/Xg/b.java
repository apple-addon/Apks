package Xg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Xg.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f26386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Xg.c f26387b;

    public b(java.util.Set<Xg.d> r1, Xg.c r2) {
            r0 = this;
            r0.<init>()
            java.lang.String r1 = a(r1)
            r0.f26386a = r1
            r0.f26387b = r2
            return
    }

    public static java.lang.String a(java.util.Set<Xg.d> r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
        L9:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L34
            java.lang.Object r1 = r3.next()
            Xg.d r1 = (Xg.d) r1
            java.lang.String r2 = r1.a()
            r0.append(r2)
            r2 = 47
            r0.append(r2)
            java.lang.String r1 = r1.b()
            r0.append(r1)
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L9
            r1 = 32
            r0.append(r1)
            goto L9
        L34:
            java.lang.String r3 = r0.toString()
            return r3
    }

    @Override // Xg.g
    public final java.lang.String getUserAgent() {
            r3 = this;
            Xg.c r0 = r3.f26387b
            java.util.HashSet r1 = r0.f26389a
            monitor-enter(r1)
            java.util.HashSet r2 = r0.f26389a     // Catch: java.lang.Throwable -> L3b
            java.util.Set r2 = java.util.Collections.unmodifiableSet(r2)     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3b
            boolean r1 = r2.isEmpty()
            java.lang.String r3 = r3.f26386a
            if (r1 == 0) goto L15
            return r3
        L15:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            r3 = 32
            r1.append(r3)
            java.util.HashSet r3 = r0.f26389a
            monitor-enter(r3)
            java.util.HashSet r0 = r0.f26389a     // Catch: java.lang.Throwable -> L38
            java.util.Set r0 = java.util.Collections.unmodifiableSet(r0)     // Catch: java.lang.Throwable -> L38
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L38
            java.lang.String r3 = a(r0)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
        L38:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L38
            throw r0
        L3b:
            r3 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3b
            throw r3
    }
}
