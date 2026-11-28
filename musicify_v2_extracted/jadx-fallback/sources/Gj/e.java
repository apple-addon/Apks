package Gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Gj.e f5532d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Gj.e.a f5534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Gj.e.b f5535c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final Gj.e.a f5536i = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f5539c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f5540d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.String f5541e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.lang.String f5542f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f5543g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f5544h;

        static {
                Gj.e$a r0 = new Gj.e$a
                java.lang.String r3 = "  "
                java.lang.String r4 = ""
                r1 = 2147483647(0x7fffffff, float:NaN)
                r2 = 2147483647(0x7fffffff, float:NaN)
                java.lang.String r5 = ""
                java.lang.String r6 = ""
                r0.<init>(r1, r2, r3, r4, r5, r6)
                Gj.e.a.f5536i = r0
                return
        }

        public a(int r4, int r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9) {
                r3 = this;
                java.lang.String r0 = "groupSeparator"
                kotlin.jvm.internal.l.g(r6, r0)
                java.lang.String r0 = "byteSeparator"
                kotlin.jvm.internal.l.g(r7, r0)
                java.lang.String r0 = "bytePrefix"
                kotlin.jvm.internal.l.g(r8, r0)
                java.lang.String r0 = "byteSuffix"
                kotlin.jvm.internal.l.g(r9, r0)
                r3.<init>()
                r3.f5537a = r4
                r3.f5538b = r5
                r3.f5539c = r6
                r3.f5540d = r7
                r3.f5541e = r8
                r3.f5542f = r9
                r0 = 0
                r1 = 1
                r2 = 2147483647(0x7fffffff, float:NaN)
                if (r4 != r2) goto L2e
                if (r5 != r2) goto L2e
                r4 = r1
                goto L2f
            L2e:
                r4 = r0
            L2f:
                r3.f5543g = r4
                int r4 = r8.length()
                if (r4 != 0) goto L44
                int r4 = r9.length()
                if (r4 != 0) goto L44
                int r4 = r7.length()
                if (r4 > r1) goto L44
                r0 = r1
            L44:
                r3.f5544h = r0
                boolean r3 = Gj.f.d(r6)
                if (r3 != 0) goto L5b
                boolean r3 = Gj.f.d(r7)
                if (r3 != 0) goto L5b
                boolean r3 = Gj.f.d(r8)
                if (r3 != 0) goto L5b
                Gj.f.d(r9)
            L5b:
                return
        }

        public final void a(java.lang.String r4, java.lang.StringBuilder r5) {
                r3 = this;
                r5.append(r4)
                java.lang.String r0 = "bytesPerLine = "
                r5.append(r0)
                int r0 = r3.f5537a
                r5.append(r0)
                java.lang.String r0 = ","
                r5.append(r0)
                r1 = 10
                r5.append(r1)
                r5.append(r4)
                java.lang.String r2 = "bytesPerGroup = "
                r5.append(r2)
                int r2 = r3.f5538b
                r5.append(r2)
                r5.append(r0)
                r5.append(r1)
                r5.append(r4)
                java.lang.String r0 = "groupSeparator = \""
                r5.append(r0)
                java.lang.String r0 = r3.f5539c
                r5.append(r0)
                java.lang.String r0 = "\","
                r5.append(r0)
                r5.append(r1)
                r5.append(r4)
                java.lang.String r2 = "byteSeparator = \""
                r5.append(r2)
                java.lang.String r2 = r3.f5540d
                r5.append(r2)
                r5.append(r0)
                r5.append(r1)
                r5.append(r4)
                java.lang.String r2 = "bytePrefix = \""
                r5.append(r2)
                java.lang.String r2 = r3.f5541e
                r5.append(r2)
                r5.append(r0)
                r5.append(r1)
                r5.append(r4)
                java.lang.String r4 = "byteSuffix = \""
                r5.append(r4)
                java.lang.String r3 = r3.f5542f
                r5.append(r3)
                java.lang.String r3 = "\""
                r5.append(r3)
                return
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "BytesHexFormat(\n"
                r0.append(r1)
                java.lang.String r1 = "    "
                r2.a(r1, r0)
                r2 = 10
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Gj.e.b f5545b = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f5546a;

        static {
                Gj.e$b r0 = new Gj.e$b
                r0.<init>()
                Gj.e.b.f5545b = r0
                return
        }

        public b() {
                r1 = this;
                r1.<init>()
                r0 = 1
                r1.f5546a = r0
                java.lang.String r1 = ""
                boolean r0 = Gj.f.d(r1)
                if (r0 != 0) goto L11
                Gj.f.d(r1)
            L11:
                return
        }

        public final void a(java.lang.String r4, java.lang.StringBuilder r5) {
                r3 = this;
                java.lang.String r3 = "prefix = \""
                java.lang.String r0 = ""
                java.lang.String r1 = "\","
                G4.A.c(r5, r4, r3, r0, r1)
                r3 = 10
                r5.append(r3)
                r5.append(r4)
                java.lang.String r2 = "suffix = \""
                r5.append(r2)
                r5.append(r0)
                r5.append(r1)
                r5.append(r3)
                r5.append(r4)
                java.lang.String r0 = "removeLeadingZeros = "
                r5.append(r0)
                r0 = 0
                r5.append(r0)
                r0 = 44
                r5.append(r0)
                r5.append(r3)
                r5.append(r4)
                java.lang.String r3 = "minLength = "
                r5.append(r3)
                r3 = 1
                r5.append(r3)
                return
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "NumberHexFormat(\n"
                r0.append(r1)
                java.lang.String r1 = "    "
                r2.a(r1, r0)
                r2 = 10
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    static {
            Gj.e r0 = new Gj.e
            Gj.e$a r1 = Gj.e.a.f5536i
            Gj.e$b r2 = Gj.e.b.f5545b
            r3 = 0
            r0.<init>(r3, r1, r2)
            Gj.e.f5532d = r0
            Gj.e r0 = new Gj.e
            r3 = 1
            r0.<init>(r3, r1, r2)
            return
    }

    public e(boolean r2, Gj.e.a r3, Gj.e.b r4) {
            r1 = this;
            java.lang.String r0 = "bytes"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "number"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f5533a = r2
            r1.f5534b = r3
            r1.f5535c = r4
            return
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = "HexFormat(\n    upperCase = "
            java.lang.StringBuilder r0 = G3.f.c(r0)
            boolean r1 = r4.f5533a
            r0.append(r1)
            java.lang.String r1 = ",\n    bytes = BytesHexFormat(\n"
            r0.append(r1)
            Gj.e$a r1 = r4.f5534b
            java.lang.String r2 = "        "
            r1.a(r2, r0)
            r1 = 10
            r0.append(r1)
            java.lang.String r3 = "    ),"
            r0.append(r3)
            r0.append(r1)
            java.lang.String r3 = "    number = NumberHexFormat("
            r0.append(r3)
            r0.append(r1)
            Gj.e$b r4 = r4.f5535c
            r4.a(r2, r0)
            r0.append(r1)
            java.lang.String r4 = "    )"
            r0.append(r4)
            r0.append(r1)
            java.lang.String r4 = ")"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
    }
}
