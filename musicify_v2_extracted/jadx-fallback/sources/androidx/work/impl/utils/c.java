package androidx.work.impl.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final void a(N5.Z r6, java.lang.String r7) {
            androidx.work.impl.WorkDatabase r0 = r6.f13011c
            java.lang.String r1 = "getWorkDatabase(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            U5.A r1 = r0.g()
            U5.b r0 = r0.b()
            java.lang.String[] r2 = new java.lang.String[]{r7}
            java.util.ArrayList r2 = p042bi.o.v(r2)
        L17:
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L3c
            java.lang.Object r3 = p042bi.s.M(r2)
            java.lang.String r3 = (java.lang.String) r3
            M5.C$b r4 = r1.h(r3)
            M5.C$b r5 = M5.C.b.SUCCEEDED
            if (r4 == r5) goto L32
            M5.C$b r5 = M5.C.b.FAILED
            if (r4 == r5) goto L32
            r1.j(r3)
        L32:
            java.util.List r3 = r0.a(r3)
            java.util.Collection r3 = (java.util.Collection) r3
            r2.addAll(r3)
            goto L17
        L3c:
            N5.p r0 = r6.f13014f
            java.lang.String r1 = "getProcessor(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r1 = r0.f13109k
            monitor-enter(r1)
            M5.r r2 = M5.r.a()     // Catch: java.lang.Throwable -> L72
            r2.getClass()     // Catch: java.lang.Throwable -> L72
            java.util.HashSet r2 = r0.f13107i     // Catch: java.lang.Throwable -> L72
            r2.add(r7)     // Catch: java.lang.Throwable -> L72
            N5.j0 r0 = r0.b(r7)     // Catch: java.lang.Throwable -> L72
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L72
            r1 = 1
            N5.C1665p.d(r0, r1)
            java.util.List<N5.r> r6 = r6.f13013e
            java.util.Iterator r6 = r6.iterator()
        L61:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L71
            java.lang.Object r0 = r6.next()
            N5.r r0 = (N5.r) r0
            r0.a(r7)
            goto L61
        L71:
            return
        L72:
            r6 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L72
            throw r6
    }
}
