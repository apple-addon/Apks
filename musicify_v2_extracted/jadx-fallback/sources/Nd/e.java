package Nd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@com.google.auto.value.AutoValue
public abstract class e {

    /* JADX INFO: compiled from: MusicApp */
    @com.google.auto.value.AutoValue
    public static abstract class a {
        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        public abstract long a();

        public abstract java.util.Set<Nd.e.b> b();

        public abstract long c();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<Nd.e.b> {
        private static final /* synthetic */ Nd.e.b[] $VALUES = null;
        public static final Nd.e.b DEVICE_CHARGING = null;
        public static final Nd.e.b DEVICE_IDLE = null;
        public static final Nd.e.b NETWORK_UNMETERED = null;

        static {
                Nd.e$b r0 = new Nd.e$b
                java.lang.String r1 = "NETWORK_UNMETERED"
                r2 = 0
                r0.<init>(r1, r2)
                Nd.e.b.NETWORK_UNMETERED = r0
                Nd.e$b r1 = new Nd.e$b
                java.lang.String r2 = "DEVICE_IDLE"
                r3 = 1
                r1.<init>(r2, r3)
                Nd.e.b.DEVICE_IDLE = r1
                Nd.e$b r2 = new Nd.e$b
                java.lang.String r3 = "DEVICE_CHARGING"
                r4 = 2
                r2.<init>(r3, r4)
                Nd.e.b.DEVICE_CHARGING = r2
                Nd.e$b[] r0 = new Nd.e.b[]{r0, r1, r2}
                Nd.e.b.$VALUES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Nd.e.b valueOf(java.lang.String r1) {
                java.lang.Class<Nd.e$b> r0 = Nd.e.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Nd.e$b r1 = (Nd.e.b) r1
                return r1
        }

        public static Nd.e.b[] values() {
                Nd.e$b[] r0 = Nd.e.b.$VALUES
                java.lang.Object r0 = r0.clone()
                Nd.e$b[] r0 = (Nd.e.b[]) r0
                return r0
        }
    }

    public e() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract Qd.a a();

    public final long b(Ed.e r9, long r10, int r12) {
            r8 = this;
            Qd.a r0 = r8.a()
            long r0 = r0.b()
            long r10 = r10 - r0
            java.util.Map r8 = r8.c()
            java.lang.Object r8 = r8.get(r9)
            Nd.e$a r8 = (Nd.e.a) r8
            long r0 = r8.a()
            int r12 = r12 + (-1)
            r2 = 1
            int r9 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r9 <= 0) goto L21
            r2 = r0
            goto L23
        L21:
            r2 = 2
        L23:
            r4 = 4666723172467343360(0x40c3880000000000, double:10000.0)
            double r4 = java.lang.Math.log(r4)
            long r6 = (long) r12
            long r2 = r2 * r6
            double r2 = (double) r2
            double r2 = java.lang.Math.log(r2)
            double r4 = r4 / r2
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r2 = java.lang.Math.max(r2, r4)
            r4 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r6 = (double) r12
            double r4 = java.lang.Math.pow(r4, r6)
            double r0 = (double) r0
            double r4 = r4 * r0
            double r4 = r4 * r2
            long r0 = (long) r4
            long r9 = java.lang.Math.max(r0, r10)
            long r11 = r8.c()
            long r8 = java.lang.Math.min(r9, r11)
            return r8
    }

    public abstract java.util.Map<Ed.e, Nd.e.a> c();
}
