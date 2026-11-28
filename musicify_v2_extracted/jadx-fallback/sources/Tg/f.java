package Tg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@com.google.auto.value.AutoValue
public abstract class f {

    /* JADX INFO: compiled from: MusicApp */
    @com.google.auto.value.AutoValue.Builder
    public static abstract class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<Tg.f.b> {
        private static final /* synthetic */ Tg.f.b[] $VALUES = null;
        public static final Tg.f.b AUTH_ERROR = null;
        public static final Tg.f.b BAD_CONFIG = null;
        public static final Tg.f.b OK = null;

        static {
                Tg.f$b r0 = new Tg.f$b
                java.lang.String r1 = "OK"
                r2 = 0
                r0.<init>(r1, r2)
                Tg.f.b.OK = r0
                Tg.f$b r1 = new Tg.f$b
                java.lang.String r2 = "BAD_CONFIG"
                r3 = 1
                r1.<init>(r2, r3)
                Tg.f.b.BAD_CONFIG = r1
                Tg.f$b r2 = new Tg.f$b
                java.lang.String r3 = "AUTH_ERROR"
                r4 = 2
                r2.<init>(r3, r4)
                Tg.f.b.AUTH_ERROR = r2
                Tg.f$b[] r0 = new Tg.f.b[]{r0, r1, r2}
                Tg.f.b.$VALUES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Tg.f.b valueOf(java.lang.String r1) {
                java.lang.Class<Tg.f$b> r0 = Tg.f.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Tg.f$b r1 = (Tg.f.b) r1
                return r1
        }

        public static Tg.f.b[] values() {
                Tg.f$b[] r0 = Tg.f.b.$VALUES
                java.lang.Object r0 = r0.clone()
                Tg.f$b[] r0 = (Tg.f.b[]) r0
                return r0
        }
    }

    public f() {
            r0 = this;
            r0.<init>()
            return
    }

    public static Tg.b.a a() {
            Tg.b$a r0 = new Tg.b$a
            r0.<init>()
            r1 = 0
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r0.f21525b = r1
            return r0
    }

    public abstract Tg.f.b b();

    public abstract java.lang.String c();

    public abstract long d();
}
