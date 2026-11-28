package p103ed;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class i<T, Y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashMap f57233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f57234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f57235c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<Y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Y f57236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f57237b;

        public a(Y r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f57236a = r1
                r0.f57237b = r2
                return
        }
    }

    public i(long r5) {
            r4 = this;
            r4.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r1 = 1
            r2 = 100
            r3 = 1061158912(0x3f400000, float:0.75)
            r0.<init>(r2, r3, r1)
            r4.f57233a = r0
            r4.f57234b = r5
            return
    }

    public final synchronized Y a(T r2) {
            r1 = this;
            monitor-enter(r1)
            java.util.LinkedHashMap r0 = r1.f57233a     // Catch: java.lang.Throwable -> Le
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> Le
            ed.i$a r2 = (ed.i.a) r2     // Catch: java.lang.Throwable -> Le
            if (r2 == 0) goto L10
            Y r2 = r2.f57236a     // Catch: java.lang.Throwable -> Le
            goto L11
        Le:
            r2 = move-exception
            goto L13
        L10:
            r2 = 0
        L11:
            monitor-exit(r1)
            return r2
        L13:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Le
            throw r2
    }

    public int b(Y r1) {
            r0 = this;
            r0 = 1
            return r0
    }

    public void c(T r1, Y r2) {
            r0 = this;
            return
    }

    public final synchronized Y d(T r8, Y r9) {
            r7 = this;
            monitor-enter(r7)
            int r0 = r7.b(r9)     // Catch: java.lang.Throwable -> L12
            long r1 = (long) r0     // Catch: java.lang.Throwable -> L12
            long r3 = r7.f57234b     // Catch: java.lang.Throwable -> L12
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r4 = 0
            if (r3 < 0) goto L14
            r7.c(r8, r9)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r7)
            return r4
        L12:
            r8 = move-exception
            goto L4e
        L14:
            if (r9 == 0) goto L1b
            long r5 = r7.f57235c     // Catch: java.lang.Throwable -> L12
            long r5 = r5 + r1
            r7.f57235c = r5     // Catch: java.lang.Throwable -> L12
        L1b:
            java.util.LinkedHashMap r1 = r7.f57233a     // Catch: java.lang.Throwable -> L12
            if (r9 != 0) goto L21
            r2 = r4
            goto L26
        L21:
            ed.i$a r2 = new ed.i$a     // Catch: java.lang.Throwable -> L12
            r2.<init>(r9, r0)     // Catch: java.lang.Throwable -> L12
        L26:
            java.lang.Object r0 = r1.put(r8, r2)     // Catch: java.lang.Throwable -> L12
            ed.i$a r0 = (ed.i.a) r0     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L43
            long r1 = r7.f57235c     // Catch: java.lang.Throwable -> L12
            int r3 = r0.f57237b     // Catch: java.lang.Throwable -> L12
            long r5 = (long) r3     // Catch: java.lang.Throwable -> L12
            long r1 = r1 - r5
            r7.f57235c = r1     // Catch: java.lang.Throwable -> L12
            Y r1 = r0.f57236a     // Catch: java.lang.Throwable -> L12
            boolean r9 = r1.equals(r9)     // Catch: java.lang.Throwable -> L12
            if (r9 != 0) goto L43
            Y r9 = r0.f57236a     // Catch: java.lang.Throwable -> L12
            r7.c(r8, r9)     // Catch: java.lang.Throwable -> L12
        L43:
            long r8 = r7.f57234b     // Catch: java.lang.Throwable -> L12
            r7.e(r8)     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L4c
            Y r4 = r0.f57236a     // Catch: java.lang.Throwable -> L12
        L4c:
            monitor-exit(r7)
            return r4
        L4e:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L12
            throw r8
    }

    public final synchronized void e(long r8) {
            r7 = this;
            monitor-enter(r7)
        L1:
            long r0 = r7.f57235c     // Catch: java.lang.Throwable -> L32
            int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r0 <= 0) goto L34
            java.util.LinkedHashMap r0 = r7.f57233a     // Catch: java.lang.Throwable -> L32
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L32
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L32
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L32
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L32
            java.lang.Object r2 = r1.getValue()     // Catch: java.lang.Throwable -> L32
            ed.i$a r2 = (ed.i.a) r2     // Catch: java.lang.Throwable -> L32
            long r3 = r7.f57235c     // Catch: java.lang.Throwable -> L32
            int r5 = r2.f57237b     // Catch: java.lang.Throwable -> L32
            long r5 = (long) r5     // Catch: java.lang.Throwable -> L32
            long r3 = r3 - r5
            r7.f57235c = r3     // Catch: java.lang.Throwable -> L32
            java.lang.Object r1 = r1.getKey()     // Catch: java.lang.Throwable -> L32
            r0.remove()     // Catch: java.lang.Throwable -> L32
            Y r0 = r2.f57236a     // Catch: java.lang.Throwable -> L32
            r7.c(r1, r0)     // Catch: java.lang.Throwable -> L32
            goto L1
        L32:
            r8 = move-exception
            goto L36
        L34:
            monitor-exit(r7)
            return
        L36:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L32
            throw r8
    }
}
