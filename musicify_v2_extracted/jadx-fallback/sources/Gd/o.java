package Gd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@com.google.auto.value.AutoValue
public abstract class o {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<Gd.o.a> {
        private static final /* synthetic */ Gd.o.a[] $VALUES = null;
        public static final Gd.o.a ANDROID_FIREBASE = null;
        public static final Gd.o.a UNKNOWN = null;
        private final int value;

        static {
                Gd.o$a r0 = new Gd.o$a
                java.lang.String r1 = "UNKNOWN"
                r2 = 0
                r0.<init>(r1, r2, r2)
                Gd.o.a.UNKNOWN = r0
                Gd.o$a r1 = new Gd.o$a
                r2 = 23
                java.lang.String r3 = "ANDROID_FIREBASE"
                r4 = 1
                r1.<init>(r3, r4, r2)
                Gd.o.a.ANDROID_FIREBASE = r1
                Gd.o$a[] r0 = new Gd.o.a[]{r0, r1}
                Gd.o.a.$VALUES = r0
                return
        }

        public a(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static Gd.o.a valueOf(java.lang.String r1) {
                java.lang.Class<Gd.o$a> r0 = Gd.o.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Gd.o$a r1 = (Gd.o.a) r1
                return r1
        }

        public static Gd.o.a[] values() {
                Gd.o$a[] r0 = Gd.o.a.$VALUES
                java.lang.Object r0 = r0.clone()
                Gd.o$a[] r0 = (Gd.o.a[]) r0
                return r0
        }
    }

    public o() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract Gd.a a();

    public abstract Gd.o.a b();
}
