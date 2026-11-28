package p248lh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.HashMap f64521b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap f64522a;

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            p248lh.k.f64521b = r0
            return
    }

    public k() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.f64522a = r0
            return
    }

    public final java.util.List<p248lh.j> a(java.lang.Class<?> r17) {
            r16 = this;
            r0 = r16
            r1 = 1
            java.lang.String r2 = r17.getName()
            java.util.HashMap r3 = p248lh.k.f64521b
            monitor-enter(r3)
            java.lang.Object r4 = r3.get(r2)     // Catch: java.lang.Throwable -> L123
            java.util.List r4 = (java.util.List) r4     // Catch: java.lang.Throwable -> L123
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L123
            if (r4 == 0) goto L14
            return r4
        L14:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.HashSet r4 = new java.util.HashSet
            r4.<init>()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r6 = r17
        L25:
            if (r6 == 0) goto Lf7
            java.lang.String r7 = r6.getName()
            java.lang.String r8 = "java."
            boolean r8 = r7.startsWith(r8)
            if (r8 != 0) goto Lf7
            java.lang.String r8 = "javax."
            boolean r8 = r7.startsWith(r8)
            if (r8 != 0) goto Lf7
            java.lang.String r8 = "android."
            boolean r7 = r7.startsWith(r8)
            if (r7 == 0) goto L45
            goto Lf7
        L45:
            java.lang.reflect.Method[] r7 = r6.getDeclaredMethods()
            int r8 = r7.length
            r9 = 0
            r10 = r9
        L4c:
            if (r10 >= r8) goto Lf1
            r11 = r7[r10]
            java.lang.String r12 = r11.getName()
            java.lang.String r13 = "onEvent"
            boolean r13 = r12.startsWith(r13)
            if (r13 == 0) goto Lee
            int r13 = r11.getModifiers()
            r14 = r13 & 1
            if (r14 == 0) goto Le1
            r13 = r13 & 5192(0x1448, float:7.276E-42)
            if (r13 != 0) goto Le1
            java.lang.Class[] r13 = r11.getParameterTypes()
            int r14 = r13.length
            if (r14 != r1) goto Lee
            r14 = 7
            java.lang.String r14 = r12.substring(r14)
            int r15 = r14.length()
            if (r15 != 0) goto L7d
            lh.m r14 = p248lh.m.PostThread
            goto L9d
        L7d:
            java.lang.String r15 = "MainThread"
            boolean r15 = r14.equals(r15)
            if (r15 == 0) goto L88
            lh.m r14 = p248lh.m.MainThread
            goto L9d
        L88:
            java.lang.String r15 = "BackgroundThread"
            boolean r15 = r14.equals(r15)
            if (r15 == 0) goto L93
            lh.m r14 = p248lh.m.BackgroundThread
            goto L9d
        L93:
            java.lang.String r15 = "Async"
            boolean r14 = r14.equals(r15)
            if (r14 == 0) goto Lc4
            lh.m r14 = p248lh.m.Async
        L9d:
            r13 = r13[r9]
            r5.setLength(r9)
            r5.append(r12)
            r12 = 62
            r5.append(r12)
            java.lang.String r12 = r13.getName()
            r5.append(r12)
            java.lang.String r12 = r5.toString()
            boolean r12 = r4.add(r12)
            if (r12 == 0) goto Lee
            lh.j r12 = new lh.j
            r12.<init>(r11, r14, r13)
            r3.add(r12)
            goto Lee
        Lc4:
            java.util.concurrent.ConcurrentHashMap r12 = r0.f64522a
            boolean r12 = r12.containsKey(r6)
            if (r12 == 0) goto Lcd
            goto Lee
        Lcd:
            lh.d r0 = new lh.d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Illegal onEvent method, check for typos: "
            r1.<init>(r2)
            r1.append(r11)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Le1:
            java.util.concurrent.ConcurrentHashMap r11 = r0.f64522a
            boolean r11 = r11.containsKey(r6)
            if (r11 != 0) goto Lee
            lh.b r11 = p248lh.b.f64481o
            r6.toString()
        Lee:
            int r10 = r10 + r1
            goto L4c
        Lf1:
            java.lang.Class r6 = r6.getSuperclass()
            goto L25
        Lf7:
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L108
            java.util.HashMap r1 = p248lh.k.f64521b
            monitor-enter(r1)
            r1.put(r2, r3)     // Catch: java.lang.Throwable -> L105
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L105
            return r3
        L105:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L105
            throw r0
        L108:
            lh.d r0 = new lh.d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Subscriber "
            r1.<init>(r2)
            r2 = r17
            r1.append(r2)
            java.lang.String r2 = " has no public methods called onEvent"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L123:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L123
            throw r0
    }
}
