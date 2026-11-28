package p248lh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.reflect.Method f64517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p248lh.m f64518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Class<?> f64519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f64520d;

    public j(java.lang.reflect.Method r1, p248lh.m r2, java.lang.Class<?> r3) {
            r0 = this;
            r0.<init>()
            r0.f64517a = r1
            r0.f64518b = r2
            r0.f64519c = r3
            return
    }

    public final synchronized void a() {
            r2 = this;
            monitor-enter(r2)
            java.lang.String r0 = r2.f64520d     // Catch: java.lang.Throwable -> L3c
            if (r0 != 0) goto L3e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3c
            r1 = 64
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L3c
            java.lang.reflect.Method r1 = r2.f64517a     // Catch: java.lang.Throwable -> L3c
            java.lang.Class r1 = r1.getDeclaringClass()     // Catch: java.lang.Throwable -> L3c
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L3c
            r0.append(r1)     // Catch: java.lang.Throwable -> L3c
            r1 = 35
            r0.append(r1)     // Catch: java.lang.Throwable -> L3c
            java.lang.reflect.Method r1 = r2.f64517a     // Catch: java.lang.Throwable -> L3c
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L3c
            r0.append(r1)     // Catch: java.lang.Throwable -> L3c
            r1 = 40
            r0.append(r1)     // Catch: java.lang.Throwable -> L3c
            java.lang.Class<?> r1 = r2.f64519c     // Catch: java.lang.Throwable -> L3c
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L3c
            r0.append(r1)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L3c
            r2.f64520d = r0     // Catch: java.lang.Throwable -> L3c
            goto L3e
        L3c:
            r0 = move-exception
            goto L40
        L3e:
            monitor-exit(r2)
            return
        L40:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            throw r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p248lh.j
            if (r0 == 0) goto L15
            r1.a()
            lh.j r2 = (p248lh.j) r2
            r2.a()
            java.lang.String r1 = r1.f64520d
            java.lang.String r2 = r2.f64520d
            boolean r1 = r1.equals(r2)
            return r1
        L15:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.reflect.Method r0 = r0.f64517a
            int r0 = r0.hashCode()
            return r0
    }
}
