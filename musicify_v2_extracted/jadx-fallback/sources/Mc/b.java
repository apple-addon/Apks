package Mc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap f12415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Mc.b.C0118b f12416b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.concurrent.locks.ReentrantLock f12417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12418b;

        public a() {
                r1 = this;
                r1.<init>()
                java.util.concurrent.locks.ReentrantLock r0 = new java.util.concurrent.locks.ReentrantLock
                r0.<init>()
                r1.f12417a = r0
                return
        }
    }

    /* JADX INFO: renamed from: Mc.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0118b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayDeque f12419a;

        public C0118b() {
                r1 = this;
                r1.<init>()
                java.util.ArrayDeque r0 = new java.util.ArrayDeque
                r0.<init>()
                r1.f12419a = r0
                return
        }
    }

    public b() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f12415a = r0
            Mc.b$b r0 = new Mc.b$b
            r0.<init>()
            r1.f12416b = r0
            return
    }

    public final void a(java.lang.String r6) {
            r5 = this;
            java.lang.String r0 = "Removed the wrong lock, expected to remove: "
            java.lang.String r1 = "Cannot release a lock that is not held, safeKey: "
            monitor-enter(r5)
            java.util.HashMap r2 = r5.f12415a     // Catch: java.lang.Throwable -> L45
            java.lang.Object r2 = r2.get(r6)     // Catch: java.lang.Throwable -> L45
            java.lang.String r3 = "Argument must not be null"
            P0.o.h(r2, r3)     // Catch: java.lang.Throwable -> L45
            Mc.b$a r2 = (Mc.b.a) r2     // Catch: java.lang.Throwable -> L45
            int r3 = r2.f12418b     // Catch: java.lang.Throwable -> L45
            r4 = 1
            if (r3 < r4) goto L70
            int r3 = r3 - r4
            r2.f12418b = r3     // Catch: java.lang.Throwable -> L45
            if (r3 != 0) goto L69
            java.util.HashMap r1 = r5.f12415a     // Catch: java.lang.Throwable -> L45
            java.lang.Object r1 = r1.remove(r6)     // Catch: java.lang.Throwable -> L45
            Mc.b$a r1 = (Mc.b.a) r1     // Catch: java.lang.Throwable -> L45
            boolean r3 = r1.equals(r2)     // Catch: java.lang.Throwable -> L45
            if (r3 == 0) goto L47
            Mc.b$b r6 = r5.f12416b     // Catch: java.lang.Throwable -> L45
            java.util.ArrayDeque r0 = r6.f12419a     // Catch: java.lang.Throwable -> L45
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L45
            java.util.ArrayDeque r3 = r6.f12419a     // Catch: java.lang.Throwable -> L3f
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L3f
            r4 = 10
            if (r3 >= r4) goto L41
            java.util.ArrayDeque r6 = r6.f12419a     // Catch: java.lang.Throwable -> L3f
            r6.offer(r1)     // Catch: java.lang.Throwable -> L3f
            goto L41
        L3f:
            r6 = move-exception
            goto L43
        L41:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
            goto L69
        L43:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
            throw r6     // Catch: java.lang.Throwable -> L45
        L45:
            r6 = move-exception
            goto L8c
        L47:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L45
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L45
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L45
            r4.append(r2)     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = ", but actually removed: "
            r4.append(r0)     // Catch: java.lang.Throwable -> L45
            r4.append(r1)     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = ", safeKey: "
            r4.append(r0)     // Catch: java.lang.Throwable -> L45
            r4.append(r6)     // Catch: java.lang.Throwable -> L45
            java.lang.String r6 = r4.toString()     // Catch: java.lang.Throwable -> L45
            r3.<init>(r6)     // Catch: java.lang.Throwable -> L45
            throw r3     // Catch: java.lang.Throwable -> L45
        L69:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L45
            java.util.concurrent.locks.ReentrantLock r5 = r2.f12417a
            r5.unlock()
            return
        L70:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L45
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L45
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L45
            r3.append(r6)     // Catch: java.lang.Throwable -> L45
            java.lang.String r6 = ", interestedThreads: "
            r3.append(r6)     // Catch: java.lang.Throwable -> L45
            int r6 = r2.f12418b     // Catch: java.lang.Throwable -> L45
            r3.append(r6)     // Catch: java.lang.Throwable -> L45
            java.lang.String r6 = r3.toString()     // Catch: java.lang.Throwable -> L45
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L45
            throw r0     // Catch: java.lang.Throwable -> L45
        L8c:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L45
            throw r6
    }
}
