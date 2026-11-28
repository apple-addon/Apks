package H4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f6121a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f6122b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f6124b;

        public a(int r1, long r2) {
                r0 = this;
                r0.<init>()
                r0.f6123a = r1
                r0.f6124b = r2
                return
        }

        public static H4.e.a a(Z3.C2802j r3, C3.K r4) throws java.io.IOException {
                byte[] r0 = r4.f1638a
                r1 = 0
                r2 = 8
                r3.peekFully(r0, r1, r2, r1)
                r4.N(r1)
                int r3 = r4.m()
                long r0 = r4.r()
                H4.e$a r4 = new H4.e$a
                r4.<init>(r3, r0)
                return r4
        }
    }

    static {
            r0 = 14
            byte[] r1 = new byte[r0]
            r1 = {x0012: FILL_ARRAY_DATA , data: [0, 0, 0, 0, 16, 0, -128, 0, 0, -86, 0, 56, -101, 113} // fill-array
            H4.e.f6121a = r1
            byte[] r0 = new byte[r0]
            r0 = {x001e: FILL_ARRAY_DATA , data: [0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0} // fill-array
            H4.e.f6122b = r0
            return
    }

    public static boolean a(Z3.C2802j r4) throws java.io.IOException {
            C3.K r0 = new C3.K
            r1 = 8
            r0.<init>(r1)
            H4.e$a r1 = H4.e.a.a(r4, r0)
            r2 = 1380533830(0x52494646, float:2.1611685E11)
            r3 = 0
            int r1 = r1.f6123a
            if (r1 == r2) goto L19
            r2 = 1380333108(0x52463634, float:2.1282823E11)
            if (r1 == r2) goto L19
            return r3
        L19:
            byte[] r1 = r0.f1638a
            r2 = 4
            r4.peekFully(r1, r3, r2, r3)
            r0.N(r3)
            int r4 = r0.m()
            r0 = 1463899717(0x57415645, float:2.1257627E14)
            if (r4 == r0) goto L3d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported form type: "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            C3.C1005x.d(r4)
            return r3
        L3d:
            r4 = 1
            return r4
    }

    public static H4.e.a b(int r10, Z3.C2802j r11, C3.K r12) throws java.io.IOException {
            H4.e$a r0 = H4.e.a.a(r11, r12)
        L4:
            int r1 = r0.f6123a
            if (r1 == r10) goto L43
            java.lang.String r2 = "Ignoring unknown WAV chunk: "
            A3.f.f(r1, r2)
            r2 = 8
            long r4 = r0.f6124b
            long r2 = r2 + r4
            r6 = 2
            long r6 = r4 % r6
            r8 = 0
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 == 0) goto L1f
            r2 = 9
            long r2 = r2 + r4
        L1f:
            r4 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L30
            int r0 = (int) r2
            r1 = 0
            r11.h(r0, r1)
            H4.e$a r0 = H4.e.a.a(r11, r12)
            goto L4
        L30:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Chunk is too large (~2GB+) to skip; id: "
            r10.<init>(r11)
            r10.append(r1)
            java.lang.String r10 = r10.toString()
            z3.B r10 = p509z3.B.c(r10)
            throw r10
        L43:
            return r0
    }
}
