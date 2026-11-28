package Rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements Rf.s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.Object f18289c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Rf.q f18290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile java.lang.Object f18291b;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            Rf.p.f18289c = r0
            return
    }

    public static Rf.p a(Rf.q r2) {
            boolean r0 = r2 instanceof Rf.p
            if (r0 == 0) goto L7
            Rf.p r2 = (Rf.p) r2
            return r2
        L7:
            Rf.p r0 = new Rf.p
            r0.<init>()
            java.lang.Object r1 = Rf.p.f18289c
            r0.f18291b = r1
            r0.f18290a = r2
            return r0
    }

    @Override // Rf.s
    public final java.lang.Object o() {
            r5 = this;
            java.lang.Object r0 = r5.f18291b
            java.lang.Object r1 = Rf.p.f18289c
            if (r0 != r1) goto L46
            java.lang.String r0 = "Scoped provider was invoked recursively returning different results: "
            monitor-enter(r5)
            java.lang.Object r2 = r5.f18291b     // Catch: java.lang.Throwable -> L39
            if (r2 != r1) goto L42
            Rf.q r2 = r5.f18290a     // Catch: java.lang.Throwable -> L39
            java.lang.Object r2 = r2.o()     // Catch: java.lang.Throwable -> L39
            java.lang.Object r3 = r5.f18291b     // Catch: java.lang.Throwable -> L39
            if (r3 == r1) goto L3b
            if (r3 != r2) goto L1a
            goto L3b
        L1a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L39
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L39
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L39
            r4.append(r3)     // Catch: java.lang.Throwable -> L39
            java.lang.String r0 = " & "
            r4.append(r0)     // Catch: java.lang.Throwable -> L39
            r4.append(r2)     // Catch: java.lang.Throwable -> L39
            java.lang.String r0 = ". This is likely due to a circular dependency."
            r4.append(r0)     // Catch: java.lang.Throwable -> L39
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L39
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L39
            throw r1     // Catch: java.lang.Throwable -> L39
        L39:
            r0 = move-exception
            goto L44
        L3b:
            r5.f18291b = r2     // Catch: java.lang.Throwable -> L39
            r0 = 0
            r5.f18290a = r0     // Catch: java.lang.Throwable -> L39
            monitor-exit(r5)
            return r2
        L42:
            monitor-exit(r5)
            return r2
        L44:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L39
            throw r0
        L46:
            return r0
    }
}
