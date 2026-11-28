package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface M {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f27996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f27997c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f27998d;

        public a(int r1, byte[] r2, int r3, int r4) {
                r0 = this;
                r0.<init>()
                r0.f27995a = r1
                r0.f27996b = r2
                r0.f27997c = r3
                r0.f27998d = r4
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 == 0) goto L2f
                java.lang.Class r2 = r5.getClass()
                java.lang.Class<Z3.M$a> r3 = Z3.M.a.class
                if (r3 == r2) goto L10
                goto L2f
            L10:
                Z3.M$a r5 = (Z3.M.a) r5
                int r2 = r4.f27995a
                int r3 = r5.f27995a
                if (r2 != r3) goto L2f
                int r2 = r4.f27997c
                int r3 = r5.f27997c
                if (r2 != r3) goto L2f
                int r2 = r4.f27998d
                int r3 = r5.f27998d
                if (r2 != r3) goto L2f
                byte[] r4 = r4.f27996b
                byte[] r5 = r5.f27996b
                boolean r4 = java.util.Arrays.equals(r4, r5)
                if (r4 == 0) goto L2f
                return r0
            L2f:
                return r1
        }

        public final int hashCode() {
                r2 = this;
                int r0 = r2.f27995a
                int r0 = r0 * 31
                byte[] r1 = r2.f27996b
                int r1 = java.util.Arrays.hashCode(r1)
                int r1 = r1 + r0
                int r1 = r1 * 31
                int r0 = r2.f27997c
                int r1 = r1 + r0
                int r1 = r1 * 31
                int r2 = r2.f27998d
                int r1 = r1 + r2
                return r1
        }
    }

    default int a(p509z3.InterfaceC7050m r1, int r2, boolean r3) throws java.io.IOException {
            r0 = this;
            int r0 = r0.c(r1, r2, r3)
            return r0
    }

    default void b(int r2, C3.K r3) {
            r1 = this;
            r0 = 0
            r1.d(r3, r2, r0)
            return
    }

    int c(p509z3.InterfaceC7050m r1, int r2, boolean r3) throws java.io.IOException;

    void d(C3.K r1, int r2, int r3);

    void e(long r1, int r3, int r4, int r5, Z3.M.a r6);

    void f(p509z3.r r1);

    default void g(long r1) {
            r0 = this;
            return
    }
}
