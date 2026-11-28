package C4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements p450w4.n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.regex.Pattern f1860b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.regex.Pattern f1861c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.regex.Pattern f1862d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.regex.Pattern f1863e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.util.regex.Pattern f1864f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.util.regex.Pattern f1865g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.util.regex.Pattern f1866h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C4.d.a f1867i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.xmlpull.v1.XmlPullParserFactory f1868a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f1869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1871c;

        public a(float r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f1869a = r1
                r0.f1870b = r2
                r0.f1871c = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1873b;

        public b(int r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f1872a = r1
                r0.f1873b = r2
                return
        }
    }

    static {
            java.lang.String r0 = "^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            C4.d.f1860b = r0
            java.lang.String r0 = "^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            C4.d.f1861c = r0
            java.lang.String r0 = "^(([0-9]*.)?[0-9]+)(px|em|%)$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            C4.d.f1862d = r0
            java.lang.String r0 = "^([-+]?\\d+\\.?\\d*?)%$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            C4.d.f1863e = r0
            java.lang.String r0 = "^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            C4.d.f1864f = r0
            java.lang.String r0 = "^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            C4.d.f1865g = r0
            java.lang.String r0 = "^(\\d+) (\\d+)$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            C4.d.f1866h = r0
            C4.d$a r0 = new C4.d$a
            r1 = 1106247680(0x41f00000, float:30.0)
            r2 = 1
            r0.<init>(r1, r2, r2)
            C4.d.f1867i = r0
            return
    }

    public d() {
            r2 = this;
            r2.<init>()
            org.xmlpull.v1.XmlPullParserFactory r0 = org.xmlpull.v1.XmlPullParserFactory.newInstance()     // Catch: org.xmlpull.v1.XmlPullParserException -> Le
            r2.f1868a = r0     // Catch: org.xmlpull.v1.XmlPullParserException -> Le
            r2 = 1
            r0.setNamespaceAware(r2)     // Catch: org.xmlpull.v1.XmlPullParserException -> Le
            return
        Le:
            r2 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Couldn't create XmlPullParserFactory instance"
            r0.<init>(r1, r2)
            throw r0
    }

    public static C4.g c(C4.g r0) {
            if (r0 != 0) goto L7
            C4.g r0 = new C4.g
            r0.<init>()
        L7:
            return r0
    }

    public static boolean d(java.lang.String r1) {
            java.lang.String r0 = "tt"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "head"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "body"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "div"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "p"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "span"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "br"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "style"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "styling"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "layout"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "region"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "metadata"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "image"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "data"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "information"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L79
            goto L7b
        L79:
            r1 = 0
            return r1
        L7b:
            r1 = 1
            return r1
    }

    public static int e(org.xmlpull.v1.XmlPullParser r6) {
            java.lang.String r0 = "http://www.w3.org/ns/ttml#parameter"
            java.lang.String r1 = "cellResolution"
            java.lang.String r6 = r6.getAttributeValue(r0, r1)
            r0 = 15
            if (r6 != 0) goto Ld
            return r0
        Ld:
            java.util.regex.Pattern r1 = C4.d.f1866h
            java.util.regex.Matcher r1 = r1.matcher(r6)
            boolean r2 = r1.matches()
            java.lang.String r3 = "Ignoring malformed cell resolution: "
            if (r2 != 0) goto L23
            java.lang.String r6 = r3.concat(r6)
            C3.C1005x.g(r6)
            return r0
        L23:
            r2 = 1
            java.lang.String r4 = r1.group(r2)     // Catch: java.lang.NumberFormatException -> L47
            r4.getClass()     // Catch: java.lang.NumberFormatException -> L47
            int r4 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.NumberFormatException -> L47
            r5 = 2
            java.lang.String r1 = r1.group(r5)     // Catch: java.lang.NumberFormatException -> L47
            r1.getClass()     // Catch: java.lang.NumberFormatException -> L47
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L47
            if (r4 == 0) goto L40
            if (r1 == 0) goto L40
            goto L41
        L40:
            r2 = 0
        L41:
            java.lang.String r5 = "Invalid cell resolution %s %s"
            F3.m.l(r5, r4, r1, r2)     // Catch: java.lang.NumberFormatException -> L47
            return r1
        L47:
            java.lang.String r6 = r3.concat(r6)
            C3.C1005x.g(r6)
            return r0
    }

    public static void f(java.lang.String r7, C4.g r8) throws p450w4.j {
            r0 = 1
            r1 = 2
            r2 = -1
            int r3 = C3.d0.f1720a
            java.lang.String r3 = "\\s+"
            java.lang.String[] r3 = r7.split(r3, r2)
            int r4 = r3.length
            java.util.regex.Pattern r5 = C4.d.f1862d
            if (r4 != r0) goto L15
            java.util.regex.Matcher r3 = r5.matcher(r7)
            goto L23
        L15:
            int r4 = r3.length
            if (r4 != r1) goto L8c
            r3 = r3[r0]
            java.util.regex.Matcher r3 = r5.matcher(r3)
            java.lang.String r4 = "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first."
            C3.C1005x.g(r4)
        L23:
            boolean r4 = r3.matches()
            java.lang.String r5 = "'."
            if (r4 == 0) goto L80
            r7 = 3
            java.lang.String r4 = r3.group(r7)
            r4.getClass()
            int r6 = r4.hashCode()
            switch(r6) {
                case 37: goto L51;
                case 3240: goto L46;
                case 3592: goto L3b;
                default: goto L3a;
            }
        L3a:
            goto L5b
        L3b:
            java.lang.String r6 = "px"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L44
            goto L5b
        L44:
            r2 = r1
            goto L5b
        L46:
            java.lang.String r6 = "em"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L4f
            goto L5b
        L4f:
            r2 = r0
            goto L5b
        L51:
            java.lang.String r6 = "%"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L5a
            goto L5b
        L5a:
            r2 = 0
        L5b:
            switch(r2) {
                case 0: goto L70;
                case 1: goto L6d;
                case 2: goto L6a;
                default: goto L5e;
            }
        L5e:
            w4.j r7 = new w4.j
            java.lang.String r8 = "Invalid unit for fontSize: '"
            java.lang.String r8 = F9.j.c(r8, r4, r5)
            r7.<init>(r8)
            throw r7
        L6a:
            r8.f1894j = r0
            goto L72
        L6d:
            r8.f1894j = r1
            goto L72
        L70:
            r8.f1894j = r7
        L72:
            java.lang.String r7 = r3.group(r0)
            r7.getClass()
            float r7 = java.lang.Float.parseFloat(r7)
            r8.f1895k = r7
            return
        L80:
            w4.j r8 = new w4.j
            java.lang.String r0 = "Invalid expression for fontSize: '"
            java.lang.String r7 = F9.j.c(r0, r7, r5)
            r8.<init>(r7)
            throw r8
        L8c:
            w4.j r7 = new w4.j
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "Invalid number of entries for fontSize: "
            r8.<init>(r0)
            int r0 = r3.length
            java.lang.String r1 = "."
            java.lang.String r8 = G8.m.b(r0, r1, r8)
            r7.<init>(r8)
            throw r7
    }

    public static C4.d.a g(org.xmlpull.v1.XmlPullParser r7) {
            java.lang.String r0 = "http://www.w3.org/ns/ttml#parameter"
            java.lang.String r1 = "frameRate"
            java.lang.String r1 = r7.getAttributeValue(r0, r1)
            if (r1 == 0) goto Lf
            int r1 = java.lang.Integer.parseInt(r1)
            goto L11
        Lf:
            r1 = 30
        L11:
            java.lang.String r2 = "frameRateMultiplier"
            java.lang.String r2 = r7.getAttributeValue(r0, r2)
            if (r2 == 0) goto L40
            int r3 = C3.d0.f1720a
            r3 = -1
            java.lang.String r4 = " "
            java.lang.String[] r2 = r2.split(r4, r3)
            int r3 = r2.length
            r4 = 2
            r5 = 0
            r6 = 1
            if (r3 != r4) goto L2a
            r3 = r6
            goto L2b
        L2a:
            r3 = r5
        L2b:
            java.lang.String r4 = "frameRateMultiplier doesn't have 2 parts"
            F3.m.m(r4, r3)
            r3 = r2[r5]
            int r3 = java.lang.Integer.parseInt(r3)
            float r3 = (float) r3
            r2 = r2[r6]
            int r2 = java.lang.Integer.parseInt(r2)
            float r2 = (float) r2
            float r3 = r3 / r2
            goto L42
        L40:
            r3 = 1065353216(0x3f800000, float:1.0)
        L42:
            C4.d$a r2 = C4.d.f1867i
            int r4 = r2.f1870b
            java.lang.String r5 = "subFrameRate"
            java.lang.String r5 = r7.getAttributeValue(r0, r5)
            if (r5 == 0) goto L52
            int r4 = java.lang.Integer.parseInt(r5)
        L52:
            java.lang.String r5 = "tickRate"
            java.lang.String r7 = r7.getAttributeValue(r0, r5)
            if (r7 == 0) goto L5f
            int r7 = java.lang.Integer.parseInt(r7)
            goto L61
        L5f:
            int r7 = r2.f1871c
        L61:
            C4.d$a r0 = new C4.d$a
            float r1 = (float) r1
            float r1 = r1 * r3
            r0.<init>(r1, r4, r7)
            return r0
    }

    public static void h(org.xmlpull.v1.XmlPullParser r21, java.util.HashMap r22, int r23, C4.d.b r24, java.util.HashMap r25, java.util.HashMap r26) throws java.io.IOException, org.xmlpull.v1.XmlPullParserException {
            r0 = r21
            r1 = r22
            r2 = r24
            r3 = 2
            r4 = -1
            r5 = 0
            r6 = 1
        La:
            r0.next()
            java.lang.String r7 = "style"
            boolean r8 = C3.o0.c(r0, r7)
            if (r8 == 0) goto L59
            java.lang.String r7 = C3.o0.a(r0, r7)
            C4.g r8 = new C4.g
            r8.<init>()
            C4.g r8 = j(r0, r8)
            if (r7 == 0) goto L4a
            java.lang.String r7 = r7.trim()
            boolean r9 = r7.isEmpty()
            if (r9 == 0) goto L31
            java.lang.String[] r7 = new java.lang.String[r5]
            goto L39
        L31:
            int r9 = C3.d0.f1720a
            java.lang.String r9 = "\\s+"
            java.lang.String[] r7 = r7.split(r9, r4)
        L39:
            int r9 = r7.length
            r10 = r5
        L3b:
            if (r10 >= r9) goto L4a
            r11 = r7[r10]
            java.lang.Object r11 = r1.get(r11)
            C4.g r11 = (C4.g) r11
            r8.a(r11)
            int r10 = r10 + r6
            goto L3b
        L4a:
            java.lang.String r7 = r8.l
            if (r7 == 0) goto L51
            r1.put(r7, r8)
        L51:
            r5 = r23
        L53:
            r7 = r25
        L55:
            r11 = r26
            goto L253
        L59:
            java.lang.String r8 = "region"
            boolean r8 = C3.o0.c(r0, r8)
            java.lang.String r9 = "id"
            if (r8 == 0) goto L224
            java.lang.String r11 = C3.o0.a(r0, r9)
            if (r11 != 0) goto L6e
        L69:
            r5 = r23
            r8 = 0
            goto L219
        L6e:
            java.lang.String r9 = "origin"
            java.lang.String r9 = C3.o0.a(r0, r9)
            if (r9 != 0) goto L86
            java.lang.String r10 = C3.o0.a(r0, r7)
            if (r10 == 0) goto L86
            java.lang.Object r10 = r1.get(r10)
            C4.g r10 = (C4.g) r10
            if (r10 == 0) goto L86
            java.lang.String r9 = r10.f1903t
        L86:
            java.lang.String r10 = "Ignoring region with missing tts:extent: "
            java.util.regex.Pattern r12 = C4.d.f1865g
            java.util.regex.Pattern r13 = C4.d.f1864f
            r14 = 1120403456(0x42c80000, float:100.0)
            if (r9 == 0) goto L109
            java.util.regex.Matcher r15 = r13.matcher(r9)
            java.util.regex.Matcher r4 = r12.matcher(r9)
            boolean r16 = r15.matches()
            java.lang.String r5 = "Ignoring region with malformed origin: "
            if (r16 == 0) goto Lc1
            java.lang.String r4 = r15.group(r6)     // Catch: java.lang.NumberFormatException -> Lb9
            r4.getClass()     // Catch: java.lang.NumberFormatException -> Lb9
            float r4 = java.lang.Float.parseFloat(r4)     // Catch: java.lang.NumberFormatException -> Lb9
            float r4 = r4 / r14
            java.lang.String r15 = r15.group(r3)     // Catch: java.lang.NumberFormatException -> Lb9
            r15.getClass()     // Catch: java.lang.NumberFormatException -> Lb9
            float r5 = java.lang.Float.parseFloat(r15)     // Catch: java.lang.NumberFormatException -> Lb9
            float r5 = r5 / r14
            goto L10b
        Lb9:
            java.lang.String r4 = r5.concat(r9)
            C3.C1005x.g(r4)
            goto L69
        Lc1:
            boolean r15 = r4.matches()
            if (r15 == 0) goto Lfe
            if (r2 != 0) goto Ld1
            java.lang.String r4 = r10.concat(r9)
            C3.C1005x.g(r4)
            goto L69
        Ld1:
            java.lang.String r15 = r4.group(r6)     // Catch: java.lang.NumberFormatException -> Lf5
            r15.getClass()     // Catch: java.lang.NumberFormatException -> Lf5
            int r15 = java.lang.Integer.parseInt(r15)     // Catch: java.lang.NumberFormatException -> Lf5
            java.lang.String r4 = r4.group(r3)     // Catch: java.lang.NumberFormatException -> Lf5
            r4.getClass()     // Catch: java.lang.NumberFormatException -> Lf5
            int r4 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.NumberFormatException -> Lf5
            float r15 = (float) r15     // Catch: java.lang.NumberFormatException -> Lf5
            int r8 = r2.f1872a     // Catch: java.lang.NumberFormatException -> Lf5
            float r8 = (float) r8     // Catch: java.lang.NumberFormatException -> Lf5
            float r8 = r15 / r8
            float r4 = (float) r4     // Catch: java.lang.NumberFormatException -> Lf5
            int r5 = r2.f1873b     // Catch: java.lang.NumberFormatException -> Lf5
            float r5 = (float) r5
            float r5 = r4 / r5
            r4 = r8
            goto L10b
        Lf5:
            java.lang.String r4 = r5.concat(r9)
            C3.C1005x.g(r4)
            goto L69
        Lfe:
            java.lang.String r4 = "Ignoring region with unsupported origin: "
            java.lang.String r4 = r4.concat(r9)
            C3.C1005x.g(r4)
            goto L69
        L109:
            r4 = 0
            r5 = r4
        L10b:
            java.lang.String r8 = "extent"
            java.lang.String r8 = C3.o0.a(r0, r8)
            if (r8 != 0) goto L123
            java.lang.String r7 = C3.o0.a(r0, r7)
            if (r7 == 0) goto L123
            java.lang.Object r7 = r1.get(r7)
            C4.g r7 = (C4.g) r7
            if (r7 == 0) goto L123
            java.lang.String r8 = r7.f1904u
        L123:
            r7 = 1065353216(0x3f800000, float:1.0)
            if (r8 == 0) goto L190
            java.util.regex.Matcher r13 = r13.matcher(r8)
            java.util.regex.Matcher r8 = r12.matcher(r8)
            boolean r12 = r13.matches()
            java.lang.String r15 = "Ignoring region with malformed extent: "
            if (r12 == 0) goto L155
            java.lang.String r8 = r13.group(r6)     // Catch: java.lang.NumberFormatException -> L150
            r8.getClass()     // Catch: java.lang.NumberFormatException -> L150
            float r8 = java.lang.Float.parseFloat(r8)     // Catch: java.lang.NumberFormatException -> L150
            float r8 = r8 / r14
            java.lang.String r10 = r13.group(r3)     // Catch: java.lang.NumberFormatException -> L150
            r10.getClass()     // Catch: java.lang.NumberFormatException -> L150
            float r9 = java.lang.Float.parseFloat(r10)     // Catch: java.lang.NumberFormatException -> L150
            float r9 = r9 / r14
            goto L184
        L150:
            C3.C0993k.g(r15, r9)
            goto L69
        L155:
            boolean r12 = r8.matches()
            if (r12 == 0) goto L189
            if (r2 != 0) goto L162
            C3.C0993k.g(r10, r9)
            goto L69
        L162:
            java.lang.String r10 = r8.group(r6)     // Catch: java.lang.NumberFormatException -> L150
            r10.getClass()     // Catch: java.lang.NumberFormatException -> L150
            int r10 = java.lang.Integer.parseInt(r10)     // Catch: java.lang.NumberFormatException -> L150
            java.lang.String r8 = r8.group(r3)     // Catch: java.lang.NumberFormatException -> L150
            r8.getClass()     // Catch: java.lang.NumberFormatException -> L150
            int r8 = java.lang.Integer.parseInt(r8)     // Catch: java.lang.NumberFormatException -> L150
            float r10 = (float) r10     // Catch: java.lang.NumberFormatException -> L150
            int r12 = r2.f1872a     // Catch: java.lang.NumberFormatException -> L150
            float r12 = (float) r12     // Catch: java.lang.NumberFormatException -> L150
            float r10 = r10 / r12
            float r8 = (float) r8     // Catch: java.lang.NumberFormatException -> L150
            int r9 = r2.f1873b     // Catch: java.lang.NumberFormatException -> L150
            float r9 = (float) r9
            float r9 = r8 / r9
            r8 = r10
        L184:
            r16 = r8
            r17 = r9
            goto L194
        L189:
            java.lang.String r4 = "Ignoring region with unsupported extent: "
            C3.C0993k.g(r4, r9)
            goto L69
        L190:
            r16 = r7
            r17 = r16
        L194:
            java.lang.String r8 = "displayAlign"
            java.lang.String r8 = C3.o0.a(r0, r8)
            if (r8 == 0) goto L1c3
            java.lang.String r8 = Fi.i.l(r8)
            r8.getClass()
            java.lang.String r9 = "center"
            boolean r9 = r8.equals(r9)
            if (r9 != 0) goto L1bb
            java.lang.String r9 = "after"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L1b4
            goto L1c3
        L1b4:
            float r5 = r5 + r17
            r15 = r3
            r13 = r5
        L1b8:
            r5 = r23
            goto L1c6
        L1bb:
            r8 = 1073741824(0x40000000, float:2.0)
            float r8 = r17 / r8
            float r5 = r5 + r8
            r13 = r5
            r15 = r6
            goto L1b8
        L1c3:
            r13 = r5
            r15 = 0
            goto L1b8
        L1c6:
            float r8 = (float) r5
            float r19 = r7 / r8
            java.lang.String r7 = "writingMode"
            java.lang.String r7 = C3.o0.a(r0, r7)
            if (r7 == 0) goto L20b
            java.lang.String r7 = Fi.i.l(r7)
            r7.getClass()
            int r8 = r7.hashCode()
            switch(r8) {
                case 3694: goto L1f7;
                case 3553396: goto L1ec;
                case 3553576: goto L1e1;
                default: goto L1df;
            }
        L1df:
            r7 = -1
            goto L201
        L1e1:
            java.lang.String r8 = "tbrl"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L1ea
            goto L1df
        L1ea:
            r7 = r3
            goto L201
        L1ec:
            java.lang.String r8 = "tblr"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L1f5
            goto L1df
        L1f5:
            r7 = r6
            goto L201
        L1f7:
            java.lang.String r8 = "tb"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L200
            goto L1df
        L200:
            r7 = 0
        L201:
            switch(r7) {
                case 0: goto L208;
                case 1: goto L208;
                case 2: goto L205;
                default: goto L204;
            }
        L204:
            goto L20b
        L205:
            r20 = r6
            goto L20f
        L208:
            r20 = r3
            goto L20f
        L20b:
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r20 = r7
        L20f:
            C4.e r10 = new C4.e
            r14 = 0
            r18 = 1
            r12 = r4
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r8 = r10
        L219:
            if (r8 == 0) goto L53
            java.lang.String r4 = r8.f1874a
            r7 = r25
            r7.put(r4, r8)
            goto L55
        L224:
            r5 = r23
            r7 = r25
            java.lang.String r4 = "metadata"
            boolean r8 = C3.o0.c(r0, r4)
            if (r8 == 0) goto L55
        L230:
            r0.next()
            java.lang.String r8 = "image"
            boolean r8 = C3.o0.c(r0, r8)
            if (r8 == 0) goto L24b
            java.lang.String r8 = C3.o0.a(r0, r9)
            if (r8 == 0) goto L24b
            java.lang.String r10 = r0.nextText()
            r11 = r26
            r11.put(r8, r10)
            goto L24d
        L24b:
            r11 = r26
        L24d:
            boolean r8 = C3.o0.b(r0, r4)
            if (r8 == 0) goto L230
        L253:
            java.lang.String r4 = "head"
            boolean r4 = C3.o0.b(r0, r4)
            if (r4 == 0) goto L25c
            return
        L25c:
            r4 = -1
            r5 = 0
            goto La
    }

    public static C4.c i(org.xmlpull.v1.XmlPullParser r23, C4.c r24, java.util.HashMap r25, C4.d.a r26) throws p450w4.j {
            r0 = r23
            r11 = r24
            r1 = r26
            r3 = 1
            int r4 = r0.getAttributeCount()
            r5 = 0
            C4.g r7 = j(r0, r5)
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            java.lang.String r6 = ""
            r10 = 0
            r12 = r8
            r14 = r12
            r16 = r14
            r18 = r16
            r8 = r5
            r9 = r6
            r6 = r10
        L21:
            if (r6 >= r4) goto Ldc
            r20 = r12
            java.lang.String r12 = r0.getAttributeName(r6)
            java.lang.String r13 = r0.getAttributeValue(r6)
            r12.getClass()
            int r22 = r12.hashCode()
            switch(r22) {
                case -934795532: goto L70;
                case 99841: goto L65;
                case 100571: goto L5a;
                case 93616297: goto L4f;
                case 109780401: goto L44;
                case 1292595405: goto L39;
                default: goto L37;
            }
        L37:
            r2 = -1
            goto L7a
        L39:
            java.lang.String r2 = "backgroundImage"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L42
            goto L37
        L42:
            r2 = 5
            goto L7a
        L44:
            java.lang.String r2 = "style"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L4d
            goto L37
        L4d:
            r2 = 4
            goto L7a
        L4f:
            java.lang.String r2 = "begin"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L58
            goto L37
        L58:
            r2 = 3
            goto L7a
        L5a:
            java.lang.String r2 = "end"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L63
            goto L37
        L63:
            r2 = 2
            goto L7a
        L65:
            java.lang.String r2 = "dur"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L6e
            goto L37
        L6e:
            r2 = r3
            goto L7a
        L70:
            java.lang.String r2 = "region"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L79
            goto L37
        L79:
            r2 = r10
        L7a:
            switch(r2) {
                case 0: goto Lcc;
                case 1: goto Lc5;
                case 2: goto Lbe;
                case 3: goto Lb7;
                case 4: goto L94;
                case 5: goto L82;
                default: goto L7d;
            }
        L7d:
            r2 = r25
            r22 = -1
            goto Ld7
        L82:
            java.lang.String r2 = "#"
            boolean r2 = r13.startsWith(r2)
            if (r2 == 0) goto L7d
            java.lang.String r2 = r13.substring(r3)
            r5 = r2
            r22 = -1
        L91:
            r2 = r25
            goto Ld7
        L94:
            java.lang.String r2 = r13.trim()
            boolean r12 = r2.isEmpty()
            if (r12 == 0) goto La2
            java.lang.String[] r2 = new java.lang.String[r10]
            r13 = -1
            goto Lab
        La2:
            int r12 = C3.d0.f1720a
            java.lang.String r12 = "\\s+"
            r13 = -1
            java.lang.String[] r2 = r2.split(r12, r13)
        Lab:
            int r12 = r2.length
            if (r12 <= 0) goto Lb2
            r8 = r2
            r22 = r13
            goto L91
        Lb2:
            r2 = r25
            r22 = r13
            goto Ld7
        Lb7:
            r22 = -1
            long r14 = k(r13, r1)
            goto L91
        Lbe:
            r22 = -1
            long r16 = k(r13, r1)
            goto L91
        Lc5:
            r22 = -1
            long r18 = k(r13, r1)
            goto L91
        Lcc:
            r2 = r25
            r22 = -1
            boolean r12 = r2.containsKey(r13)
            if (r12 == 0) goto Ld7
            r9 = r13
        Ld7:
            int r6 = r6 + r3
            r12 = r20
            goto L21
        Ldc:
            r20 = r12
            if (r11 == 0) goto Lf1
            long r1 = r11.f1851d
            int r3 = (r1 > r20 ? 1 : (r1 == r20 ? 0 : -1))
            if (r3 == 0) goto Lf1
            int r3 = (r14 > r20 ? 1 : (r14 == r20 ? 0 : -1))
            if (r3 == 0) goto Leb
            long r14 = r14 + r1
        Leb:
            int r3 = (r16 > r20 ? 1 : (r16 == r20 ? 0 : -1))
            if (r3 == 0) goto Lf1
            long r16 = r16 + r1
        Lf1:
            r3 = r14
            int r1 = (r16 > r20 ? 1 : (r16 == r20 ? 0 : -1))
            if (r1 != 0) goto L107
            int r1 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r1 == 0) goto Lfd
            long r16 = r3 + r18
            goto L107
        Lfd:
            if (r11 == 0) goto L107
            long r1 = r11.f1852e
            int r6 = (r1 > r20 ? 1 : (r1 == r20 ? 0 : -1))
            if (r6 == 0) goto L107
            r16 = r1
        L107:
            java.lang.String r1 = r0.getName()
            C4.c r0 = new C4.c
            r2 = 0
            r10 = r5
            r5 = r16
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r11)
            return r0
    }

    public static C4.g j(org.xmlpull.v1.XmlPullParser r19, C4.g r20) {
            r1 = r19
            java.lang.String r2 = "none"
            java.lang.String r3 = "after"
            java.lang.String r4 = "before"
            java.lang.String r5 = "start"
            java.lang.String r6 = "right"
            java.lang.String r7 = "left"
            java.lang.String r8 = "end"
            java.lang.String r9 = "center"
            int r10 = r1.getAttributeCount()
            r11 = 0
            r0 = r20
            r14 = r11
        L1a:
            if (r14 >= r10) goto L573
            java.lang.String r12 = r1.getAttributeValue(r14)
            java.lang.String r13 = r1.getAttributeName(r14)
            r13.getClass()
            r16 = 0
            int r17 = r13.hashCode()
            switch(r17) {
                case -1550943582: goto Lfc;
                case -1289044182: goto Lf0;
                case -1224696685: goto Le4;
                case -1065511464: goto Ld8;
                case -1008619738: goto Lcc;
                case -879295043: goto Lc0;
                case -734428249: goto Lb4;
                case 3355: goto La8;
                case 3511770: goto L9b;
                case 94842723: goto L8e;
                case 109403361: goto L81;
                case 110138194: goto L74;
                case 365601008: goto L67;
                case 921125321: goto L5a;
                case 1115953443: goto L4d;
                case 1287124693: goto L40;
                case 1754920356: goto L33;
                default: goto L30;
            }
        L30:
            r13 = -1
            goto L107
        L33:
            java.lang.String r15 = "multiRowAlign"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto L3c
            goto L30
        L3c:
            r13 = 16
            goto L107
        L40:
            java.lang.String r15 = "backgroundColor"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto L49
            goto L30
        L49:
            r13 = 15
            goto L107
        L4d:
            java.lang.String r15 = "rubyPosition"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto L56
            goto L30
        L56:
            r13 = 14
            goto L107
        L5a:
            java.lang.String r15 = "textEmphasis"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto L63
            goto L30
        L63:
            r13 = 13
            goto L107
        L67:
            java.lang.String r15 = "fontSize"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto L70
            goto L30
        L70:
            r13 = 12
            goto L107
        L74:
            java.lang.String r15 = "textCombine"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto L7d
            goto L30
        L7d:
            r13 = 11
            goto L107
        L81:
            java.lang.String r15 = "shear"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto L8a
            goto L30
        L8a:
            r13 = 10
            goto L107
        L8e:
            java.lang.String r15 = "color"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto L97
            goto L30
        L97:
            r13 = 9
            goto L107
        L9b:
            java.lang.String r15 = "ruby"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto La4
            goto L30
        La4:
            r13 = 8
            goto L107
        La8:
            java.lang.String r15 = "id"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto Lb2
            goto L30
        Lb2:
            r13 = 7
            goto L107
        Lb4:
            java.lang.String r15 = "fontWeight"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto Lbe
            goto L30
        Lbe:
            r13 = 6
            goto L107
        Lc0:
            java.lang.String r15 = "textDecoration"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto Lca
            goto L30
        Lca:
            r13 = 5
            goto L107
        Lcc:
            java.lang.String r15 = "origin"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto Ld6
            goto L30
        Ld6:
            r13 = 4
            goto L107
        Ld8:
            java.lang.String r15 = "textAlign"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto Le2
            goto L30
        Le2:
            r13 = 3
            goto L107
        Le4:
            java.lang.String r15 = "fontFamily"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto Lee
            goto L30
        Lee:
            r13 = 2
            goto L107
        Lf0:
            java.lang.String r15 = "extent"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto Lfa
            goto L30
        Lfa:
            r13 = 1
            goto L107
        Lfc:
            java.lang.String r15 = "fontStyle"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto L106
            goto L30
        L106:
            r13 = r11
        L107:
            switch(r13) {
                case 0: goto L558;
                case 1: goto L54b;
                case 2: goto L53e;
                case 3: goto L4e6;
                case 4: goto L4d9;
                case 5: goto L470;
                case 6: goto L45e;
                case 7: goto L446;
                case 8: goto L3c3;
                case 9: goto L3aa;
                case 10: goto L35f;
                case 11: goto L337;
                case 12: goto L327;
                case 13: goto L1a0;
                case 14: goto L17c;
                case 15: goto L168;
                case 16: goto L10e;
                default: goto L10a;
            }
        L10a:
            r18 = r3
            goto L419
        L10e:
            C4.g r0 = c(r0)
            java.lang.String r12 = Fi.i.l(r12)
            r12.getClass()
            int r13 = r12.hashCode()
            switch(r13) {
                case -1364013995: goto L146;
                case 100571: goto L13d;
                case 3317767: goto L134;
                case 108511772: goto L12b;
                case 109757538: goto L122;
                default: goto L120;
            }
        L120:
            r12 = -1
            goto L14e
        L122:
            boolean r12 = r12.equals(r5)
            if (r12 != 0) goto L129
            goto L120
        L129:
            r12 = 4
            goto L14e
        L12b:
            boolean r12 = r12.equals(r6)
            if (r12 != 0) goto L132
            goto L120
        L132:
            r12 = 3
            goto L14e
        L134:
            boolean r12 = r12.equals(r7)
            if (r12 != 0) goto L13b
            goto L120
        L13b:
            r12 = 2
            goto L14e
        L13d:
            boolean r12 = r12.equals(r8)
            if (r12 != 0) goto L144
            goto L120
        L144:
            r12 = 1
            goto L14e
        L146:
            boolean r12 = r12.equals(r9)
            if (r12 != 0) goto L14d
            goto L120
        L14d:
            r12 = r11
        L14e:
            switch(r12) {
                case 0: goto L15a;
                case 1: goto L157;
                case 2: goto L154;
                case 3: goto L157;
                case 4: goto L154;
                default: goto L151;
            }
        L151:
            r12 = r16
            goto L15d
        L154:
            android.text.Layout$Alignment r16 = android.text.Layout.Alignment.ALIGN_NORMAL
            goto L151
        L157:
            android.text.Layout$Alignment r16 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            goto L151
        L15a:
            android.text.Layout$Alignment r16 = android.text.Layout.Alignment.ALIGN_CENTER
            goto L151
        L15d:
            r0.f1899p = r12
        L15f:
            r18 = r3
            r1 = 4
            r3 = 2
        L163:
            r13 = 3
        L164:
            r17 = 1
            goto L56b
        L168:
            C4.g r0 = c(r0)
            int r13 = C3.C0995m.a(r12, r11)     // Catch: java.lang.IllegalArgumentException -> L176
            r0.f1888d = r13     // Catch: java.lang.IllegalArgumentException -> L176
            r13 = 1
            r0.f1889e = r13     // Catch: java.lang.IllegalArgumentException -> L176
            goto L15f
        L176:
            java.lang.String r13 = "Failed parsing background value: "
            C3.C0993k.g(r13, r12)
            goto L15f
        L17c:
            java.lang.String r12 = Fi.i.l(r12)
            r12.getClass()
            boolean r13 = r12.equals(r4)
            if (r13 != 0) goto L198
            boolean r12 = r12.equals(r3)
            if (r12 != 0) goto L190
            goto L15f
        L190:
            C4.g r0 = c(r0)
            r12 = 2
            r0.f1897n = r12
            goto L15f
        L198:
            C4.g r0 = c(r0)
            r13 = 1
            r0.f1897n = r13
            goto L15f
        L1a0:
            C4.g r0 = c(r0)
            java.util.regex.Pattern r13 = C4.b.f1840d
            if (r12 != 0) goto L1ae
        L1a8:
            r18 = r3
            r12 = r16
            goto L320
        L1ae:
            java.lang.String r12 = r12.trim()
            java.lang.String r12 = Fi.i.l(r12)
            boolean r13 = r12.isEmpty()
            if (r13 == 0) goto L1bd
            goto L1a8
        L1bd:
            java.util.regex.Pattern r13 = C4.b.f1840d
            java.lang.String[] r12 = android.text.TextUtils.split(r12, r13)
            int r13 = r12.length
            if (r13 == 0) goto L1de
            r15 = 1
            if (r13 == r15) goto L1d5
            int r13 = r12.length
            java.lang.Object r12 = r12.clone()
            java.lang.Object[] r12 = (java.lang.Object[]) r12
            Uf.L r12 = Uf.L.u(r13, r12)
            goto L1e0
        L1d5:
            r12 = r12[r11]
            Uf.w0 r13 = new Uf.w0
            r13.<init>(r12)
            r12 = r13
            goto L1e0
        L1de:
            Uf.o0<java.lang.Object> r12 = Uf.o0.f22849k
        L1e0:
            Uf.L<java.lang.String> r13 = C4.b.f1844h
            Uf.u0 r13 = Uf.v0.d(r13, r12)
            Uf.t0 r15 = new Uf.t0
            r15.<init>(r13)
            boolean r13 = r15.hasNext()
            java.lang.String r11 = "outside"
            if (r13 == 0) goto L1f8
            java.lang.Object r13 = r15.next()
            goto L1f9
        L1f8:
            r13 = r11
        L1f9:
            java.lang.String r13 = (java.lang.String) r13
            int r15 = r13.hashCode()
            r1 = -1392885889(0xffffffffacfa3f7f, float:-7.112477E-12)
            if (r15 == r1) goto L21f
            r1 = -1106037339(0xffffffffbe1335a5, float:-0.14375933)
            if (r15 == r1) goto L217
            r1 = 92734940(0x58705dc, float:1.2697491E-35)
            if (r15 == r1) goto L20f
            goto L227
        L20f:
            boolean r1 = r13.equals(r3)
            if (r1 == 0) goto L227
            r1 = 0
            goto L228
        L217:
            boolean r1 = r13.equals(r11)
            if (r1 == 0) goto L227
            r1 = 1
            goto L228
        L21f:
            boolean r1 = r13.equals(r4)
            if (r1 == 0) goto L227
            r1 = 2
            goto L228
        L227:
            r1 = -1
        L228:
            if (r1 == 0) goto L231
            r13 = 1
            if (r1 == r13) goto L22f
            r1 = 1
            goto L232
        L22f:
            r1 = -2
            goto L232
        L231:
            r1 = 2
        L232:
            Uf.L<java.lang.String> r11 = C4.b.f1841e
            Uf.u0 r11 = Uf.v0.d(r11, r12)
            boolean r13 = r11.isEmpty()
            if (r13 != 0) goto L271
            Uf.t0 r12 = new Uf.t0
            r12.<init>(r11)
            java.lang.Object r11 = r12.next()
            java.lang.String r11 = (java.lang.String) r11
            int r12 = r11.hashCode()
            r13 = 3005871(0x2dddaf, float:4.212122E-39)
            if (r12 == r13) goto L260
            r13 = 3387192(0x33af38, float:4.746467E-39)
            if (r12 == r13) goto L258
            goto L266
        L258:
            boolean r11 = r11.equals(r2)
            if (r11 == 0) goto L266
            r11 = 0
            goto L267
        L260:
            java.lang.String r12 = "auto"
            boolean r11 = r11.equals(r12)
        L266:
            r11 = -1
        L267:
            C4.b r12 = new C4.b
            r13 = 0
            r12.<init>(r11, r13, r1)
            r18 = r3
            goto L320
        L271:
            r13 = 0
            Uf.L<java.lang.String> r11 = C4.b.f1843g
            Uf.u0 r11 = Uf.v0.d(r11, r12)
            Uf.L<java.lang.String> r15 = C4.b.f1842f
            Uf.u0 r12 = Uf.v0.d(r15, r12)
            boolean r15 = r11.isEmpty()
            if (r15 == 0) goto L295
            boolean r15 = r12.isEmpty()
            if (r15 == 0) goto L295
            C4.b r11 = new C4.b
            r15 = -1
            r11.<init>(r15, r13, r1)
            r18 = r3
            r12 = r11
            goto L320
        L295:
            r15 = -1
            Uf.t0 r13 = new Uf.t0
            r13.<init>(r11)
            boolean r11 = r13.hasNext()
            java.lang.String r15 = "filled"
            if (r11 == 0) goto L2a8
            java.lang.Object r11 = r13.next()
            goto L2a9
        L2a8:
            r11 = r15
        L2a9:
            java.lang.String r11 = (java.lang.String) r11
            int r13 = r11.hashCode()
            r18 = r3
            r3 = -1274499742(0xffffffffb408ad62, float:-1.2729063E-7)
            if (r13 == r3) goto L2c6
            r3 = 3417674(0x34264a, float:4.789181E-39)
            if (r13 == r3) goto L2bc
            goto L2ca
        L2bc:
            java.lang.String r3 = "open"
            boolean r3 = r11.equals(r3)
            if (r3 == 0) goto L2ca
            r3 = 2
            goto L2cb
        L2c6:
            boolean r3 = r11.equals(r15)
        L2ca:
            r3 = 1
        L2cb:
            Uf.t0 r11 = new Uf.t0
            r11.<init>(r12)
            boolean r12 = r11.hasNext()
            java.lang.String r13 = "circle"
            if (r12 == 0) goto L2dd
            java.lang.Object r11 = r11.next()
            goto L2de
        L2dd:
            r11 = r13
        L2de:
            java.lang.String r11 = (java.lang.String) r11
            int r12 = r11.hashCode()
            r15 = -1360216880(0xffffffffaeecbcd0, float:-1.0765577E-10)
            if (r12 == r15) goto L308
            r13 = -905816648(0xffffffffca0255b8, float:-2135406.0)
            if (r12 == r13) goto L2fe
            r13 = 99657(0x18549, float:1.39649E-40)
            if (r12 == r13) goto L2f4
            goto L310
        L2f4:
            java.lang.String r12 = "dot"
            boolean r11 = r11.equals(r12)
            if (r11 == 0) goto L310
            r11 = 0
            goto L311
        L2fe:
            java.lang.String r12 = "sesame"
            boolean r11 = r11.equals(r12)
            if (r11 == 0) goto L310
            r11 = 1
            goto L311
        L308:
            boolean r11 = r11.equals(r13)
            if (r11 == 0) goto L310
            r11 = 2
            goto L311
        L310:
            r11 = -1
        L311:
            if (r11 == 0) goto L31a
            r13 = 1
            if (r11 == r13) goto L318
            r11 = 1
            goto L31b
        L318:
            r11 = 3
            goto L31b
        L31a:
            r11 = 2
        L31b:
            C4.b r12 = new C4.b
            r12.<init>(r11, r3, r1)
        L320:
            r0.f1901r = r12
        L322:
            r1 = 4
            r3 = 2
            r11 = 0
            goto L163
        L327:
            r18 = r3
            C4.g r0 = c(r0)     // Catch: p450w4.j -> L331
            f(r12, r0)     // Catch: p450w4.j -> L331
            goto L322
        L331:
            java.lang.String r1 = "Failed parsing fontSize value: "
            C3.C0993k.g(r1, r12)
            goto L322
        L337:
            r18 = r3
            java.lang.String r1 = Fi.i.l(r12)
            r1.getClass()
            java.lang.String r3 = "all"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L357
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L34f
            goto L322
        L34f:
            C4.g r0 = c(r0)
            r13 = 0
            r0.f1900q = r13
            goto L322
        L357:
            C4.g r0 = c(r0)
            r13 = 1
            r0.f1900q = r13
            goto L322
        L35f:
            r18 = r3
            C4.g r1 = c(r0)
            java.util.regex.Pattern r0 = C4.d.f1863e
            java.util.regex.Matcher r0 = r0.matcher(r12)
            boolean r3 = r0.matches()
            r11 = 2139095039(0x7f7fffff, float:3.4028235E38)
            if (r3 != 0) goto L37a
            java.lang.String r0 = "Invalid value for shear: "
            C3.C0993k.g(r0, r12)
            goto L3a5
        L37a:
            r13 = 1
            java.lang.String r0 = r0.group(r13)     // Catch: java.lang.NumberFormatException -> L393
            r0.getClass()     // Catch: java.lang.NumberFormatException -> L393
            float r0 = java.lang.Float.parseFloat(r0)     // Catch: java.lang.NumberFormatException -> L393
            r3 = -1027080192(0xffffffffc2c80000, float:-100.0)
            float r0 = java.lang.Math.max(r3, r0)     // Catch: java.lang.NumberFormatException -> L393
            r3 = 1120403456(0x42c80000, float:100.0)
            float r11 = java.lang.Math.min(r3, r0)     // Catch: java.lang.NumberFormatException -> L393
            goto L3a5
        L393:
            r0 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r13 = "Failed to parse shear: "
            r3.<init>(r13)
            r3.append(r12)
            java.lang.String r3 = r3.toString()
            C3.C1005x.h(r3, r0)
        L3a5:
            r1.f1902s = r11
            r0 = r1
            goto L322
        L3aa:
            r18 = r3
            C4.g r0 = c(r0)
            r13 = 0
            int r1 = C3.C0995m.a(r12, r13)     // Catch: java.lang.IllegalArgumentException -> L3bc
            r0.f1886b = r1     // Catch: java.lang.IllegalArgumentException -> L3bc
            r13 = 1
            r0.f1887c = r13     // Catch: java.lang.IllegalArgumentException -> L3bc
            goto L322
        L3bc:
            java.lang.String r1 = "Failed parsing color value: "
            C3.C0993k.g(r1, r12)
            goto L322
        L3c3:
            r18 = r3
            java.lang.String r1 = Fi.i.l(r12)
            r1.getClass()
            int r3 = r1.hashCode()
            switch(r3) {
                case -618561360: goto L40c;
                case -410956671: goto L401;
                case -250518009: goto L3f6;
                case -136074796: goto L3eb;
                case 3016401: goto L3e0;
                case 3556653: goto L3d5;
                default: goto L3d3;
            }
        L3d3:
            r1 = -1
            goto L416
        L3d5:
            java.lang.String r3 = "text"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L3de
            goto L3d3
        L3de:
            r1 = 5
            goto L416
        L3e0:
            java.lang.String r3 = "base"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L3e9
            goto L3d3
        L3e9:
            r1 = 4
            goto L416
        L3eb:
            java.lang.String r3 = "textContainer"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L3f4
            goto L3d3
        L3f4:
            r1 = 3
            goto L416
        L3f6:
            java.lang.String r3 = "delimiter"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L3ff
            goto L3d3
        L3ff:
            r1 = 2
            goto L416
        L401:
            java.lang.String r3 = "container"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L40a
            goto L3d3
        L40a:
            r1 = 1
            goto L416
        L40c:
            java.lang.String r3 = "baseContainer"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L415
            goto L3d3
        L415:
            r1 = 0
        L416:
            switch(r1) {
                case 0: goto L43a;
                case 1: goto L430;
                case 2: goto L427;
                case 3: goto L41d;
                case 4: goto L43a;
                case 5: goto L41d;
                default: goto L419;
            }
        L419:
            r1 = 4
            r3 = 2
            r13 = 3
            goto L443
        L41d:
            C4.g r0 = c(r0)
            r13 = 3
            r0.f1896m = r13
            r1 = 4
        L425:
            r3 = 2
            goto L443
        L427:
            r13 = 3
            C4.g r0 = c(r0)
            r1 = 4
            r0.f1896m = r1
            goto L425
        L430:
            r1 = 4
            r13 = 3
            C4.g r0 = c(r0)
            r15 = 1
            r0.f1896m = r15
            goto L425
        L43a:
            r1 = 4
            r13 = 3
            C4.g r0 = c(r0)
            r3 = 2
            r0.f1896m = r3
        L443:
            r11 = 0
            goto L164
        L446:
            r18 = r3
            r1 = 4
            r3 = 2
            r13 = 3
            java.lang.String r11 = "style"
            java.lang.String r15 = r19.getName()
            boolean r11 = r11.equals(r15)
            if (r11 == 0) goto L443
            C4.g r0 = c(r0)
            r0.l = r12
            goto L443
        L45e:
            r18 = r3
            r1 = 4
            r3 = 2
            r13 = 3
            C4.g r0 = c(r0)
            java.lang.String r11 = "bold"
            boolean r11 = r11.equalsIgnoreCase(r12)
            r0.f1892h = r11
            goto L443
        L470:
            r18 = r3
            r1 = 4
            r3 = 2
            r13 = 3
            java.lang.String r11 = Fi.i.l(r12)
            r11.getClass()
            int r12 = r11.hashCode()
            switch(r12) {
                case -1461280213: goto L4a6;
                case -1026963764: goto L49b;
                case 913457136: goto L490;
                case 1679736913: goto L485;
                default: goto L483;
            }
        L483:
            r11 = -1
            goto L4b0
        L485:
            java.lang.String r12 = "linethrough"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L48e
            goto L483
        L48e:
            r11 = r13
            goto L4b0
        L490:
            java.lang.String r12 = "nolinethrough"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L499
            goto L483
        L499:
            r11 = r3
            goto L4b0
        L49b:
            java.lang.String r12 = "underline"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L4a4
            goto L483
        L4a4:
            r11 = 1
            goto L4b0
        L4a6:
            java.lang.String r12 = "nounderline"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L4af
            goto L483
        L4af:
            r11 = 0
        L4b0:
            switch(r11) {
                case 0: goto L4d0;
                case 1: goto L4c6;
                case 2: goto L4bc;
                case 3: goto L4b4;
                default: goto L4b3;
            }
        L4b3:
            goto L443
        L4b4:
            C4.g r0 = c(r0)
            r15 = 1
            r0.f1890f = r15
            goto L4b3
        L4bc:
            r15 = 1
            C4.g r0 = c(r0)
            r11 = 0
            r0.f1890f = r11
            goto L164
        L4c6:
            r11 = 0
            r15 = 1
            C4.g r0 = c(r0)
            r0.f1891g = r15
            goto L164
        L4d0:
            r11 = 0
            C4.g r0 = c(r0)
            r0.f1891g = r11
            goto L164
        L4d9:
            r18 = r3
            r1 = 4
            r3 = 2
            r13 = 3
            C4.g r0 = c(r0)
            r0.f1903t = r12
            goto L164
        L4e6:
            r18 = r3
            r1 = 4
            r3 = 2
            r13 = 3
            C4.g r0 = c(r0)
            java.lang.String r12 = Fi.i.l(r12)
            r12.getClass()
            int r15 = r12.hashCode()
            switch(r15) {
                case -1364013995: goto L523;
                case 100571: goto L51a;
                case 3317767: goto L511;
                case 108511772: goto L508;
                case 109757538: goto L4ff;
                default: goto L4fd;
            }
        L4fd:
            r12 = -1
            goto L52b
        L4ff:
            boolean r12 = r12.equals(r5)
            if (r12 != 0) goto L506
            goto L4fd
        L506:
            r12 = r1
            goto L52b
        L508:
            boolean r12 = r12.equals(r6)
            if (r12 != 0) goto L50f
            goto L4fd
        L50f:
            r12 = r13
            goto L52b
        L511:
            boolean r12 = r12.equals(r7)
            if (r12 != 0) goto L518
            goto L4fd
        L518:
            r12 = r3
            goto L52b
        L51a:
            boolean r12 = r12.equals(r8)
            if (r12 != 0) goto L521
            goto L4fd
        L521:
            r12 = 1
            goto L52b
        L523:
            boolean r12 = r12.equals(r9)
            if (r12 != 0) goto L52a
            goto L4fd
        L52a:
            r12 = r11
        L52b:
            switch(r12) {
                case 0: goto L537;
                case 1: goto L534;
                case 2: goto L531;
                case 3: goto L534;
                case 4: goto L531;
                default: goto L52e;
            }
        L52e:
            r12 = r16
            goto L53a
        L531:
            android.text.Layout$Alignment r16 = android.text.Layout.Alignment.ALIGN_NORMAL
            goto L52e
        L534:
            android.text.Layout$Alignment r16 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            goto L52e
        L537:
            android.text.Layout$Alignment r16 = android.text.Layout.Alignment.ALIGN_CENTER
            goto L52e
        L53a:
            r0.f1898o = r12
            goto L164
        L53e:
            r18 = r3
            r1 = 4
            r3 = 2
            r13 = 3
            C4.g r0 = c(r0)
            r0.f1885a = r12
            goto L164
        L54b:
            r18 = r3
            r1 = 4
            r3 = 2
            r13 = 3
            C4.g r0 = c(r0)
            r0.f1904u = r12
            goto L164
        L558:
            r18 = r3
            r1 = 4
            r3 = 2
            r13 = 3
            C4.g r0 = c(r0)
            java.lang.String r15 = "italic"
            boolean r12 = r15.equalsIgnoreCase(r12)
            r0.f1893i = r12
            goto L164
        L56b:
            int r14 = r14 + 1
            r1 = r19
            r3 = r18
            goto L1a
        L573:
            return r0
    }

    public static long k(java.lang.String r13, C4.d.a r14) throws p450w4.j {
            r0 = 4
            r1 = 3
            java.util.regex.Pattern r2 = C4.d.f1860b
            java.util.regex.Matcher r2 = r2.matcher(r13)
            boolean r3 = r2.matches()
            r4 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            r6 = 2
            r7 = 1
            if (r3 == 0) goto L7b
            java.lang.String r13 = r2.group(r7)
            r13.getClass()
            long r7 = java.lang.Long.parseLong(r13)
            r9 = 3600(0xe10, double:1.7786E-320)
            long r7 = r7 * r9
            double r7 = (double) r7
            java.lang.String r13 = r2.group(r6)
            r13.getClass()
            long r9 = java.lang.Long.parseLong(r13)
            r11 = 60
            long r9 = r9 * r11
            double r9 = (double) r9
            double r7 = r7 + r9
            java.lang.String r13 = r2.group(r1)
            r13.getClass()
            long r9 = java.lang.Long.parseLong(r13)
            double r9 = (double) r9
            double r7 = r7 + r9
            java.lang.String r13 = r2.group(r0)
            r0 = 0
            if (r13 == 0) goto L4e
            double r9 = java.lang.Double.parseDouble(r13)
            goto L4f
        L4e:
            r9 = r0
        L4f:
            double r7 = r7 + r9
            r13 = 5
            java.lang.String r13 = r2.group(r13)
            if (r13 == 0) goto L61
            long r9 = java.lang.Long.parseLong(r13)
            float r13 = (float) r9
            float r3 = r14.f1869a
            float r13 = r13 / r3
            double r9 = (double) r13
            goto L62
        L61:
            r9 = r0
        L62:
            double r7 = r7 + r9
            r13 = 6
            java.lang.String r13 = r2.group(r13)
            if (r13 == 0) goto L77
            long r0 = java.lang.Long.parseLong(r13)
            double r0 = (double) r0
            int r13 = r14.f1870b
            double r2 = (double) r13
            double r0 = r0 / r2
            float r13 = r14.f1869a
            double r13 = (double) r13
            double r0 = r0 / r13
        L77:
            double r7 = r7 + r0
            double r7 = r7 * r4
            long r13 = (long) r7
            return r13
        L7b:
            java.util.regex.Pattern r2 = C4.d.f1861c
            java.util.regex.Matcher r2 = r2.matcher(r13)
            boolean r3 = r2.matches()
            if (r3 == 0) goto Lf7
            java.lang.String r13 = r2.group(r7)
            r13.getClass()
            double r8 = java.lang.Double.parseDouble(r13)
            java.lang.String r13 = r2.group(r6)
            r13.getClass()
            r2 = -1
            int r3 = r13.hashCode()
            switch(r3) {
                case 102: goto Lcd;
                case 104: goto Lc2;
                case 109: goto Lb7;
                case 116: goto Lac;
                case 3494: goto La3;
                default: goto La1;
            }
        La1:
            r0 = r2
            goto Ld7
        La3:
            java.lang.String r1 = "ms"
            boolean r13 = r13.equals(r1)
            if (r13 != 0) goto Ld7
            goto La1
        Lac:
            java.lang.String r0 = "t"
            boolean r13 = r13.equals(r0)
            if (r13 != 0) goto Lb5
            goto La1
        Lb5:
            r0 = r1
            goto Ld7
        Lb7:
            java.lang.String r0 = "m"
            boolean r13 = r13.equals(r0)
            if (r13 != 0) goto Lc0
            goto La1
        Lc0:
            r0 = r6
            goto Ld7
        Lc2:
            java.lang.String r0 = "h"
            boolean r13 = r13.equals(r0)
            if (r13 != 0) goto Lcb
            goto La1
        Lcb:
            r0 = r7
            goto Ld7
        Lcd:
            java.lang.String r0 = "f"
            boolean r13 = r13.equals(r0)
            if (r13 != 0) goto Ld6
            goto La1
        Ld6:
            r0 = 0
        Ld7:
            switch(r0) {
                case 0: goto Lf0;
                case 1: goto Lea;
                case 2: goto Le6;
                case 3: goto Le2;
                case 4: goto Ldb;
                default: goto Lda;
            }
        Lda:
            goto Lf4
        Ldb:
            r13 = 4652007308841189376(0x408f400000000000, double:1000.0)
        Le0:
            double r8 = r8 / r13
            goto Lf4
        Le2:
            int r13 = r14.f1871c
            double r13 = (double) r13
            goto Le0
        Le6:
            r13 = 4633641066610819072(0x404e000000000000, double:60.0)
        Le8:
            double r8 = r8 * r13
            goto Lf4
        Lea:
            r13 = 4660134898793709568(0x40ac200000000000, double:3600.0)
            goto Le8
        Lf0:
            float r13 = r14.f1869a
            double r13 = (double) r13
            goto Le0
        Lf4:
            double r8 = r8 * r4
            long r13 = (long) r8
            return r13
        Lf7:
            w4.j r14 = new w4.j
            java.lang.String r0 = "Malformed time expression: "
            java.lang.String r13 = A.b.e(r0, r13)
            r14.<init>(r13)
            throw r14
    }

    public static C4.d.b l(org.xmlpull.v1.XmlPullParser r4) {
            java.lang.String r0 = "extent"
            java.lang.String r4 = C3.o0.a(r4, r0)
            r0 = 0
            if (r4 != 0) goto La
            return r0
        La:
            java.util.regex.Pattern r1 = C4.d.f1865g
            java.util.regex.Matcher r1 = r1.matcher(r4)
            boolean r2 = r1.matches()
            if (r2 != 0) goto L20
            java.lang.String r1 = "Ignoring non-pixel tts extent: "
            java.lang.String r4 = r1.concat(r4)
            C3.C1005x.g(r4)
            return r0
        L20:
            r2 = 1
            java.lang.String r2 = r1.group(r2)     // Catch: java.lang.NumberFormatException -> L3e
            r2.getClass()     // Catch: java.lang.NumberFormatException -> L3e
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.NumberFormatException -> L3e
            r3 = 2
            java.lang.String r1 = r1.group(r3)     // Catch: java.lang.NumberFormatException -> L3e
            r1.getClass()     // Catch: java.lang.NumberFormatException -> L3e
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L3e
            C4.d$b r3 = new C4.d$b     // Catch: java.lang.NumberFormatException -> L3e
            r3.<init>(r2, r1)     // Catch: java.lang.NumberFormatException -> L3e
            return r3
        L3e:
            java.lang.String r1 = "Ignoring malformed tts extent: "
            java.lang.String r4 = r1.concat(r4)
            C3.C1005x.g(r4)
            return r0
    }

    @Override // p450w4.n
    public final p450w4.h a(byte[] r20, int r21, int r22) {
            r19 = this;
            r0 = r19
            org.xmlpull.v1.XmlPullParserFactory r0 = r0.f1868a     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            org.xmlpull.v1.XmlPullParser r1 = r0.newPullParser()     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            java.util.HashMap r2 = new java.util.HashMap     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            r2.<init>()     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            java.util.HashMap r5 = new java.util.HashMap     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            r5.<init>()     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            java.util.HashMap r6 = new java.util.HashMap     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            r6.<init>()     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            java.lang.String r0 = ""
            C4.e r7 = new C4.e     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            java.lang.String r8 = ""
            r12 = -2147483648(0xffffffff80000000, float:-0.0)
            r13 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r14 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r15 = -2147483648(0xffffffff80000000, float:-0.0)
            r16 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r17 = -2147483648(0xffffffff80000000, float:-0.0)
            r9 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r10 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r11 = -2147483648(0xffffffff80000000, float:-0.0)
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            r5.put(r0, r7)     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            r3 = r20
            r4 = r21
            r7 = r22
            r0.<init>(r3, r4, r7)     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            r3 = 0
            r1.setInput(r0, r3)     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            java.util.ArrayDeque r7 = new java.util.ArrayDeque     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            r7.<init>()     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            int r0 = r1.getEventType()     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            C4.d$a r4 = C4.d.f1867i     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            r8 = 15
            r9 = 0
            r10 = r9
            r9 = r8
            r8 = r3
        L5a:
            r11 = 1
            if (r0 == r11) goto L12b
            java.lang.Object r11 = r7.peek()     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            C4.c r11 = (C4.c) r11     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            r12 = 3
            r13 = 2
            if (r10 != 0) goto L119
            java.lang.String r14 = r1.getName()     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            java.lang.String r15 = "tt"
            if (r0 != r13) goto Ldc
            boolean r0 = r15.equals(r14)     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            if (r0 == 0) goto L81
            C4.d$a r4 = g(r1)     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            int r9 = e(r1)     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            C4.d$b r3 = l(r1)     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
        L81:
            r18 = r4
            r4 = r3
            r3 = r9
            r9 = r18
            boolean r0 = d(r14)     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            if (r0 != 0) goto Laf
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            r0.<init>()     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            java.lang.String r11 = "Ignoring unsupported tag: "
            r0.append(r11)     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            java.lang.String r11 = r1.getName()     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            r0.append(r11)     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            C3.C1005x.f(r0)     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
        La5:
            int r10 = r10 + 1
        La7:
            r18 = r9
            r9 = r3
            r3 = r4
            r4 = r18
            goto L122
        Laf:
            java.lang.String r0 = "head"
            boolean r0 = r0.equals(r14)     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            if (r0 == 0) goto Lbb
            h(r1, r2, r3, r4, r5, r6)     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            goto La7
        Lbb:
            C4.c r0 = i(r1, r11, r5, r9)     // Catch: p450w4.j -> Ld5 java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            r7.push(r0)     // Catch: p450w4.j -> Ld5 java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            if (r11 == 0) goto La7
            java.util.ArrayList r12 = r11.f1859m     // Catch: p450w4.j -> Ld5 java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            if (r12 != 0) goto Lcf
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch: p450w4.j -> Ld5 java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            r12.<init>()     // Catch: p450w4.j -> Ld5 java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            r11.f1859m = r12     // Catch: p450w4.j -> Ld5 java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
        Lcf:
            java.util.ArrayList r11 = r11.f1859m     // Catch: p450w4.j -> Ld5 java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            r11.add(r0)     // Catch: p450w4.j -> Ld5 java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            goto La7
        Ld5:
            r0 = move-exception
            java.lang.String r11 = "Suppressing parser error"
            C3.C1005x.h(r11, r0)     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            goto La5
        Ldc:
            r13 = 4
            if (r0 != r13) goto Lfb
            r11.getClass()     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            java.lang.String r0 = r1.getText()     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            C4.c r0 = C4.c.a(r0)     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            java.util.ArrayList r12 = r11.f1859m     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            if (r12 != 0) goto Lf5
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            r12.<init>()     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            r11.f1859m = r12     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
        Lf5:
            java.util.ArrayList r11 = r11.f1859m     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            r11.add(r0)     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            goto L122
        Lfb:
            if (r0 != r12) goto L122
            java.lang.String r0 = r1.getName()     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            boolean r0 = r0.equals(r15)     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            if (r0 == 0) goto L115
            C4.h r8 = new C4.h     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            java.lang.Object r0 = r7.peek()     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            C4.c r0 = (C4.c) r0     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            r0.getClass()     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            r8.<init>(r0, r2, r5, r6)     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
        L115:
            r7.pop()     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            goto L122
        L119:
            if (r0 != r13) goto L11e
            int r10 = r10 + 1
            goto L122
        L11e:
            if (r0 != r12) goto L122
            int r10 = r10 + (-1)
        L122:
            r1.next()     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            int r0 = r1.getEventType()     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            goto L5a
        L12b:
            r8.getClass()     // Catch: java.io.IOException -> L12f org.xmlpull.v1.XmlPullParserException -> L138
            return r8
        L12f:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Unexpected error when reading input."
            r1.<init>(r2, r0)
            throw r1
        L138:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Unable to decode source"
            r1.<init>(r2, r0)
            throw r1
    }

    @Override // p450w4.n
    public final void b(byte[] r1, int r2, int r3, w4.n.b r4, C3.InterfaceC0997o<p450w4.c> r5) {
            r0 = this;
            w4.h r0 = r0.a(r1, r2, r3)
            p450w4.f.b(r0, r4, r5)
            return
    }
}
