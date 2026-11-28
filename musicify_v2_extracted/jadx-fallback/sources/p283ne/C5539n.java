package p283ne;

/* JADX INFO: renamed from: ne.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5539n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static p283ne.C5539n f66034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p283ne.C5540o f66035c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p283ne.C5540o f66036a;

    static {
            ne.o r0 = new ne.o
            r2 = 0
            r3 = 0
            r1 = 0
            r4 = 0
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            p283ne.C5539n.f66035c = r0
            return
    }

    public static synchronized p283ne.C5539n a() {
            java.lang.Class<ne.n> r0 = p283ne.C5539n.class
            monitor-enter(r0)
            ne.n r1 = p283ne.C5539n.f66034b     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            ne.n r1 = new ne.n     // Catch: java.lang.Throwable -> Lf
            r1.<init>()     // Catch: java.lang.Throwable -> Lf
            p283ne.C5539n.f66034b = r1     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r1 = move-exception
            goto L15
        L11:
            ne.n r1 = p283ne.C5539n.f66034b     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)
            return r1
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r1
    }
}
