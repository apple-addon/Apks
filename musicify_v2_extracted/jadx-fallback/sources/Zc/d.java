package Zc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f28323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashMap f28324b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<T, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Class<T> f28325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Class<R> f28326b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Ic.k<T, R> f28327c;

        public a(java.lang.Class<T> r1, java.lang.Class<R> r2, Ic.k<T, R> r3) {
                r0 = this;
                r0.<init>()
                r0.f28325a = r1
                r0.f28326b = r2
                r0.f28327c = r3
                return
        }
    }

    public d() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f28323a = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f28324b = r0
            return
    }

    public final synchronized java.util.List<Zc.d.a<?, ?>> a(java.lang.String r3) {
            r2 = this;
            monitor-enter(r2)
            java.util.ArrayList r0 = r2.f28323a     // Catch: java.lang.Throwable -> Lf
            boolean r0 = r0.contains(r3)     // Catch: java.lang.Throwable -> Lf
            if (r0 != 0) goto L11
            java.util.ArrayList r0 = r2.f28323a     // Catch: java.lang.Throwable -> Lf
            r0.add(r3)     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r3 = move-exception
            goto L27
        L11:
            java.util.HashMap r0 = r2.f28324b     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> Lf
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> Lf
            if (r0 != 0) goto L25
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lf
            r0.<init>()     // Catch: java.lang.Throwable -> Lf
            java.util.HashMap r1 = r2.f28324b     // Catch: java.lang.Throwable -> Lf
            r1.put(r3, r0)     // Catch: java.lang.Throwable -> Lf
        L25:
            monitor-exit(r2)
            return r0
        L27:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r3
    }

    public final synchronized java.util.ArrayList b(java.lang.Class r6, java.lang.Class r7) {
            r5 = this;
            monitor-enter(r5)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L56
            r0.<init>()     // Catch: java.lang.Throwable -> L56
            java.util.ArrayList r1 = r5.f28323a     // Catch: java.lang.Throwable -> L56
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L56
        Lc:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L56
            if (r2 == 0) goto L58
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L56
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L56
            java.util.HashMap r3 = r5.f28324b     // Catch: java.lang.Throwable -> L56
            java.lang.Object r2 = r3.get(r2)     // Catch: java.lang.Throwable -> L56
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L56
            if (r2 != 0) goto L23
            goto Lc
        L23:
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L56
        L27:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L56
            if (r3 == 0) goto Lc
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L56
            Zc.d$a r3 = (Zc.d.a) r3     // Catch: java.lang.Throwable -> L56
            java.lang.Class<T> r4 = r3.f28325a     // Catch: java.lang.Throwable -> L56
            boolean r4 = r4.isAssignableFrom(r6)     // Catch: java.lang.Throwable -> L56
            if (r4 == 0) goto L45
            java.lang.Class<R> r4 = r3.f28326b     // Catch: java.lang.Throwable -> L56
            boolean r4 = r7.isAssignableFrom(r4)     // Catch: java.lang.Throwable -> L56
            if (r4 == 0) goto L45
            r4 = 1
            goto L46
        L45:
            r4 = 0
        L46:
            if (r4 == 0) goto L27
            java.lang.Class<R> r4 = r3.f28326b     // Catch: java.lang.Throwable -> L56
            boolean r4 = r0.contains(r4)     // Catch: java.lang.Throwable -> L56
            if (r4 != 0) goto L27
            java.lang.Class<R> r3 = r3.f28326b     // Catch: java.lang.Throwable -> L56
            r0.add(r3)     // Catch: java.lang.Throwable -> L56
            goto L27
        L56:
            r6 = move-exception
            goto L5a
        L58:
            monitor-exit(r5)
            return r0
        L5a:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L56
            throw r6
    }
}
