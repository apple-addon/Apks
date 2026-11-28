package Kd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Kd.c.a f10972b;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<Kd.c.a> implements Lg.c {
        private static final /* synthetic */ Kd.c.a[] $VALUES = null;
        public static final Kd.c.a CACHE_FULL = null;
        public static final Kd.c.a INVALID_PAYLOD = null;
        public static final Kd.c.a MAX_RETRIES_REACHED = null;
        public static final Kd.c.a MESSAGE_TOO_OLD = null;
        public static final Kd.c.a PAYLOAD_TOO_BIG = null;
        public static final Kd.c.a REASON_UNKNOWN = null;
        public static final Kd.c.a SERVER_ERROR = null;
        private final int number_;

        static {
                Kd.c$a r0 = new Kd.c$a
                java.lang.String r1 = "REASON_UNKNOWN"
                r2 = 0
                r0.<init>(r1, r2, r2)
                Kd.c.a.REASON_UNKNOWN = r0
                Kd.c$a r1 = new Kd.c$a
                java.lang.String r2 = "MESSAGE_TOO_OLD"
                r3 = 1
                r1.<init>(r2, r3, r3)
                Kd.c.a.MESSAGE_TOO_OLD = r1
                Kd.c$a r2 = new Kd.c$a
                java.lang.String r3 = "CACHE_FULL"
                r4 = 2
                r2.<init>(r3, r4, r4)
                Kd.c.a.CACHE_FULL = r2
                Kd.c$a r3 = new Kd.c$a
                java.lang.String r4 = "PAYLOAD_TOO_BIG"
                r5 = 3
                r3.<init>(r4, r5, r5)
                Kd.c.a.PAYLOAD_TOO_BIG = r3
                Kd.c$a r4 = new Kd.c$a
                java.lang.String r5 = "MAX_RETRIES_REACHED"
                r6 = 4
                r4.<init>(r5, r6, r6)
                Kd.c.a.MAX_RETRIES_REACHED = r4
                Kd.c$a r5 = new Kd.c$a
                java.lang.String r6 = "INVALID_PAYLOD"
                r7 = 5
                r5.<init>(r6, r7, r7)
                Kd.c.a.INVALID_PAYLOD = r5
                Kd.c$a r6 = new Kd.c$a
                java.lang.String r7 = "SERVER_ERROR"
                r8 = 6
                r6.<init>(r7, r8, r8)
                Kd.c.a.SERVER_ERROR = r6
                Kd.c$a[] r0 = new Kd.c.a[]{r0, r1, r2, r3, r4, r5, r6}
                Kd.c.a.$VALUES = r0
                return
        }

        public a(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.number_ = r3
                return
        }

        public static Kd.c.a valueOf(java.lang.String r1) {
                java.lang.Class<Kd.c$a> r0 = Kd.c.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Kd.c$a r1 = (Kd.c.a) r1
                return r1
        }

        public static Kd.c.a[] values() {
                Kd.c$a[] r0 = Kd.c.a.$VALUES
                java.lang.Object r0 = r0.clone()
                Kd.c$a[] r0 = (Kd.c.a[]) r0
                return r0
        }

        @Override // Lg.c
        public final int getNumber() {
                r0 = this;
                int r0 = r0.number_
                return r0
        }
    }

    public c(long r1, Kd.c.a r3) {
            r0 = this;
            r0.<init>()
            r0.f10971a = r1
            r0.f10972b = r3
            return
    }
}
