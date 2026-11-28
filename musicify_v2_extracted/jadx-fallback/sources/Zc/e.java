package Zc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f28328a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Class<T> f28329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.l<T> f28330b;

        public a(java.lang.Class<T> r1, Ic.l<T> r2) {
                r0 = this;
                r0.<init>()
                r0.f28329a = r1
                r0.f28330b = r2
                return
        }
    }

    public e() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f28328a = r0
            return
    }

    public final synchronized <Z> Ic.l<Z> a(java.lang.Class<Z> r5) {
            r4 = this;
            monitor-enter(r4)
            java.util.ArrayList r0 = r4.f28328a     // Catch: java.lang.Throwable -> L1e
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L1e
            r1 = 0
        L8:
            if (r1 >= r0) goto L23
            java.util.ArrayList r2 = r4.f28328a     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L1e
            Zc.e$a r2 = (Zc.e.a) r2     // Catch: java.lang.Throwable -> L1e
            java.lang.Class<T> r3 = r2.f28329a     // Catch: java.lang.Throwable -> L1e
            boolean r3 = r3.isAssignableFrom(r5)     // Catch: java.lang.Throwable -> L1e
            if (r3 == 0) goto L20
            Ic.l<T> r5 = r2.f28330b     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r4)
            return r5
        L1e:
            r5 = move-exception
            goto L26
        L20:
            int r1 = r1 + 1
            goto L8
        L23:
            monitor-exit(r4)
            r4 = 0
            return r4
        L26:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1e
            throw r5
    }
}
