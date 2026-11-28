package p509z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.HashSet<java.lang.String> f87120a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static java.lang.String f87121b;

    static {
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            p509z3.x.f87120a = r0
            java.lang.String r0 = "media3.common"
            p509z3.x.f87121b = r0
            return
    }

    public static synchronized void a(java.lang.String r3) {
            java.lang.Class<z3.x> r0 = p509z3.x.class
            monitor-enter(r0)
            java.util.HashSet<java.lang.String> r1 = p509z3.x.f87120a     // Catch: java.lang.Throwable -> L24
            boolean r1 = r1.add(r3)     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L26
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L24
            r1.<init>()     // Catch: java.lang.Throwable -> L24
            java.lang.String r2 = p509z3.x.f87121b     // Catch: java.lang.Throwable -> L24
            r1.append(r2)     // Catch: java.lang.Throwable -> L24
            java.lang.String r2 = ", "
            r1.append(r2)     // Catch: java.lang.Throwable -> L24
            r1.append(r3)     // Catch: java.lang.Throwable -> L24
            java.lang.String r3 = r1.toString()     // Catch: java.lang.Throwable -> L24
            p509z3.x.f87121b = r3     // Catch: java.lang.Throwable -> L24
            goto L26
        L24:
            r3 = move-exception
            goto L28
        L26:
            monitor-exit(r0)
            return
        L28:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L24
            throw r3
    }
}
