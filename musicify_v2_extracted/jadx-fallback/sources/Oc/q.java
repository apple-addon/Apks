package Oc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Oc.p f14968a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<A> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final java.util.ArrayDeque f14969d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14971b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public A f14972c;

        static {
                char[] r0 = p103ed.l.f57242a
                java.util.ArrayDeque r0 = new java.util.ArrayDeque
                r1 = 0
                r0.<init>(r1)
                Oc.q.a.f14969d = r0
                return
        }

        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        public static Oc.q.a a(int r2, int r3, java.lang.Object r4) {
                java.util.ArrayDeque r0 = Oc.q.a.f14969d
                monitor-enter(r0)
                java.lang.Object r1 = r0.poll()     // Catch: java.lang.Throwable -> L18
                Oc.q$a r1 = (Oc.q.a) r1     // Catch: java.lang.Throwable -> L18
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
                if (r1 != 0) goto L11
                Oc.q$a r1 = new Oc.q$a
                r1.<init>()
            L11:
                r1.f14972c = r4
                r1.f14971b = r2
                r1.f14970a = r3
                return r1
            L18:
                r2 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
                throw r2
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                boolean r0 = r4 instanceof Oc.q.a
                r1 = 0
                if (r0 == 0) goto L1f
                Oc.q$a r4 = (Oc.q.a) r4
                int r0 = r3.f14971b
                int r2 = r4.f14971b
                if (r0 != r2) goto L1f
                int r0 = r3.f14970a
                int r2 = r4.f14970a
                if (r0 != r2) goto L1f
                A r3 = r3.f14972c
                A r4 = r4.f14972c
                boolean r3 = r3.equals(r4)
                if (r3 == 0) goto L1f
                r3 = 1
                return r3
            L1f:
                return r1
        }

        public final int hashCode() {
                r2 = this;
                int r0 = r2.f14970a
                int r0 = r0 * 31
                int r1 = r2.f14971b
                int r0 = r0 + r1
                int r0 = r0 * 31
                A r2 = r2.f14972c
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                return r2
        }
    }

    public q() {
            r3 = this;
            r3.<init>()
            Oc.p r0 = new Oc.p
            r1 = 500(0x1f4, double:2.47E-321)
            r0.<init>(r1)
            r3.f14968a = r0
            return
    }
}
