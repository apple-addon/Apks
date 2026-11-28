package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements java.lang.reflect.InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object[] f624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ak.G f625b;

    public F(Ak.G r1) {
            r0 = this;
            r0.<init>()
            r0.f625b = r1
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r0.f624a = r1
            return
    }

    @Override // java.lang.reflect.InvocationHandler
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.reflect.Method r4, java.lang.Object[] r5) throws java.lang.Throwable {
            r2 = this;
            java.lang.Class r0 = r4.getDeclaringClass()
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            if (r0 != r1) goto Ld
            java.lang.Object r2 = r4.invoke(r2, r5)
            return r2
        Ld:
            if (r5 == 0) goto L10
            goto L12
        L10:
            java.lang.Object[] r5 = r2.f624a
        L12:
            Ak.B r0 = Ak.A.f572a
            boolean r1 = r0.c(r4)
            if (r1 == 0) goto L1f
            java.lang.Object r2 = r0.b(r4, r3, r5)
            return r2
        L1f:
            Ak.G r2 = r2.f625b
        L21:
            java.util.concurrent.ConcurrentHashMap<java.lang.reflect.Method, java.lang.Object> r0 = r2.f626a
            java.lang.Object r0 = r0.get(r4)
            boolean r1 = r0 instanceof Ak.H
            if (r1 == 0) goto L2e
            Ak.H r0 = (Ak.H) r0
            goto L68
        L2e:
            if (r0 != 0) goto L56
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            monitor-enter(r1)
            java.util.concurrent.ConcurrentHashMap<java.lang.reflect.Method, java.lang.Object> r0 = r2.f626a     // Catch: java.lang.Throwable -> L49
            java.lang.Object r0 = r0.putIfAbsent(r4, r1)     // Catch: java.lang.Throwable -> L49
            if (r0 != 0) goto L52
            Ak.o r0 = Ak.H.b(r2, r4)     // Catch: java.lang.Throwable -> L4b
            java.util.concurrent.ConcurrentHashMap<java.lang.reflect.Method, java.lang.Object> r2 = r2.f626a     // Catch: java.lang.Throwable -> L49
            r2.put(r4, r0)     // Catch: java.lang.Throwable -> L49
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L49
            goto L68
        L49:
            r2 = move-exception
            goto L54
        L4b:
            r3 = move-exception
            java.util.concurrent.ConcurrentHashMap<java.lang.reflect.Method, java.lang.Object> r2 = r2.f626a     // Catch: java.lang.Throwable -> L49
            r2.remove(r4)     // Catch: java.lang.Throwable -> L49
            throw r3     // Catch: java.lang.Throwable -> L49
        L52:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L49
            goto L56
        L54:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L49
            throw r2
        L56:
            monitor-enter(r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.reflect.Method, java.lang.Object> r1 = r2.f626a     // Catch: java.lang.Throwable -> L61
            java.lang.Object r1 = r1.get(r4)     // Catch: java.lang.Throwable -> L61
            if (r1 != 0) goto L63
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L61
            goto L21
        L61:
            r2 = move-exception
            goto L6d
        L63:
            r2 = r1
            Ak.H r2 = (Ak.H) r2     // Catch: java.lang.Throwable -> L61
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L61
            r0 = r2
        L68:
            java.lang.Object r2 = r0.a(r5, r3)
            return r2
        L6d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L61
            throw r2
    }
}
