package p418u8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p418u8.a.EnumC0835a f76500a;

    /* JADX INFO: renamed from: u8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC0835a extends java.lang.Enum<p418u8.a.EnumC0835a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ p418u8.a.EnumC0835a[] $VALUES = null;
        public static final p418u8.a.EnumC0835a FREE_STORAGE = null;
        public static final p418u8.a.EnumC0835a NETWORK = null;

        static {
                u8.a$a r0 = new u8.a$a
                java.lang.String r1 = "NETWORK"
                r2 = 0
                r0.<init>(r1, r2)
                p418u8.a.EnumC0835a.NETWORK = r0
                u8.a$a r1 = new u8.a$a
                java.lang.String r2 = "FREE_STORAGE"
                r3 = 1
                r1.<init>(r2, r3)
                p418u8.a.EnumC0835a.FREE_STORAGE = r1
                u8.a$a[] r0 = new p418u8.a.EnumC0835a[]{r0, r1}
                p418u8.a.EnumC0835a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                p418u8.a.EnumC0835a.$ENTRIES = r0
                return
        }

        public EnumC0835a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static p418u8.a.EnumC0835a valueOf(java.lang.String r1) {
                java.lang.Class<u8.a$a> r0 = p418u8.a.EnumC0835a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                u8.a$a r1 = (p418u8.a.EnumC0835a) r1
                return r1
        }

        public static p418u8.a.EnumC0835a[] values() {
                u8.a$a[] r0 = p418u8.a.EnumC0835a.$VALUES
                java.lang.Object r0 = r0.clone()
                u8.a$a[] r0 = (p418u8.a.EnumC0835a[]) r0
                return r0
        }
    }

    public a(p418u8.a.EnumC0835a r2) {
            r1 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f76500a = r2
            return
    }
}
