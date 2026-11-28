package Xi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Xi.a.EnumC0281a f26433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p065cj.e f26434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String[] f26435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String[] f26436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String[] f26437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f26438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f26439g;

    /* JADX INFO: renamed from: Xi.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC0281a extends java.lang.Enum<Xi.a.EnumC0281a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ Xi.a.EnumC0281a[] $VALUES = null;
        public static final Xi.a.EnumC0281a CLASS = null;
        public static final Xi.a.EnumC0281a.C0282a Companion = null;
        public static final Xi.a.EnumC0281a FILE_FACADE = null;
        public static final Xi.a.EnumC0281a MULTIFILE_CLASS = null;
        public static final Xi.a.EnumC0281a MULTIFILE_CLASS_PART = null;
        public static final Xi.a.EnumC0281a SYNTHETIC_CLASS = null;
        public static final Xi.a.EnumC0281a UNKNOWN = null;
        private static final java.util.Map<java.lang.Integer, Xi.a.EnumC0281a> entryById = null;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final int f26440id;

        /* JADX INFO: renamed from: Xi.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0282a {
        }

        static {
                Xi.a$a r0 = new Xi.a$a
                java.lang.String r1 = "UNKNOWN"
                r6 = 0
                r0.<init>(r1, r6, r6)
                Xi.a.EnumC0281a.UNKNOWN = r0
                Xi.a$a r1 = new Xi.a$a
                java.lang.String r2 = "CLASS"
                r3 = 1
                r1.<init>(r2, r3, r3)
                Xi.a.EnumC0281a.CLASS = r1
                Xi.a$a r2 = new Xi.a$a
                java.lang.String r3 = "FILE_FACADE"
                r4 = 2
                r2.<init>(r3, r4, r4)
                Xi.a.EnumC0281a.FILE_FACADE = r2
                Xi.a$a r3 = new Xi.a$a
                java.lang.String r4 = "SYNTHETIC_CLASS"
                r5 = 3
                r3.<init>(r4, r5, r5)
                Xi.a.EnumC0281a.SYNTHETIC_CLASS = r3
                Xi.a$a r4 = new Xi.a$a
                java.lang.String r5 = "MULTIFILE_CLASS"
                r7 = 4
                r4.<init>(r5, r7, r7)
                Xi.a.EnumC0281a.MULTIFILE_CLASS = r4
                Xi.a$a r5 = new Xi.a$a
                java.lang.String r7 = "MULTIFILE_CLASS_PART"
                r8 = 5
                r5.<init>(r7, r8, r8)
                Xi.a.EnumC0281a.MULTIFILE_CLASS_PART = r5
                Xi.a$a[] r0 = new Xi.a.EnumC0281a[]{r0, r1, r2, r3, r4, r5}
                Xi.a.EnumC0281a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                Xi.a.EnumC0281a.$ENTRIES = r0
                Xi.a$a$a r0 = new Xi.a$a$a
                r0.<init>()
                Xi.a.EnumC0281a.Companion = r0
                Xi.a$a[] r0 = values()
                int r1 = r0.length
                int r1 = p042bi.G.n(r1)
                r2 = 16
                if (r1 >= r2) goto L5d
                r1 = r2
            L5d:
                java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
                r2.<init>(r1)
                int r1 = r0.length
            L63:
                if (r6 >= r1) goto L73
                r3 = r0[r6]
                int r4 = r3.f26440id
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                r2.put(r4, r3)
                int r6 = r6 + 1
                goto L63
            L73:
                Xi.a.EnumC0281a.entryById = r2
                return
        }

        public EnumC0281a(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.f26440id = r3
                return
        }

        public static final /* synthetic */ java.util.Map a() {
                java.util.Map<java.lang.Integer, Xi.a$a> r0 = Xi.a.EnumC0281a.entryById
                return r0
        }

        public static Xi.a.EnumC0281a valueOf(java.lang.String r1) {
                java.lang.Class<Xi.a$a> r0 = Xi.a.EnumC0281a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Xi.a$a r1 = (Xi.a.EnumC0281a) r1
                return r1
        }

        public static Xi.a.EnumC0281a[] values() {
                Xi.a$a[] r0 = Xi.a.EnumC0281a.$VALUES
                java.lang.Object r0 = r0.clone()
                Xi.a$a[] r0 = (Xi.a.EnumC0281a[]) r0
                return r0
        }
    }

    public a(Xi.a.EnumC0281a r2, p065cj.e r3, java.lang.String[] r4, java.lang.String[] r5, java.lang.String[] r6, java.lang.String r7, int r8) {
            r1 = this;
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f26433a = r2
            r1.f26434b = r3
            r1.f26435c = r4
            r1.f26436d = r5
            r1.f26437e = r6
            r1.f26438f = r7
            r1.f26439g = r8
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            Xi.a$a r1 = r2.f26433a
            r0.append(r1)
            java.lang.String r1 = " version="
            r0.append(r1)
            cj.e r2 = r2.f26434b
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
