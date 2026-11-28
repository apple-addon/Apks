package F4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.regex.Pattern f3846a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.regex.Pattern f3847b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.Map<java.lang.String, java.lang.Integer> f3848c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.Map<java.lang.String, java.lang.Integer> f3849d = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final F4.e f3850c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final F4.f.b f3851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3852b;

        static {
                F4.e r0 = new F4.e
                r0.<init>()
                F4.f.a.f3850c = r0
                return
        }

        public a(F4.f.b r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f3851a = r1
                r0.f3852b = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f3853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3854b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f3855c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.Set<java.lang.String> f3856d;

        public b(java.lang.String r1, int r2, java.lang.String r3, java.util.Set<java.lang.String> r4) {
                r0 = this;
                r0.<init>()
                r0.f3854b = r2
                r0.f3853a = r1
                r0.f3855c = r3
                r0.f3856d = r4
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements java.lang.Comparable<F4.f.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final F4.c f3858b;

        public c(int r1, F4.c r2) {
                r0 = this;
                r0.<init>()
                r0.f3857a = r1
                r0.f3858b = r2
                return
        }

        @Override // java.lang.Comparable
        public final int compareTo(F4.f.c r1) {
                r0 = this;
                F4.f$c r1 = (F4.f.c) r1
                int r0 = r0.f3857a
                int r1 = r1.f3857a
                int r0 = java.lang.Integer.compare(r0, r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f3859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f3860b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.CharSequence f3861c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3862d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f3863e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3864f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f3865g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f3866h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f3867i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f3868j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f3869k;

        public d() {
                r2 = this;
                r2.<init>()
                r0 = 0
                r2.f3859a = r0
                r2.f3860b = r0
                r0 = 2
                r2.f3862d = r0
                r0 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
                r2.f3863e = r0
                r1 = 1
                r2.f3864f = r1
                r1 = 0
                r2.f3865g = r1
                r2.f3866h = r0
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2.f3867i = r0
                r1 = 1065353216(0x3f800000, float:1.0)
                r2.f3868j = r1
                r2.f3869k = r0
                return
        }

        public final B3.a.C0012a a() {
                r13 = this;
                float r0 = r13.f3866h
                r1 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
                int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                r3 = 0
                r4 = 1056964608(0x3f000000, float:0.5)
                r5 = 1065353216(0x3f800000, float:1.0)
                r6 = 5
                r7 = 4
                if (r2 == 0) goto L11
                goto L1c
            L11:
                int r0 = r13.f3862d
                if (r0 == r7) goto L1b
                if (r0 == r6) goto L19
                r0 = r4
                goto L1c
            L19:
                r0 = r5
                goto L1c
            L1b:
                r0 = r3
            L1c:
                int r2 = r13.f3867i
                r8 = -2147483648(0xffffffff80000000, float:-0.0)
                r9 = 3
                r10 = 2
                r11 = 1
                if (r2 == r8) goto L26
                goto L35
            L26:
                int r2 = r13.f3862d
                if (r2 == r11) goto L34
                if (r2 == r9) goto L32
                if (r2 == r7) goto L34
                if (r2 == r6) goto L32
                r2 = r11
                goto L35
            L32:
                r2 = r10
                goto L35
            L34:
                r2 = 0
            L35:
                B3.a$a r8 = new B3.a$a
                r8.<init>()
                int r12 = r13.f3862d
                if (r12 == r11) goto L53
                if (r12 == r10) goto L50
                if (r12 == r9) goto L4d
                if (r12 == r7) goto L53
                if (r12 == r6) goto L4d
                java.lang.String r6 = "Unknown textAlignment: "
                A3.f.f(r12, r6)
                r6 = 0
                goto L55
            L4d:
                android.text.Layout$Alignment r6 = android.text.Layout.Alignment.ALIGN_OPPOSITE
                goto L55
            L50:
                android.text.Layout$Alignment r6 = android.text.Layout.Alignment.ALIGN_CENTER
                goto L55
            L53:
                android.text.Layout$Alignment r6 = android.text.Layout.Alignment.ALIGN_NORMAL
            L55:
                r8.f853c = r6
                float r6 = r13.f3863e
                int r7 = r13.f3864f
                int r9 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                if (r9 == 0) goto L6b
                if (r7 != 0) goto L6b
                int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                if (r3 < 0) goto L69
                int r3 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
                if (r3 <= 0) goto L6b
            L69:
                r1 = r5
                goto L72
            L6b:
                if (r9 == 0) goto L6f
                r1 = r6
                goto L72
            L6f:
                if (r7 != 0) goto L72
                goto L69
            L72:
                r8.f855e = r1
                r8.f856f = r7
                int r1 = r13.f3865g
                r8.f857g = r1
                r8.f858h = r0
                r8.f859i = r2
                float r1 = r13.f3868j
                if (r2 == 0) goto L9d
                if (r2 == r11) goto L91
                if (r2 != r10) goto L87
                goto L9f
            L87:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = java.lang.String.valueOf(r2)
                r13.<init>(r0)
                throw r13
            L91:
                int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                r3 = 1073741824(0x40000000, float:2.0)
                if (r2 > 0) goto L99
                float r0 = r0 * r3
                goto L9f
            L99:
                float r5 = r5 - r0
                float r0 = r5 * r3
                goto L9f
            L9d:
                float r0 = r5 - r0
            L9f:
                float r0 = java.lang.Math.min(r1, r0)
                r8.l = r0
                int r0 = r13.f3869k
                r8.f865p = r0
                java.lang.CharSequence r13 = r13.f3861c
                if (r13 == 0) goto Lb0
                r8.b(r13)
            Lb0:
                return r8
        }
    }

    static {
            java.lang.String r0 = "^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*+)?$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            F4.f.f3846a = r0
            java.lang.String r0 = "(\\S+?):(\\S+)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            F4.f.f3847b = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1 = 255(0xff, float:3.57E-43)
            int r2 = android.graphics.Color.rgb(r1, r1, r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r3 = "white"
            r0.put(r3, r2)
            r2 = 0
            int r3 = android.graphics.Color.rgb(r2, r1, r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "lime"
            r0.put(r4, r3)
            int r3 = android.graphics.Color.rgb(r2, r1, r1)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "cyan"
            r0.put(r4, r3)
            int r3 = android.graphics.Color.rgb(r1, r2, r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "red"
            r0.put(r4, r3)
            int r3 = android.graphics.Color.rgb(r1, r1, r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "yellow"
            r0.put(r4, r3)
            int r3 = android.graphics.Color.rgb(r1, r2, r1)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "magenta"
            r0.put(r4, r3)
            int r3 = android.graphics.Color.rgb(r2, r2, r1)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "blue"
            r0.put(r4, r3)
            int r3 = android.graphics.Color.rgb(r2, r2, r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "black"
            r0.put(r4, r3)
            java.util.Map r0 = java.util.Collections.unmodifiableMap(r0)
            F4.f.f3848c = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            int r3 = android.graphics.Color.rgb(r1, r1, r1)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "bg_white"
            r0.put(r4, r3)
            int r3 = android.graphics.Color.rgb(r2, r1, r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "bg_lime"
            r0.put(r4, r3)
            int r3 = android.graphics.Color.rgb(r2, r1, r1)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "bg_cyan"
            r0.put(r4, r3)
            int r3 = android.graphics.Color.rgb(r1, r2, r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "bg_red"
            r0.put(r4, r3)
            int r3 = android.graphics.Color.rgb(r1, r1, r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "bg_yellow"
            r0.put(r4, r3)
            int r3 = android.graphics.Color.rgb(r1, r2, r1)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "bg_magenta"
            r0.put(r4, r3)
            int r1 = android.graphics.Color.rgb(r2, r2, r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r3 = "bg_blue"
            r0.put(r3, r1)
            int r1 = android.graphics.Color.rgb(r2, r2, r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "bg_black"
            r0.put(r2, r1)
            java.util.Map r0 = java.util.Collections.unmodifiableMap(r0)
            F4.f.f3849d = r0
            return
    }

    public static void a(java.lang.String r19, F4.f.b r20, java.util.List<F4.f.a> r21, android.text.SpannableStringBuilder r22, java.util.List<F4.c> r23) {
            r0 = r19
            r1 = r20
            r2 = r22
            r3 = r23
            int r5 = r1.f3854b
            int r6 = r2.length()
            java.lang.String r7 = r1.f3853a
            r7.getClass()
            r8 = 2
            r9 = -1
            r12 = 33
            int r13 = r7.hashCode()
            switch(r13) {
                case 0: goto L6e;
                case 98: goto L63;
                case 99: goto L58;
                case 105: goto L4d;
                case 117: goto L42;
                case 118: goto L37;
                case 3314158: goto L2c;
                case 3511770: goto L21;
                default: goto L1e;
            }
        L1e:
            r7 = r9
            goto L78
        L21:
            java.lang.String r13 = "ruby"
            boolean r7 = r7.equals(r13)
            if (r7 != 0) goto L2a
            goto L1e
        L2a:
            r7 = 7
            goto L78
        L2c:
            java.lang.String r13 = "lang"
            boolean r7 = r7.equals(r13)
            if (r7 != 0) goto L35
            goto L1e
        L35:
            r7 = 6
            goto L78
        L37:
            java.lang.String r13 = "v"
            boolean r7 = r7.equals(r13)
            if (r7 != 0) goto L40
            goto L1e
        L40:
            r7 = 5
            goto L78
        L42:
            java.lang.String r13 = "u"
            boolean r7 = r7.equals(r13)
            if (r7 != 0) goto L4b
            goto L1e
        L4b:
            r7 = 4
            goto L78
        L4d:
            java.lang.String r13 = "i"
            boolean r7 = r7.equals(r13)
            if (r7 != 0) goto L56
            goto L1e
        L56:
            r7 = 3
            goto L78
        L58:
            java.lang.String r13 = "c"
            boolean r7 = r7.equals(r13)
            if (r7 != 0) goto L61
            goto L1e
        L61:
            r7 = r8
            goto L78
        L63:
            java.lang.String r13 = "b"
            boolean r7 = r7.equals(r13)
            if (r7 != 0) goto L6c
            goto L1e
        L6c:
            r7 = 1
            goto L78
        L6e:
            java.lang.String r13 = ""
            boolean r7 = r7.equals(r13)
            if (r7 != 0) goto L77
            goto L1e
        L77:
            r7 = 0
        L78:
            switch(r7) {
                case 0: goto L16b;
                case 1: goto L15f;
                case 2: goto L115;
                case 3: goto L10a;
                case 4: goto Lff;
                case 5: goto Lf2;
                case 6: goto L16b;
                case 7: goto L7d;
                default: goto L7b;
            }
        L7b:
            goto L260
        L7d:
            int r7 = c(r3, r0, r1)
            java.util.ArrayList r13 = new java.util.ArrayList
            int r14 = r21.size()
            r13.<init>(r14)
            r14 = r21
            r13.addAll(r14)
            F4.e r14 = F4.f.a.f3850c
            java.util.Collections.sort(r13, r14)
            int r14 = r1.f3854b
            r15 = 0
            r16 = 0
        L99:
            int r10 = r13.size()
            if (r15 >= r10) goto L16b
            java.lang.Object r10 = r13.get(r15)
            F4.f$a r10 = (F4.f.a) r10
            F4.f$b r10 = r10.f3851a
            java.lang.String r10 = r10.f3853a
            java.lang.String r4 = "rt"
            boolean r4 = r4.equals(r10)
            if (r4 != 0) goto Lb4
            r18 = 1
            goto Lee
        Lb4:
            java.lang.Object r4 = r13.get(r15)
            F4.f$a r4 = (F4.f.a) r4
            F4.f$b r10 = r4.f3851a
            int r10 = c(r3, r0, r10)
            if (r10 == r9) goto Lc3
            goto Lc8
        Lc3:
            if (r7 == r9) goto Lc7
            r10 = r7
            goto Lc8
        Lc7:
            r10 = 1
        Lc8:
            F4.f$b r9 = r4.f3851a
            int r9 = r9.f3854b
            int r9 = r9 - r16
            int r4 = r4.f3852b
            int r4 = r4 - r16
            java.lang.CharSequence r17 = r2.subSequence(r9, r4)
            r2.delete(r9, r4)
            B3.g r4 = new B3.g
            r18 = 1
            java.lang.String r11 = r17.toString()
            r4.<init>(r11, r10)
            r2.setSpan(r4, r14, r9, r12)
            int r4 = r17.length()
            int r16 = r4 + r16
            r14 = r9
        Lee:
            int r15 = r15 + 1
            r9 = -1
            goto L99
        Lf2:
            r18 = 1
            B3.j r4 = new B3.j
            java.lang.String r7 = r1.f3855c
            r4.<init>(r7)
            r2.setSpan(r4, r5, r6, r12)
            goto L16b
        Lff:
            r18 = 1
            android.text.style.UnderlineSpan r4 = new android.text.style.UnderlineSpan
            r4.<init>()
            r2.setSpan(r4, r5, r6, r12)
            goto L16b
        L10a:
            r18 = 1
            android.text.style.StyleSpan r4 = new android.text.style.StyleSpan
            r4.<init>(r8)
            r2.setSpan(r4, r5, r6, r12)
            goto L16b
        L115:
            r18 = 1
            java.util.Set<java.lang.String> r4 = r1.f3856d
            java.util.Iterator r4 = r4.iterator()
        L11d:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L16b
            java.lang.Object r7 = r4.next()
            java.lang.String r7 = (java.lang.String) r7
            java.util.Map<java.lang.String, java.lang.Integer> r9 = F4.f.f3848c
            boolean r10 = r9.containsKey(r7)
            if (r10 == 0) goto L144
            java.lang.Object r7 = r9.get(r7)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            android.text.style.ForegroundColorSpan r9 = new android.text.style.ForegroundColorSpan
            r9.<init>(r7)
            r2.setSpan(r9, r5, r6, r12)
            goto L11d
        L144:
            java.util.Map<java.lang.String, java.lang.Integer> r9 = F4.f.f3849d
            boolean r10 = r9.containsKey(r7)
            if (r10 == 0) goto L11d
            java.lang.Object r7 = r9.get(r7)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            android.text.style.BackgroundColorSpan r9 = new android.text.style.BackgroundColorSpan
            r9.<init>(r7)
            r2.setSpan(r9, r5, r6, r12)
            goto L11d
        L15f:
            r18 = 1
            android.text.style.StyleSpan r4 = new android.text.style.StyleSpan
            r7 = r18
            r4.<init>(r7)
            r2.setSpan(r4, r5, r6, r12)
        L16b:
            java.util.ArrayList r0 = b(r3, r0, r1)
            r1 = 0
        L170:
            int r3 = r0.size()
            if (r1 >= r3) goto L260
            java.lang.Object r3 = r0.get(r1)
            F4.f$c r3 = (F4.f.c) r3
            F4.c r3 = r3.f3858b
            int r4 = r3.l
            r7 = -1
            if (r4 != r7) goto L18a
            int r9 = r3.f3838m
            if (r9 != r7) goto L18a
            r4 = -1
        L188:
            r7 = -1
            goto L19a
        L18a:
            r7 = 1
            if (r4 != r7) goto L18f
            r4 = r7
            goto L190
        L18f:
            r4 = 0
        L190:
            int r9 = r3.f3838m
            if (r9 != r7) goto L196
            r7 = r8
            goto L197
        L196:
            r7 = 0
        L197:
            r7 = r7 | r4
            r4 = r7
            goto L188
        L19a:
            if (r4 == r7) goto L1c1
            android.text.style.StyleSpan r4 = new android.text.style.StyleSpan
            int r9 = r3.l
            if (r9 != r7) goto L1a9
            int r10 = r3.f3838m
            if (r10 != r7) goto L1a9
            r9 = r7
            r10 = 1
            goto L1ba
        L1a9:
            r10 = 1
            if (r9 != r10) goto L1af
            r18 = r10
            goto L1b1
        L1af:
            r18 = 0
        L1b1:
            int r9 = r3.f3838m
            if (r9 != r10) goto L1b7
            r9 = r8
            goto L1b8
        L1b7:
            r9 = 0
        L1b8:
            r9 = r18 | r9
        L1ba:
            r4.<init>(r9)
            B3.h.f(r2, r4, r5, r6)
            goto L1c2
        L1c1:
            r10 = 1
        L1c2:
            int r4 = r3.f3836j
            if (r4 != r10) goto L1ce
            android.text.style.StrikethroughSpan r4 = new android.text.style.StrikethroughSpan
            r4.<init>()
            r2.setSpan(r4, r5, r6, r12)
        L1ce:
            int r4 = r3.f3837k
            if (r4 != r10) goto L1da
            android.text.style.UnderlineSpan r4 = new android.text.style.UnderlineSpan
            r4.<init>()
            r2.setSpan(r4, r5, r6, r12)
        L1da:
            boolean r4 = r3.f3833g
            if (r4 == 0) goto L1f5
            android.text.style.ForegroundColorSpan r4 = new android.text.style.ForegroundColorSpan
            boolean r9 = r3.f3833g
            if (r9 == 0) goto L1ed
            int r9 = r3.f3832f
            r4.<init>(r9)
            B3.h.f(r2, r4, r5, r6)
            goto L1f5
        L1ed:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Font color not defined"
            r0.<init>(r1)
            throw r0
        L1f5:
            boolean r4 = r3.f3835i
            if (r4 == 0) goto L210
            android.text.style.BackgroundColorSpan r4 = new android.text.style.BackgroundColorSpan
            boolean r9 = r3.f3835i
            if (r9 == 0) goto L208
            int r9 = r3.f3834h
            r4.<init>(r9)
            B3.h.f(r2, r4, r5, r6)
            goto L210
        L208:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Background color not defined."
            r0.<init>(r1)
            throw r0
        L210:
            java.lang.String r4 = r3.f3831e
            if (r4 == 0) goto L21e
            android.text.style.TypefaceSpan r4 = new android.text.style.TypefaceSpan
            java.lang.String r9 = r3.f3831e
            r4.<init>(r9)
            B3.h.f(r2, r4, r5, r6)
        L21e:
            int r4 = r3.f3839n
            r10 = 1
            if (r4 == r10) goto L244
            if (r4 == r8) goto L238
            r9 = 3
            if (r4 == r9) goto L22a
        L228:
            r11 = 1
            goto L251
        L22a:
            android.text.style.RelativeSizeSpan r4 = new android.text.style.RelativeSizeSpan
            float r10 = r3.f3840o
            r11 = 1120403456(0x42c80000, float:100.0)
            float r10 = r10 / r11
            r4.<init>(r10)
            B3.h.f(r2, r4, r5, r6)
            goto L228
        L238:
            r9 = 3
            android.text.style.RelativeSizeSpan r4 = new android.text.style.RelativeSizeSpan
            float r10 = r3.f3840o
            r4.<init>(r10)
            B3.h.f(r2, r4, r5, r6)
            goto L228
        L244:
            r9 = 3
            android.text.style.AbsoluteSizeSpan r4 = new android.text.style.AbsoluteSizeSpan
            float r10 = r3.f3840o
            int r10 = (int) r10
            r11 = 1
            r4.<init>(r10, r11)
            B3.h.f(r2, r4, r5, r6)
        L251:
            boolean r3 = r3.f3842q
            if (r3 == 0) goto L25d
            B3.e r3 = new B3.e
            r3.<init>()
            r2.setSpan(r3, r5, r6, r12)
        L25d:
            int r1 = r1 + r11
            goto L170
        L260:
            return
    }

    public static java.util.ArrayList b(java.util.List r8, java.lang.String r9, F4.f.b r10) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            r2 = r1
        L7:
            int r3 = r8.size()
            if (r2 >= r3) goto L77
            java.lang.Object r3 = r8.get(r2)
            F4.c r3 = (F4.c) r3
            java.lang.String r4 = r10.f3853a
            java.lang.String r5 = r3.f3827a
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L3a
            java.lang.String r5 = r3.f3828b
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L3a
            java.util.Set<java.lang.String> r5 = r3.f3829c
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L3a
            java.lang.String r5 = r3.f3830d
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L3a
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            goto L6a
        L3a:
            java.lang.String r5 = r3.f3827a
            r6 = 1073741824(0x40000000, float:2.0)
            int r5 = F4.c.a(r1, r5, r9, r6)
            java.lang.String r6 = r3.f3828b
            r7 = 2
            int r4 = F4.c.a(r5, r6, r4, r7)
            java.lang.String r5 = r3.f3830d
            java.lang.String r6 = r10.f3855c
            r7 = 4
            int r4 = F4.c.a(r4, r5, r6, r7)
            r5 = -1
            if (r4 == r5) goto L69
            java.util.Set<java.lang.String> r5 = r3.f3829c
            java.util.Set<java.lang.String> r6 = r10.f3856d
            boolean r5 = r6.containsAll(r5)
            if (r5 != 0) goto L60
            goto L69
        L60:
            java.util.Set<java.lang.String> r5 = r3.f3829c
            int r5 = r5.size()
            int r5 = r5 * r7
            int r4 = r4 + r5
            goto L6a
        L69:
            r4 = r1
        L6a:
            if (r4 <= 0) goto L74
            F4.f$c r5 = new F4.f$c
            r5.<init>(r4, r3)
            r0.add(r5)
        L74:
            int r2 = r2 + 1
            goto L7
        L77:
            java.util.Collections.sort(r0)
            return r0
    }

    public static int c(java.util.List<F4.c> r1, java.lang.String r2, F4.f.b r3) {
            java.util.ArrayList r1 = b(r1, r2, r3)
            r2 = 0
        L5:
            int r3 = r1.size()
            r0 = -1
            if (r2 >= r3) goto L1c
            java.lang.Object r3 = r1.get(r2)
            F4.f$c r3 = (F4.f.c) r3
            F4.c r3 = r3.f3858b
            int r3 = r3.f3841p
            if (r3 == r0) goto L19
            return r3
        L19:
            int r2 = r2 + 1
            goto L5
        L1c:
            return r0
    }

    public static F4.d d(java.lang.String r7, java.util.regex.Matcher r8, C3.K r9, java.util.ArrayList r10) {
            F4.f$d r0 = new F4.f$d
            r0.<init>()
            r1 = 1
            java.lang.String r1 = r8.group(r1)     // Catch: java.lang.IllegalArgumentException -> L75
            r1.getClass()     // Catch: java.lang.IllegalArgumentException -> L75
            long r1 = F4.h.c(r1)     // Catch: java.lang.IllegalArgumentException -> L75
            r0.f3859a = r1     // Catch: java.lang.IllegalArgumentException -> L75
            r1 = 2
            java.lang.String r1 = r8.group(r1)     // Catch: java.lang.IllegalArgumentException -> L75
            r1.getClass()     // Catch: java.lang.IllegalArgumentException -> L75
            long r1 = F4.h.c(r1)     // Catch: java.lang.IllegalArgumentException -> L75
            r0.f3860b = r1     // Catch: java.lang.IllegalArgumentException -> L75
            r1 = 3
            java.lang.String r8 = r8.group(r1)
            r8.getClass()
            e(r8, r0)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r9.getClass()
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r1 = r9.n(r1)
        L3a:
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L59
            int r2 = r8.length()
            if (r2 <= 0) goto L4b
            java.lang.String r2 = "\n"
            r8.append(r2)
        L4b:
            java.lang.String r1 = r1.trim()
            r8.append(r1)
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r1 = r9.n(r1)
            goto L3a
        L59:
            java.lang.String r8 = r8.toString()
            android.text.SpannedString r7 = f(r7, r8, r10)
            r0.f3861c = r7
            F4.d r1 = new F4.d
            B3.a$a r7 = r0.a()
            B3.a r2 = r7.a()
            long r3 = r0.f3859a
            long r5 = r0.f3860b
            r1.<init>(r2, r3, r5)
            return r1
        L75:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "Skipping cue with bad header: "
            r7.<init>(r9)
            java.lang.String r8 = r8.group()
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            C3.C1005x.g(r7)
            r7 = 0
            return r7
    }

    public static void e(java.lang.String r18, F4.f.d r19) {
            r0 = r19
            java.lang.String r1 = "start"
            java.lang.String r2 = "end"
            java.lang.String r3 = "middle"
            java.lang.String r4 = "center"
            r6 = 4
            r7 = 3
            r8 = 0
            r9 = -1
            r10 = 2
            r11 = 1
            java.util.regex.Pattern r12 = F4.f.f3847b
            r13 = r18
            java.util.regex.Matcher r12 = r12.matcher(r13)
        L18:
            boolean r13 = r12.find()
            if (r13 == 0) goto L18a
            java.lang.String r13 = r12.group(r11)
            r13.getClass()
            java.lang.String r14 = r12.group(r10)
            r14.getClass()
            java.lang.String r15 = "line"
            boolean r15 = r15.equals(r13)     // Catch: java.lang.NumberFormatException -> L173
            if (r15 == 0) goto L38
            g(r14, r0)     // Catch: java.lang.NumberFormatException -> L173
            goto L18
        L38:
            java.lang.String r15 = "align"
            boolean r15 = r15.equals(r13)     // Catch: java.lang.NumberFormatException -> L173
            if (r15 == 0) goto L9b
            int r13 = r14.hashCode()
            switch(r13) {
                case -1364013995: goto L7a;
                case -1074341483: goto L71;
                case 100571: goto L68;
                case 3317767: goto L5d;
                case 108511772: goto L52;
                case 109757538: goto L49;
                default: goto L47;
            }
        L47:
            r13 = r9
            goto L82
        L49:
            boolean r13 = r14.equals(r1)
            if (r13 != 0) goto L50
            goto L47
        L50:
            r13 = 5
            goto L82
        L52:
            java.lang.String r13 = "right"
            boolean r13 = r14.equals(r13)
            if (r13 != 0) goto L5b
            goto L47
        L5b:
            r13 = r6
            goto L82
        L5d:
            java.lang.String r13 = "left"
            boolean r13 = r14.equals(r13)
            if (r13 != 0) goto L66
            goto L47
        L66:
            r13 = r7
            goto L82
        L68:
            boolean r13 = r14.equals(r2)
            if (r13 != 0) goto L6f
            goto L47
        L6f:
            r13 = r10
            goto L82
        L71:
            boolean r13 = r14.equals(r3)
            if (r13 != 0) goto L78
            goto L47
        L78:
            r13 = r11
            goto L82
        L7a:
            boolean r13 = r14.equals(r4)
            if (r13 != 0) goto L81
            goto L47
        L81:
            r13 = r8
        L82:
            switch(r13) {
                case 0: goto L8e;
                case 1: goto L8e;
                case 2: goto L96;
                case 3: goto L94;
                case 4: goto L92;
                case 5: goto L90;
                default: goto L85;
            }
        L85:
            java.lang.String r13 = "Invalid alignment value: "
            java.lang.String r13 = r13.concat(r14)     // Catch: java.lang.NumberFormatException -> L173
            C3.C1005x.g(r13)     // Catch: java.lang.NumberFormatException -> L173
        L8e:
            r13 = r10
            goto L97
        L90:
            r13 = r11
            goto L97
        L92:
            r13 = 5
            goto L97
        L94:
            r13 = r6
            goto L97
        L96:
            r13 = r7
        L97:
            r0.f3862d = r13     // Catch: java.lang.NumberFormatException -> L173
            goto L18
        L9b:
            java.lang.String r15 = "position"
            boolean r15 = r15.equals(r13)     // Catch: java.lang.NumberFormatException -> L173
            r16 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r15 == 0) goto L11a
            r13 = 44
            int r13 = r14.indexOf(r13)     // Catch: java.lang.NumberFormatException -> L173
            if (r13 == r9) goto L112
            int r15 = r13 + 1
            java.lang.String r15 = r14.substring(r15)     // Catch: java.lang.NumberFormatException -> L173
            r15.getClass()     // Catch: java.lang.NumberFormatException -> L173
            int r17 = r15.hashCode()
            switch(r17) {
                case -1842484672: goto Lee;
                case -1364013995: goto Le5;
                case -1276788989: goto Lda;
                case -1074341483: goto Ld1;
                case 100571: goto Lc8;
                case 109757538: goto Lbf;
                default: goto Lbd;
            }
        Lbd:
            r5 = r9
            goto Lf8
        Lbf:
            boolean r17 = r15.equals(r1)
            if (r17 != 0) goto Lc6
            goto Lbd
        Lc6:
            r5 = 5
            goto Lf8
        Lc8:
            boolean r17 = r15.equals(r2)
            if (r17 != 0) goto Lcf
            goto Lbd
        Lcf:
            r5 = r6
            goto Lf8
        Ld1:
            boolean r17 = r15.equals(r3)
            if (r17 != 0) goto Ld8
            goto Lbd
        Ld8:
            r5 = r7
            goto Lf8
        Lda:
            java.lang.String r5 = "line-right"
            boolean r5 = r15.equals(r5)
            if (r5 != 0) goto Le3
            goto Lbd
        Le3:
            r5 = r10
            goto Lf8
        Le5:
            boolean r5 = r15.equals(r4)
            if (r5 != 0) goto Lec
            goto Lbd
        Lec:
            r5 = r11
            goto Lf8
        Lee:
            java.lang.String r5 = "line-left"
            boolean r5 = r15.equals(r5)
            if (r5 != 0) goto Lf7
            goto Lbd
        Lf7:
            r5 = r8
        Lf8:
            switch(r5) {
                case 0: goto L10b;
                case 1: goto L109;
                case 2: goto L107;
                case 3: goto L109;
                case 4: goto L107;
                case 5: goto L10b;
                default: goto Lfb;
            }
        Lfb:
            java.lang.String r5 = "Invalid anchor value: "
            java.lang.String r5 = r5.concat(r15)     // Catch: java.lang.NumberFormatException -> L173
            C3.C1005x.g(r5)     // Catch: java.lang.NumberFormatException -> L173
            r5 = r16
            goto L10c
        L107:
            r5 = r10
            goto L10c
        L109:
            r5 = r11
            goto L10c
        L10b:
            r5 = r8
        L10c:
            r0.f3867i = r5     // Catch: java.lang.NumberFormatException -> L173
            java.lang.String r14 = r14.substring(r8, r13)     // Catch: java.lang.NumberFormatException -> L173
        L112:
            float r5 = F4.h.b(r14)     // Catch: java.lang.NumberFormatException -> L173
            r0.f3866h = r5     // Catch: java.lang.NumberFormatException -> L173
            goto L18
        L11a:
            java.lang.String r5 = "size"
            boolean r5 = r5.equals(r13)     // Catch: java.lang.NumberFormatException -> L173
            if (r5 == 0) goto L12a
            float r5 = F4.h.b(r14)     // Catch: java.lang.NumberFormatException -> L173
            r0.f3868j = r5     // Catch: java.lang.NumberFormatException -> L173
            goto L18
        L12a:
            java.lang.String r5 = "vertical"
            boolean r5 = r5.equals(r13)     // Catch: java.lang.NumberFormatException -> L173
            if (r5 == 0) goto L155
            java.lang.String r5 = "lr"
            boolean r5 = r14.equals(r5)
            if (r5 != 0) goto L150
            java.lang.String r5 = "rl"
            boolean r5 = r14.equals(r5)
            if (r5 != 0) goto L14e
            java.lang.String r5 = "Invalid 'vertical' value: "
            java.lang.String r5 = r5.concat(r14)     // Catch: java.lang.NumberFormatException -> L173
            C3.C1005x.g(r5)     // Catch: java.lang.NumberFormatException -> L173
            r5 = r16
            goto L151
        L14e:
            r5 = r11
            goto L151
        L150:
            r5 = r10
        L151:
            r0.f3869k = r5     // Catch: java.lang.NumberFormatException -> L173
            goto L18
        L155:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> L173
            r5.<init>()     // Catch: java.lang.NumberFormatException -> L173
            java.lang.String r15 = "Unknown cue setting "
            r5.append(r15)     // Catch: java.lang.NumberFormatException -> L173
            r5.append(r13)     // Catch: java.lang.NumberFormatException -> L173
            java.lang.String r13 = ":"
            r5.append(r13)     // Catch: java.lang.NumberFormatException -> L173
            r5.append(r14)     // Catch: java.lang.NumberFormatException -> L173
            java.lang.String r5 = r5.toString()     // Catch: java.lang.NumberFormatException -> L173
            C3.C1005x.g(r5)     // Catch: java.lang.NumberFormatException -> L173
            goto L18
        L173:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r13 = "Skipping bad cue setting: "
            r5.<init>(r13)
            java.lang.String r13 = r12.group()
            r5.append(r13)
            java.lang.String r5 = r5.toString()
            C3.C1005x.g(r5)
            goto L18
        L18a:
            return
    }

    public static android.text.SpannedString f(java.lang.String r18, java.lang.String r19, java.util.List<F4.c> r20) {
            r0 = r18
            r1 = r19
            r2 = r20
            r4 = -1
            r5 = 2
            android.text.SpannableStringBuilder r7 = new android.text.SpannableStringBuilder
            r7.<init>()
            java.util.ArrayDeque r8 = new java.util.ArrayDeque
            r8.<init>()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r11 = 0
        L18:
            int r12 = r1.length()
            java.lang.String r13 = ""
            if (r11 >= r12) goto L21b
            char r12 = r1.charAt(r11)
            java.lang.String r14 = " "
            r15 = 62
            r3 = 60
            r16 = 1
            r6 = 38
            if (r12 == r6) goto L18c
            if (r12 == r3) goto L39
            r7.append(r12)
            int r11 = r11 + 1
            goto L218
        L39:
            int r6 = r11 + 1
            int r3 = r1.length()
            if (r6 < r3) goto L44
        L41:
            r11 = r6
            goto L218
        L44:
            char r3 = r1.charAt(r6)
            r12 = 47
            if (r3 != r12) goto L4f
            r3 = r16
            goto L50
        L4f:
            r3 = 0
        L50:
            int r6 = r1.indexOf(r15, r6)
            if (r6 != r4) goto L5b
            int r6 = r1.length()
            goto L5d
        L5b:
            int r6 = r6 + 1
        L5d:
            int r15 = r6 + (-2)
            r17 = 0
            char r10 = r1.charAt(r15)
            if (r10 != r12) goto L6a
            r10 = r16
            goto L6c
        L6a:
            r10 = r17
        L6c:
            if (r3 == 0) goto L70
            r12 = r5
            goto L72
        L70:
            r12 = r16
        L72:
            int r11 = r11 + r12
            if (r10 == 0) goto L76
            goto L78
        L76:
            int r15 = r6 + (-1)
        L78:
            java.lang.String r11 = r1.substring(r11, r15)
            java.lang.String r12 = r11.trim()
            boolean r12 = r12.isEmpty()
            if (r12 == 0) goto L88
            goto L108
        L88:
            java.lang.String r12 = r11.trim()
            boolean r15 = r12.isEmpty()
            r15 = r15 ^ 1
            F3.m.n(r15)
            int r15 = C3.d0.f1720a
            java.lang.String r15 = "[ \\.]"
            java.lang.String[] r12 = r12.split(r15, r5)
            r12 = r12[r17]
            r12.getClass()
            int r15 = r12.hashCode()
            switch(r15) {
                case 98: goto Lfa;
                case 99: goto Lee;
                case 105: goto Le3;
                case 117: goto Ld8;
                case 118: goto Lcd;
                case 3650: goto Lc2;
                case 3314158: goto Lb7;
                case 3511770: goto Lac;
                default: goto La9;
            }
        La9:
            r15 = r4
            goto L105
        Lac:
            java.lang.String r15 = "ruby"
            boolean r15 = r12.equals(r15)
            if (r15 != 0) goto Lb5
            goto La9
        Lb5:
            r15 = 7
            goto L105
        Lb7:
            java.lang.String r15 = "lang"
            boolean r15 = r12.equals(r15)
            if (r15 != 0) goto Lc0
            goto La9
        Lc0:
            r15 = 6
            goto L105
        Lc2:
            java.lang.String r15 = "rt"
            boolean r15 = r12.equals(r15)
            if (r15 != 0) goto Lcb
            goto La9
        Lcb:
            r15 = 5
            goto L105
        Lcd:
            java.lang.String r15 = "v"
            boolean r15 = r12.equals(r15)
            if (r15 != 0) goto Ld6
            goto La9
        Ld6:
            r15 = 4
            goto L105
        Ld8:
            java.lang.String r15 = "u"
            boolean r15 = r12.equals(r15)
            if (r15 != 0) goto Le1
            goto La9
        Le1:
            r15 = 3
            goto L105
        Le3:
            java.lang.String r15 = "i"
            boolean r15 = r12.equals(r15)
            if (r15 != 0) goto Lec
            goto La9
        Lec:
            r15 = r5
            goto L105
        Lee:
            java.lang.String r15 = "c"
            boolean r15 = r12.equals(r15)
            if (r15 != 0) goto Lf7
            goto La9
        Lf7:
            r15 = r16
            goto L105
        Lfa:
            java.lang.String r15 = "b"
            boolean r15 = r12.equals(r15)
            if (r15 != 0) goto L103
            goto La9
        L103:
            r15 = r17
        L105:
            switch(r15) {
                case 0: goto L10b;
                case 1: goto L10b;
                case 2: goto L10b;
                case 3: goto L10b;
                case 4: goto L10b;
                case 5: goto L10b;
                case 6: goto L10b;
                case 7: goto L10b;
                default: goto L108;
            }
        L108:
            r11 = r6
            goto L18
        L10b:
            if (r3 == 0) goto L13e
        L10d:
            boolean r3 = r8.isEmpty()
            if (r3 == 0) goto L115
            goto L41
        L115:
            java.lang.Object r3 = r8.pop()
            F4.f$b r3 = (F4.f.b) r3
            a(r0, r3, r9, r7, r2)
            boolean r10 = r8.isEmpty()
            if (r10 != 0) goto L131
            F4.f$a r10 = new F4.f$a
            int r11 = r7.length()
            r10.<init>(r3, r11)
            r9.add(r10)
            goto L134
        L131:
            r9.clear()
        L134:
            java.lang.String r3 = r3.f3853a
            boolean r3 = r3.equals(r12)
            if (r3 == 0) goto L10d
            goto L41
        L13e:
            if (r10 != 0) goto L41
            int r3 = r7.length()
            java.lang.String r10 = r11.trim()
            boolean r11 = r10.isEmpty()
            r11 = r11 ^ 1
            F3.m.n(r11)
            int r11 = r10.indexOf(r14)
            if (r11 != r4) goto L15a
            r12 = r17
            goto L168
        L15a:
            java.lang.String r12 = r10.substring(r11)
            java.lang.String r13 = r12.trim()
            r12 = r17
            java.lang.String r10 = r10.substring(r12, r11)
        L168:
            java.lang.String r11 = "\\."
            java.lang.String[] r10 = r10.split(r11, r4)
            r11 = r10[r12]
            java.util.HashSet r12 = new java.util.HashSet
            r12.<init>()
            r14 = r16
        L177:
            int r15 = r10.length
            if (r14 >= r15) goto L182
            r15 = r10[r14]
            r12.add(r15)
            int r14 = r14 + 1
            goto L177
        L182:
            F4.f$b r10 = new F4.f$b
            r10.<init>(r11, r3, r13, r12)
            r8.push(r10)
            goto L41
        L18c:
            int r11 = r11 + 1
            r10 = 59
            int r10 = r1.indexOf(r10, r11)
            r13 = 32
            int r5 = r1.indexOf(r13, r11)
            if (r10 != r4) goto L19e
            r10 = r5
            goto L1a5
        L19e:
            if (r5 != r4) goto L1a1
            goto L1a5
        L1a1:
            int r10 = java.lang.Math.min(r10, r5)
        L1a5:
            if (r10 == r4) goto L215
            java.lang.String r11 = r1.substring(r11, r10)
            r11.getClass()
            int r12 = r11.hashCode()
            switch(r12) {
                case 3309: goto L1d9;
                case 3464: goto L1cd;
                case 96708: goto L1c2;
                case 3374865: goto L1b7;
                default: goto L1b5;
            }
        L1b5:
            r12 = r4
            goto L1e3
        L1b7:
            java.lang.String r12 = "nbsp"
            boolean r12 = r11.equals(r12)
            if (r12 != 0) goto L1c0
            goto L1b5
        L1c0:
            r12 = 3
            goto L1e3
        L1c2:
            java.lang.String r12 = "amp"
            boolean r12 = r11.equals(r12)
            if (r12 != 0) goto L1cb
            goto L1b5
        L1cb:
            r12 = 2
            goto L1e3
        L1cd:
            java.lang.String r12 = "lt"
            boolean r12 = r11.equals(r12)
            if (r12 != 0) goto L1d6
            goto L1b5
        L1d6:
            r12 = r16
            goto L1e3
        L1d9:
            java.lang.String r12 = "gt"
            boolean r12 = r11.equals(r12)
            if (r12 != 0) goto L1e2
            goto L1b5
        L1e2:
            r12 = 0
        L1e3:
            switch(r12) {
                case 0: goto L209;
                case 1: goto L205;
                case 2: goto L201;
                case 3: goto L1fd;
                default: goto L1e6;
            }
        L1e6:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "ignoring unsupported entity: '&"
            r3.<init>(r6)
            r3.append(r11)
            java.lang.String r6 = ";'"
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            C3.C1005x.g(r3)
            goto L20c
        L1fd:
            r7.append(r13)
            goto L20c
        L201:
            r7.append(r6)
            goto L20c
        L205:
            r7.append(r3)
            goto L20c
        L209:
            r7.append(r15)
        L20c:
            if (r10 != r5) goto L211
            r7.append(r14)
        L211:
            int r10 = r10 + 1
            r11 = r10
            goto L218
        L215:
            r7.append(r12)
        L218:
            r5 = 2
            goto L18
        L21b:
            boolean r1 = r8.isEmpty()
            if (r1 != 0) goto L22b
            java.lang.Object r1 = r8.pop()
            F4.f$b r1 = (F4.f.b) r1
            a(r0, r1, r9, r7, r2)
            goto L21b
        L22b:
            F4.f$b r1 = new F4.f$b
            java.util.Set r3 = java.util.Collections.EMPTY_SET
            r12 = 0
            r1.<init>(r13, r12, r13, r3)
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            a(r0, r1, r3, r7, r2)
            android.text.SpannedString r0 = android.text.SpannedString.valueOf(r7)
            return r0
    }

    public static void g(java.lang.String r7, F4.f.d r8) {
            r0 = 2
            r1 = 44
            int r1 = r7.indexOf(r1)
            r2 = -1
            r3 = 0
            r4 = 1
            if (r1 == r2) goto L60
            int r5 = r1 + 1
            java.lang.String r5 = r7.substring(r5)
            r5.getClass()
            int r6 = r5.hashCode()
            switch(r6) {
                case -1364013995: goto L3e;
                case -1074341483: goto L33;
                case 100571: goto L28;
                case 109757538: goto L1d;
                default: goto L1c;
            }
        L1c:
            goto L48
        L1d:
            java.lang.String r6 = "start"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L26
            goto L48
        L26:
            r2 = 3
            goto L48
        L28:
            java.lang.String r6 = "end"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L31
            goto L48
        L31:
            r2 = r0
            goto L48
        L33:
            java.lang.String r6 = "middle"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L3c
            goto L48
        L3c:
            r2 = r4
            goto L48
        L3e:
            java.lang.String r6 = "center"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L47
            goto L48
        L47:
            r2 = r3
        L48:
            switch(r2) {
                case 0: goto L59;
                case 1: goto L59;
                case 2: goto L5a;
                case 3: goto L57;
                default: goto L4b;
            }
        L4b:
            java.lang.String r0 = "Invalid anchor value: "
            java.lang.String r0 = r0.concat(r5)
            C3.C1005x.g(r0)
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L5a
        L57:
            r0 = r3
            goto L5a
        L59:
            r0 = r4
        L5a:
            r8.f3865g = r0
            java.lang.String r7 = r7.substring(r3, r1)
        L60:
            java.lang.String r0 = "%"
            boolean r0 = r7.endsWith(r0)
            if (r0 == 0) goto L71
            float r7 = F4.h.b(r7)
            r8.f3863e = r7
            r8.f3864f = r3
            return
        L71:
            int r7 = java.lang.Integer.parseInt(r7)
            float r7 = (float) r7
            r8.f3863e = r7
            r8.f3864f = r4
            return
    }
}
