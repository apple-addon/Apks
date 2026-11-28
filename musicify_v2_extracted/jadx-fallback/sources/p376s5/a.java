package p376s5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile p376s5.a f75227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.Object f75228e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap f75229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashSet f75230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.Context f75231c;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            p376s5.a.f75228e = r0
            return
    }

    public a(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            android.content.Context r1 = r1.getApplicationContext()
            r0.f75231c = r1
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            r0.f75230b = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f75229a = r1
            return
    }

    public static p376s5.a c(android.content.Context r2) {
            s5.a r0 = p376s5.a.f75227d
            if (r0 != 0) goto L19
            java.lang.Object r0 = p376s5.a.f75228e
            monitor-enter(r0)
            s5.a r1 = p376s5.a.f75227d     // Catch: java.lang.Throwable -> L13
            if (r1 != 0) goto L15
            s5.a r1 = new s5.a     // Catch: java.lang.Throwable -> L13
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L13
            p376s5.a.f75227d = r1     // Catch: java.lang.Throwable -> L13
            goto L15
        L13:
            r2 = move-exception
            goto L17
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            goto L19
        L17:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r2
        L19:
            s5.a r2 = p376s5.a.f75227d
            return r2
    }

    public final void a(android.os.Bundle r7) {
            r6 = this;
            android.content.Context r0 = r6.f75231c
            r1 = 2132017595(0x7f1401bb, float:1.9673473E38)
            java.lang.String r0 = r0.getString(r1)
            if (r7 == 0) goto L5c
            java.util.HashSet r1 = new java.util.HashSet     // Catch: java.lang.ClassNotFoundException -> L55
            r1.<init>()     // Catch: java.lang.ClassNotFoundException -> L55
            java.util.Set r2 = r7.keySet()     // Catch: java.lang.ClassNotFoundException -> L55
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.ClassNotFoundException -> L55
        L18:
            boolean r3 = r2.hasNext()     // Catch: java.lang.ClassNotFoundException -> L55
            java.util.HashSet r4 = r6.f75230b
            if (r3 == 0) goto L41
            java.lang.Object r3 = r2.next()     // Catch: java.lang.ClassNotFoundException -> L55
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.ClassNotFoundException -> L55
            r5 = 0
            java.lang.String r5 = r7.getString(r3, r5)     // Catch: java.lang.ClassNotFoundException -> L55
            boolean r5 = r0.equals(r5)     // Catch: java.lang.ClassNotFoundException -> L55
            if (r5 == 0) goto L18
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.ClassNotFoundException -> L55
            java.lang.Class<s5.b> r5 = p376s5.b.class
            boolean r5 = r5.isAssignableFrom(r3)     // Catch: java.lang.ClassNotFoundException -> L55
            if (r5 == 0) goto L18
            r4.add(r3)     // Catch: java.lang.ClassNotFoundException -> L55
            goto L18
        L41:
            java.util.Iterator r7 = r4.iterator()     // Catch: java.lang.ClassNotFoundException -> L55
        L45:
            boolean r0 = r7.hasNext()     // Catch: java.lang.ClassNotFoundException -> L55
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r7.next()     // Catch: java.lang.ClassNotFoundException -> L55
            java.lang.Class r0 = (java.lang.Class) r0     // Catch: java.lang.ClassNotFoundException -> L55
            r6.b(r0, r1)     // Catch: java.lang.ClassNotFoundException -> L55
            goto L45
        L55:
            r6 = move-exception
            s5.c r7 = new s5.c
            r7.<init>(r6)
            throw r7
        L5c:
            return
    }

    public final java.lang.Object b(java.lang.Class r6, java.util.HashSet r7) {
            r5 = this;
            java.lang.String r0 = "Cannot initialize "
            boolean r1 = android.os.Trace.isEnabled()
            if (r1 == 0) goto Lf
            java.lang.String r1 = r6.getSimpleName()     // Catch: java.lang.Throwable -> L8a
            p415u5.a.b(r1)     // Catch: java.lang.Throwable -> L8a
        Lf:
            boolean r1 = r7.contains(r6)     // Catch: java.lang.Throwable -> L8a
            if (r1 != 0) goto L6f
            java.util.HashMap r0 = r5.f75229a
            boolean r1 = r0.containsKey(r6)     // Catch: java.lang.Throwable -> L8a
            if (r1 != 0) goto L67
            r7.add(r6)     // Catch: java.lang.Throwable -> L8a
            r1 = 0
            java.lang.Class[] r2 = new java.lang.Class[r1]     // Catch: java.lang.Throwable -> L60
            java.lang.reflect.Constructor r2 = r6.getDeclaredConstructor(r2)     // Catch: java.lang.Throwable -> L60
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L60
            java.lang.Object r1 = r2.newInstance(r1)     // Catch: java.lang.Throwable -> L60
            s5.b r1 = (p376s5.b) r1     // Catch: java.lang.Throwable -> L60
            java.util.List r2 = r1.a()     // Catch: java.lang.Throwable -> L60
            boolean r3 = r2.isEmpty()     // Catch: java.lang.Throwable -> L60
            if (r3 != 0) goto L53
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L60
        L3d:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L53
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L60
            java.lang.Class r3 = (java.lang.Class) r3     // Catch: java.lang.Throwable -> L60
            boolean r4 = r0.containsKey(r3)     // Catch: java.lang.Throwable -> L60
            if (r4 != 0) goto L3d
            r5.b(r3, r7)     // Catch: java.lang.Throwable -> L60
            goto L3d
        L53:
            android.content.Context r5 = r5.f75231c     // Catch: java.lang.Throwable -> L60
            java.lang.Object r5 = r1.b(r5)     // Catch: java.lang.Throwable -> L60
            r7.remove(r6)     // Catch: java.lang.Throwable -> L60
            r0.put(r6, r5)     // Catch: java.lang.Throwable -> L60
            goto L6b
        L60:
            r5 = move-exception
            s5.c r6 = new s5.c     // Catch: java.lang.Throwable -> L8a
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L8a
            throw r6     // Catch: java.lang.Throwable -> L8a
        L67:
            java.lang.Object r5 = r0.get(r6)     // Catch: java.lang.Throwable -> L8a
        L6b:
            android.os.Trace.endSection()
            return r5
        L6f:
            java.lang.String r5 = r6.getName()     // Catch: java.lang.Throwable -> L8a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8a
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L8a
            r6.append(r5)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r5 = ". Cycle detected."
            r6.append(r5)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r5 = r6.toString()     // Catch: java.lang.Throwable -> L8a
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L8a
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L8a
            throw r6     // Catch: java.lang.Throwable -> L8a
        L8a:
            r5 = move-exception
            android.os.Trace.endSection()
            throw r5
    }
}
