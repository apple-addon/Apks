package A4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Integer f276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Integer f277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f280g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f281h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f282i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f283j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f286c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f287d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f288e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f289f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f290g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f291h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f292i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f293j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f294k;

        public a(int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11) {
                r0 = this;
                r0.<init>()
                r0.f284a = r1
                r0.f285b = r2
                r0.f286c = r3
                r0.f287d = r4
                r0.f288e = r5
                r0.f289f = r6
                r0.f290g = r7
                r0.f291h = r8
                r0.f292i = r9
                r0.f293j = r10
                r0.f294k = r11
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final java.util.regex.Pattern f295a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final java.util.regex.Pattern f296b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final java.util.regex.Pattern f297c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final java.util.regex.Pattern f298d = null;

        static {
                java.lang.String r0 = "\\{([^}]*)\\}"
                java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
                A4.c.b.f295a = r0
                java.lang.String r0 = "\\s*\\d+(?:\\.\\d+)?\\s*"
                java.lang.Object[] r1 = new java.lang.Object[]{r0}
                int r2 = C3.d0.f1720a
                java.util.Locale r2 = java.util.Locale.US
                java.lang.String r3 = "\\\\pos\\((%1$s),(%1$s)\\)"
                java.lang.String r1 = java.lang.String.format(r2, r3, r1)
                java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)
                A4.c.b.f296b = r1
                java.lang.Object[] r0 = new java.lang.Object[]{r0}
                java.lang.String r1 = "\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)"
                java.lang.String r0 = java.lang.String.format(r2, r1, r0)
                java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
                A4.c.b.f297c = r0
                java.lang.String r0 = "\\\\an(\\d+)"
                java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
                A4.c.b.f298d = r0
                return
        }

        public static android.graphics.PointF a(java.lang.String r6) {
                java.util.regex.Pattern r0 = A4.c.b.f296b
                java.util.regex.Matcher r0 = r0.matcher(r6)
                java.util.regex.Pattern r1 = A4.c.b.f297c
                java.util.regex.Matcher r1 = r1.matcher(r6)
                boolean r2 = r0.find()
                boolean r3 = r1.find()
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L39
                if (r3 == 0) goto L30
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='"
                r1.<init>(r2)
                r1.append(r6)
                java.lang.String r6 = "'"
                r1.append(r6)
                java.lang.String r6 = r1.toString()
                C3.C1005x.f(r6)
            L30:
                java.lang.String r6 = r0.group(r5)
                java.lang.String r0 = r0.group(r4)
                goto L43
            L39:
                if (r3 == 0) goto L5f
                java.lang.String r6 = r1.group(r5)
                java.lang.String r0 = r1.group(r4)
            L43:
                android.graphics.PointF r1 = new android.graphics.PointF
                r6.getClass()
                java.lang.String r6 = r6.trim()
                float r6 = java.lang.Float.parseFloat(r6)
                r0.getClass()
                java.lang.String r0 = r0.trim()
                float r0 = java.lang.Float.parseFloat(r0)
                r1.<init>(r6, r0)
                return r1
            L5f:
                r6 = 0
                return r6
        }
    }

    public c(java.lang.String r1, int r2, java.lang.Integer r3, java.lang.Integer r4, float r5, boolean r6, boolean r7, boolean r8, boolean r9, int r10) {
            r0 = this;
            r0.<init>()
            r0.f274a = r1
            r0.f275b = r2
            r0.f276c = r3
            r0.f277d = r4
            r0.f278e = r5
            r0.f279f = r6
            r0.f280g = r7
            r0.f281h = r8
            r0.f282i = r9
            r0.f283j = r10
            return
    }

    public static int a(java.lang.String r1) {
            java.lang.String r0 = r1.trim()     // Catch: java.lang.NumberFormatException -> Ld
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> Ld
            switch(r0) {
                case 1: goto Lc;
                case 2: goto Lc;
                case 3: goto Lc;
                case 4: goto Lc;
                case 5: goto Lc;
                case 6: goto Lc;
                case 7: goto Lc;
                case 8: goto Lc;
                case 9: goto Lc;
                default: goto Lb;
            }
        Lb:
            goto Ld
        Lc:
            return r0
        Ld:
            java.lang.String r0 = "Ignoring unknown alignment: "
            C3.C0993k.g(r0, r1)
            r1 = -1
            return r1
    }

    public static boolean b(java.lang.String r4) {
            r0 = 0
            int r4 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.NumberFormatException -> Le
            r1 = 1
            if (r4 == r1) goto Ld
            r2 = -1
            if (r4 != r2) goto Lc
            goto Ld
        Lc:
            return r0
        Ld:
            return r1
        Le:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to parse boolean value: '"
            r2.<init>(r3)
            r2.append(r4)
            java.lang.String r4 = "'"
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            C3.C1005x.h(r4, r1)
            return r0
    }

    public static java.lang.Integer c(java.lang.String r8) {
            java.lang.String r0 = "&H"
            boolean r0 = r8.startsWith(r0)     // Catch: java.lang.IllegalArgumentException -> L14
            r1 = 16
            if (r0 == 0) goto L16
            r0 = 2
            java.lang.String r0 = r8.substring(r0)     // Catch: java.lang.IllegalArgumentException -> L14
            long r2 = java.lang.Long.parseLong(r0, r1)     // Catch: java.lang.IllegalArgumentException -> L14
            goto L1a
        L14:
            r0 = move-exception
            goto L53
        L16:
            long r2 = java.lang.Long.parseLong(r8)     // Catch: java.lang.IllegalArgumentException -> L14
        L1a:
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L25
            r0 = 1
            goto L26
        L25:
            r0 = 0
        L26:
            F3.m.n(r0)     // Catch: java.lang.IllegalArgumentException -> L14
            r8 = 24
            long r4 = r2 >> r8
            r6 = 255(0xff, double:1.26E-321)
            long r4 = r4 & r6
            long r4 = r4 ^ r6
            int r8 = Yf.b.i1(r4)
            long r0 = r2 >> r1
            long r0 = r0 & r6
            int r0 = Yf.b.i1(r0)
            r1 = 8
            long r4 = r2 >> r1
            long r4 = r4 & r6
            int r1 = Yf.b.i1(r4)
            long r2 = r2 & r6
            int r2 = Yf.b.i1(r2)
            int r8 = android.graphics.Color.argb(r8, r2, r1, r0)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            return r8
        L53:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to parse color expression: '"
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r8 = "'"
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            C3.C1005x.h(r8, r0)
            r8 = 0
            return r8
    }
}
