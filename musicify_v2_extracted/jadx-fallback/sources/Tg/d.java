package Tg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@com.google.auto.value.AutoValue
public abstract class d {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<Tg.d.a> {
        private static final /* synthetic */ Tg.d.a[] $VALUES = null;
        public static final Tg.d.a BAD_CONFIG = null;
        public static final Tg.d.a OK = null;

        static {
                Tg.d$a r0 = new Tg.d$a
                java.lang.String r1 = "OK"
                r2 = 0
                r0.<init>(r1, r2)
                Tg.d.a.OK = r0
                Tg.d$a r1 = new Tg.d$a
                java.lang.String r2 = "BAD_CONFIG"
                r3 = 1
                r1.<init>(r2, r3)
                Tg.d.a.BAD_CONFIG = r1
                Tg.d$a[] r0 = new Tg.d.a[]{r0, r1}
                Tg.d.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Tg.d.a valueOf(java.lang.String r1) {
                java.lang.Class<Tg.d$a> r0 = Tg.d.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Tg.d$a r1 = (Tg.d.a) r1
                return r1
        }

        public static Tg.d.a[] values() {
                Tg.d$a[] r0 = Tg.d.a.$VALUES
                java.lang.Object r0 = r0.clone()
                Tg.d$a[] r0 = (Tg.d.a[]) r0
                return r0
        }
    }

    public d() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract Tg.f a();

    public abstract java.lang.String b();

    public abstract java.lang.String c();

    public abstract Tg.d.a d();

    public abstract java.lang.String e();
}
