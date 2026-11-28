package K1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final K1.f f9864d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9867c;

    /* JADX INFO: compiled from: MusicApp */
    @p287ni.b
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final float f9868b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final float f9869c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final float f9870d = 0.0f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f9871a;

        static {
                r0 = 0
                a(r0)
                r0 = 1056964608(0x3f000000, float:0.5)
                a(r0)
                K1.f.a.f9868b = r0
                r0 = -1082130432(0xffffffffbf800000, float:-1.0)
                a(r0)
                K1.f.a.f9869c = r0
                r0 = 1065353216(0x3f800000, float:1.0)
                a(r0)
                K1.f.a.f9870d = r0
                return
        }

        public /* synthetic */ a(float r1) {
                r0 = this;
                r0.<init>()
                r0.f9871a = r1
                return
        }

        public static void a(float r1) {
                r0 = 0
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 > 0) goto Lc
                r0 = 1065353216(0x3f800000, float:1.0)
                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r0 > 0) goto Lc
                goto L12
            Lc:
                r0 = -1082130432(0xffffffffbf800000, float:-1.0)
                int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r1 != 0) goto L13
            L12:
                return
            L13:
                java.lang.String r1 = "topRatio should be in [0..1] range or -1"
                F1.a.c(r1)
                return
        }

        public static java.lang.String b(float r2) {
                r0 = 0
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 != 0) goto L8
                java.lang.String r2 = "LineHeightStyle.Alignment.Top"
                return r2
            L8:
                float r0 = K1.f.a.f9868b
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 != 0) goto L11
                java.lang.String r2 = "LineHeightStyle.Alignment.Center"
                return r2
            L11:
                float r0 = K1.f.a.f9869c
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 != 0) goto L1a
                java.lang.String r2 = "LineHeightStyle.Alignment.Proportional"
                return r2
            L1a:
                float r0 = K1.f.a.f9870d
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 != 0) goto L23
                java.lang.String r2 = "LineHeightStyle.Alignment.Bottom"
                return r2
            L23:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "LineHeightStyle.Alignment(topPercentage = "
                r0.<init>(r1)
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof K1.f.a
                if (r0 != 0) goto L5
                goto L11
            L5:
                K1.f$a r2 = (K1.f.a) r2
                float r2 = r2.f9871a
                float r1 = r1.f9871a
                int r1 = java.lang.Float.compare(r1, r2)
                if (r1 == 0) goto L13
            L11:
                r1 = 0
                return r1
            L13:
                r1 = 1
                return r1
        }

        public final int hashCode() {
                r0 = this;
                float r0 = r0.f9871a
                int r0 = java.lang.Float.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                float r0 = r0.f9871a
                java.lang.String r0 = b(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p287ni.b
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9872a;

        public /* synthetic */ b(int r1) {
                r0 = this;
                r0.<init>()
                r0.f9872a = r1
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof K1.f.b
                if (r0 != 0) goto L5
                goto Ld
            L5:
                K1.f$b r2 = (K1.f.b) r2
                int r2 = r2.f9872a
                int r1 = r1.f9872a
                if (r1 == r2) goto Lf
            Ld:
                r1 = 0
                return r1
            Lf:
                r1 = 1
                return r1
        }

        public final int hashCode() {
                r0 = this;
                int r0 = r0.f9872a
                int r0 = java.lang.Integer.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r1 = this;
                int r1 = r1.f9872a
                if (r1 != 0) goto L7
                java.lang.String r1 = "LineHeightStyle.Mode.Fixed"
                return r1
            L7:
                r0 = 1
                if (r1 != r0) goto Ld
                java.lang.String r1 = "LineHeightStyle.Mode.Minimum"
                return r1
            Ld:
                r0 = 2
                if (r1 != r0) goto L13
                java.lang.String r1 = "LineHeightStyle.Mode.Tight"
                return r1
            L13:
                java.lang.String r1 = "Invalid"
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p287ni.b
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9873a;

        public /* synthetic */ c(int r1) {
                r0 = this;
                r0.<init>()
                r0.f9873a = r1
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof K1.f.c
                if (r0 != 0) goto L5
                goto Ld
            L5:
                K1.f$c r2 = (K1.f.c) r2
                int r2 = r2.f9873a
                int r1 = r1.f9873a
                if (r1 == r2) goto Lf
            Ld:
                r1 = 0
                return r1
            Lf:
                r1 = 1
                return r1
        }

        public final int hashCode() {
                r0 = this;
                int r0 = r0.f9873a
                int r0 = java.lang.Integer.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r1 = this;
                r0 = 1
                int r1 = r1.f9873a
                if (r1 != r0) goto L8
                java.lang.String r1 = "LineHeightStyle.Trim.FirstLineTop"
                return r1
            L8:
                r0 = 16
                if (r1 != r0) goto Lf
                java.lang.String r1 = "LineHeightStyle.Trim.LastLineBottom"
                return r1
            Lf:
                r0 = 17
                if (r1 != r0) goto L16
                java.lang.String r1 = "LineHeightStyle.Trim.Both"
                return r1
            L16:
                if (r1 != 0) goto L1b
                java.lang.String r1 = "LineHeightStyle.Trim.None"
                return r1
            L1b:
                java.lang.String r1 = "Invalid"
                return r1
        }
    }

    static {
            K1.f r0 = new K1.f
            float r1 = K1.f.a.f9869c
            r2 = 0
            r3 = 17
            r0.<init>(r1, r3, r2)
            K1.f.f9864d = r0
            return
    }

    public f(float r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f9865a = r1
            r0.f9866b = r2
            r0.f9867c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof K1.f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            K1.f r5 = (K1.f) r5
            float r1 = r5.f9865a
            float r3 = K1.f.a.f9868b
            float r3 = r4.f9865a
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 != 0) goto L25
            int r1 = r5.f9866b
            int r3 = r4.f9866b
            if (r3 != r1) goto L25
            int r5 = r5.f9867c
            int r4 = r4.f9867c
            if (r4 != r5) goto L25
            return r0
        L25:
            return r2
    }

    public final int hashCode() {
            r3 = this;
            float r0 = K1.f.a.f9868b
            float r0 = r3.f9865a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f9866b
            int r0 = I.W.a(r2, r0, r1)
            int r3 = r3.f9867c
            int r3 = java.lang.Integer.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LineHeightStyle(alignment="
            r0.<init>(r1)
            float r1 = r5.f9865a
            java.lang.String r1 = K1.f.a.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", trim="
            r0.append(r1)
            java.lang.String r1 = "Invalid"
            r2 = 1
            int r3 = r5.f9866b
            if (r3 != r2) goto L1f
            java.lang.String r3 = "LineHeightStyle.Trim.FirstLineTop"
            goto L33
        L1f:
            r4 = 16
            if (r3 != r4) goto L26
            java.lang.String r3 = "LineHeightStyle.Trim.LastLineBottom"
            goto L33
        L26:
            r4 = 17
            if (r3 != r4) goto L2d
            java.lang.String r3 = "LineHeightStyle.Trim.Both"
            goto L33
        L2d:
            if (r3 != 0) goto L32
            java.lang.String r3 = "LineHeightStyle.Trim.None"
            goto L33
        L32:
            r3 = r1
        L33:
            r0.append(r3)
            java.lang.String r3 = ",mode="
            r0.append(r3)
            int r5 = r5.f9867c
            if (r5 != 0) goto L42
            java.lang.String r1 = "LineHeightStyle.Mode.Fixed"
            goto L4c
        L42:
            if (r5 != r2) goto L47
            java.lang.String r1 = "LineHeightStyle.Mode.Minimum"
            goto L4c
        L47:
            r2 = 2
            if (r5 != r2) goto L4c
            java.lang.String r1 = "LineHeightStyle.Mode.Tight"
        L4c:
            r0.append(r1)
            r5 = 41
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            return r5
    }
}
