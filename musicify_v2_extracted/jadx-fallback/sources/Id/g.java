package Id;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@com.google.auto.value.AutoValue
public abstract class g {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<Id.g.a> {
        private static final /* synthetic */ Id.g.a[] $VALUES = null;
        public static final Id.g.a FATAL_ERROR = null;
        public static final Id.g.a INVALID_PAYLOAD = null;
        public static final Id.g.a OK = null;
        public static final Id.g.a TRANSIENT_ERROR = null;

        static {
                Id.g$a r0 = new Id.g$a
                java.lang.String r1 = "OK"
                r2 = 0
                r0.<init>(r1, r2)
                Id.g.a.OK = r0
                Id.g$a r1 = new Id.g$a
                java.lang.String r2 = "TRANSIENT_ERROR"
                r3 = 1
                r1.<init>(r2, r3)
                Id.g.a.TRANSIENT_ERROR = r1
                Id.g$a r2 = new Id.g$a
                java.lang.String r3 = "FATAL_ERROR"
                r4 = 2
                r2.<init>(r3, r4)
                Id.g.a.FATAL_ERROR = r2
                Id.g$a r3 = new Id.g$a
                java.lang.String r4 = "INVALID_PAYLOAD"
                r5 = 3
                r3.<init>(r4, r5)
                Id.g.a.INVALID_PAYLOAD = r3
                Id.g$a[] r0 = new Id.g.a[]{r0, r1, r2, r3}
                Id.g.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Id.g.a valueOf(java.lang.String r1) {
                java.lang.Class<Id.g$a> r0 = Id.g.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Id.g$a r1 = (Id.g.a) r1
                return r1
        }

        public static Id.g.a[] values() {
                Id.g$a[] r0 = Id.g.a.$VALUES
                java.lang.Object r0 = r0.clone()
                Id.g$a[] r0 = (Id.g.a[]) r0
                return r0
        }
    }

    public g() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract long a();

    public abstract Id.g.a b();
}
