package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface F {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Z3.G f27975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Z3.G f27976b;

        public a(Z3.G r1, Z3.G r2) {
                r0 = this;
                r0.<init>()
                r0.f27975a = r1
                r0.f27976b = r2
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 == 0) goto L27
                java.lang.Class r2 = r5.getClass()
                java.lang.Class<Z3.F$a> r3 = Z3.F.a.class
                if (r3 == r2) goto L10
                goto L27
            L10:
                Z3.F$a r5 = (Z3.F.a) r5
                Z3.G r2 = r4.f27975a
                Z3.G r3 = r5.f27975a
                boolean r2 = r2.equals(r3)
                if (r2 == 0) goto L27
                Z3.G r4 = r4.f27976b
                Z3.G r5 = r5.f27976b
                boolean r4 = r4.equals(r5)
                if (r4 == 0) goto L27
                return r0
            L27:
                return r1
        }

        public final int hashCode() {
                r1 = this;
                Z3.G r0 = r1.f27975a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                Z3.G r1 = r1.f27976b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "["
                r0.<init>(r1)
                Z3.G r1 = r3.f27975a
                r0.append(r1)
                Z3.G r3 = r3.f27976b
                boolean r1 = r1.equals(r3)
                if (r1 == 0) goto L17
                java.lang.String r3 = ""
                goto L25
            L17:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = ", "
                r1.<init>(r2)
                r1.append(r3)
                java.lang.String r3 = r1.toString()
            L25:
                java.lang.String r1 = "]"
                java.lang.String r3 = J3.B.a(r0, r3, r1)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Z3.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f27977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Z3.F.a f27978b;

        public b(long r3) {
                r2 = this;
                r0 = 0
                r2.<init>(r3, r0)
                return
        }

        public b(long r3, long r5) {
                r2 = this;
                r2.<init>()
                r2.f27977a = r3
                Z3.F$a r3 = new Z3.F$a
                r0 = 0
                int r4 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r4 != 0) goto L10
                Z3.G r4 = Z3.G.f27979c
                goto L15
            L10:
                Z3.G r4 = new Z3.G
                r4.<init>(r0, r5)
            L15:
                r3.<init>(r4, r4)
                r2.f27978b = r3
                return
        }

        @Override // Z3.F
        public final long getDurationUs() {
                r2 = this;
                long r0 = r2.f27977a
                return r0
        }

        @Override // Z3.F
        public final Z3.F.a getSeekPoints(long r1) {
                r0 = this;
                Z3.F$a r0 = r0.f27978b
                return r0
        }

        @Override // Z3.F
        public final boolean isSeekable() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    default boolean a() {
            r0 = this;
            r0 = 0
            return r0
    }

    long getDurationUs();

    Z3.F.a getSeekPoints(long r1);

    boolean isSeekable();
}
