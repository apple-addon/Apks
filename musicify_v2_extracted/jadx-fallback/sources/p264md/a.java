package p264md;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f65459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Class<?> f65460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object f65461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f65462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p264md.a.EnumC0774a f65463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.fasterxml.jackson.core.k f65464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f65465g;

    /* JADX INFO: renamed from: md.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC0774a extends java.lang.Enum<p264md.a.EnumC0774a> {
        private static final /* synthetic */ p264md.a.EnumC0774a[] $VALUES = null;
        public static final p264md.a.EnumC0774a METADATA_PROPERTY = null;
        public static final p264md.a.EnumC0774a PARENT_PROPERTY = null;
        public static final p264md.a.EnumC0774a PAYLOAD_PROPERTY = null;
        public static final p264md.a.EnumC0774a WRAPPER_ARRAY = null;
        public static final p264md.a.EnumC0774a WRAPPER_OBJECT = null;

        static {
                md.a$a r0 = new md.a$a
                java.lang.String r1 = "WRAPPER_ARRAY"
                r2 = 0
                r0.<init>(r1, r2)
                p264md.a.EnumC0774a.WRAPPER_ARRAY = r0
                md.a$a r1 = new md.a$a
                java.lang.String r2 = "WRAPPER_OBJECT"
                r3 = 1
                r1.<init>(r2, r3)
                p264md.a.EnumC0774a.WRAPPER_OBJECT = r1
                md.a$a r2 = new md.a$a
                java.lang.String r3 = "METADATA_PROPERTY"
                r4 = 2
                r2.<init>(r3, r4)
                p264md.a.EnumC0774a.METADATA_PROPERTY = r2
                md.a$a r3 = new md.a$a
                java.lang.String r4 = "PAYLOAD_PROPERTY"
                r5 = 3
                r3.<init>(r4, r5)
                p264md.a.EnumC0774a.PAYLOAD_PROPERTY = r3
                md.a$a r4 = new md.a$a
                java.lang.String r5 = "PARENT_PROPERTY"
                r6 = 4
                r4.<init>(r5, r6)
                p264md.a.EnumC0774a.PARENT_PROPERTY = r4
                md.a$a[] r0 = new p264md.a.EnumC0774a[]{r0, r1, r2, r3, r4}
                p264md.a.EnumC0774a.$VALUES = r0
                return
        }

        public EnumC0774a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static p264md.a.EnumC0774a valueOf(java.lang.String r1) {
                java.lang.Class<md.a$a> r0 = p264md.a.EnumC0774a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                md.a$a r1 = (p264md.a.EnumC0774a) r1
                return r1
        }

        public static p264md.a.EnumC0774a[] values() {
                md.a$a[] r0 = p264md.a.EnumC0774a.$VALUES
                java.lang.Object r0 = r0.clone()
                md.a$a[] r0 = (p264md.a.EnumC0774a[]) r0
                return r0
        }
    }

    public a(java.lang.Object r1, com.fasterxml.jackson.core.k r2) {
            r0 = this;
            r0.<init>()
            r0.f65459a = r1
            r1 = 0
            r0.f65461c = r1
            r0.f65464f = r2
            return
    }
}
