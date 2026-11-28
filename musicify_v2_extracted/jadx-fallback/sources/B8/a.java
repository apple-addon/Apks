package B8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B8.a.EnumC0014a f965a;

    /* JADX INFO: renamed from: B8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC0014a extends java.lang.Enum<B8.a.EnumC0014a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ B8.a.EnumC0014a[] $VALUES = null;
        public static final B8.a.EnumC0014a ERROR_EXPLICIT_ITEM_DETECTED = null;
        public static final B8.a.EnumC0014a ERROR_LOW_BANDWIDTH = null;
        public static final B8.a.EnumC0014a ERROR_LOW_SPACE = null;
        public static final B8.a.EnumC0014a SERVER_CONSTRAINT_ERROR = null;
        public static final B8.a.EnumC0014a SERVER_ERROR_ITEMS = null;
        public static final B8.a.EnumC0014a SERVER_SLOT_UNAVAILABLE = null;

        static {
                B8.a$a r0 = new B8.a$a
                java.lang.String r1 = "SERVER_ERROR_ITEMS"
                r2 = 0
                r0.<init>(r1, r2)
                B8.a.EnumC0014a.SERVER_ERROR_ITEMS = r0
                B8.a$a r1 = new B8.a$a
                java.lang.String r2 = "SERVER_SLOT_UNAVAILABLE"
                r3 = 1
                r1.<init>(r2, r3)
                B8.a.EnumC0014a.SERVER_SLOT_UNAVAILABLE = r1
                B8.a$a r2 = new B8.a$a
                java.lang.String r3 = "SERVER_CONSTRAINT_ERROR"
                r4 = 2
                r2.<init>(r3, r4)
                B8.a.EnumC0014a.SERVER_CONSTRAINT_ERROR = r2
                B8.a$a r3 = new B8.a$a
                java.lang.String r4 = "ERROR_LOW_SPACE"
                r5 = 3
                r3.<init>(r4, r5)
                B8.a.EnumC0014a.ERROR_LOW_SPACE = r3
                B8.a$a r4 = new B8.a$a
                java.lang.String r5 = "ERROR_LOW_BANDWIDTH"
                r6 = 4
                r4.<init>(r5, r6)
                B8.a.EnumC0014a.ERROR_LOW_BANDWIDTH = r4
                B8.a$a r5 = new B8.a$a
                java.lang.String r6 = "ERROR_EXPLICIT_ITEM_DETECTED"
                r7 = 5
                r5.<init>(r6, r7)
                B8.a.EnumC0014a.ERROR_EXPLICIT_ITEM_DETECTED = r5
                B8.a$a[] r0 = new B8.a.EnumC0014a[]{r0, r1, r2, r3, r4, r5}
                B8.a.EnumC0014a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                B8.a.EnumC0014a.$ENTRIES = r0
                return
        }

        public EnumC0014a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static B8.a.EnumC0014a valueOf(java.lang.String r1) {
                java.lang.Class<B8.a$a> r0 = B8.a.EnumC0014a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                B8.a$a r1 = (B8.a.EnumC0014a) r1
                return r1
        }

        public static B8.a.EnumC0014a[] values() {
                B8.a$a[] r0 = B8.a.EnumC0014a.$VALUES
                java.lang.Object r0 = r0.clone()
                B8.a$a[] r0 = (B8.a.EnumC0014a[]) r0
                return r0
        }
    }

    public a(B8.a.EnumC0014a r1, int r2) {
            r0 = this;
            java.lang.String r2 = "type"
            kotlin.jvm.internal.l.g(r1, r2)
            r0.<init>()
            r0.f965a = r1
            return
    }
}
