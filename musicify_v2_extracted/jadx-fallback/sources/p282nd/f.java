package p282nd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p282nd.f f65882b = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f65883a;

    static {
            nd.f r0 = new nd.f
            r0.<init>()
            p282nd.f.f65882b = r0
            return
    }

    public f() {
            r3 = this;
            r0 = 1061997773(0x3f4ccccd, float:0.8)
            r1 = 4
            r2 = 180(0xb4, float:2.52E-43)
            r3.<init>(r2, r0, r1)
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r3.f65883a = r0
            return
    }

    public final java.lang.String a(java.lang.String r4) {
            r3 = this;
            java.lang.Object r0 = r3.get(r4)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L9
            return r0
        L9:
            int r0 = r3.size()
            r1 = 180(0xb4, float:2.52E-43)
            if (r0 < r1) goto L24
            java.lang.Object r0 = r3.f65883a
            monitor-enter(r0)
            int r2 = r3.size()     // Catch: java.lang.Throwable -> L1e
            if (r2 < r1) goto L20
            r3.clear()     // Catch: java.lang.Throwable -> L1e
            goto L20
        L1e:
            r3 = move-exception
            goto L22
        L20:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1e
            goto L24
        L22:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1e
            throw r3
        L24:
            java.lang.String r4 = r4.intern()
            r3.put(r4, r4)
            return r4
    }
}
