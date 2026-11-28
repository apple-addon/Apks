package Wc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f24993a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<Z, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Class<Z> f24994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Class<R> f24995b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Wc.c<Z, R> f24996c;

        public a(java.lang.Class<Z> r1, java.lang.Class<R> r2, Wc.c<Z, R> r3) {
                r0 = this;
                r0.<init>()
                r0.f24994a = r1
                r0.f24995b = r2
                r0.f24996c = r3
                return
        }
    }

    public d() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f24993a = r0
            return
    }

    public final synchronized java.util.ArrayList a(java.lang.Class r5, java.lang.Class r6) {
            r4 = this;
            monitor-enter(r4)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L11
            r0.<init>()     // Catch: java.lang.Throwable -> L11
            boolean r1 = r6.isAssignableFrom(r5)     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto L13
            r0.add(r6)     // Catch: java.lang.Throwable -> L11
            monitor-exit(r4)
            return r0
        L11:
            r5 = move-exception
            goto L4a
        L13:
            java.util.ArrayList r1 = r4.f24993a     // Catch: java.lang.Throwable -> L11
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L11
        L19:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L11
            if (r2 == 0) goto L48
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L11
            Wc.d$a r2 = (Wc.d.a) r2     // Catch: java.lang.Throwable -> L11
            java.lang.Class<Z> r3 = r2.f24994a     // Catch: java.lang.Throwable -> L11
            boolean r3 = r3.isAssignableFrom(r5)     // Catch: java.lang.Throwable -> L11
            if (r3 == 0) goto L37
            java.lang.Class<R> r3 = r2.f24995b     // Catch: java.lang.Throwable -> L11
            boolean r3 = r6.isAssignableFrom(r3)     // Catch: java.lang.Throwable -> L11
            if (r3 == 0) goto L37
            r3 = 1
            goto L38
        L37:
            r3 = 0
        L38:
            if (r3 == 0) goto L19
            java.lang.Class<R> r3 = r2.f24995b     // Catch: java.lang.Throwable -> L11
            boolean r3 = r0.contains(r3)     // Catch: java.lang.Throwable -> L11
            if (r3 != 0) goto L19
            java.lang.Class<R> r2 = r2.f24995b     // Catch: java.lang.Throwable -> L11
            r0.add(r2)     // Catch: java.lang.Throwable -> L11
            goto L19
        L48:
            monitor-exit(r4)
            return r0
        L4a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            throw r5
    }
}
