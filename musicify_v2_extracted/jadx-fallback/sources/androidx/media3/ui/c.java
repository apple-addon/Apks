package androidx.media3.ui;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends android.widget.FrameLayout implements androidx.media3.ui.SubtitleView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.media3.ui.a f32117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L4.r f32118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.List<B3.a> f32119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public L4.b f32120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.util.List<java.lang.String> f32121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f32122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f32123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f32124h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f32125j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f32126k;
    public float l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f32127x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f32128y;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32129a = null;

        static {
                android.text.Layout$Alignment[] r0 = android.text.Layout.Alignment.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.media3.ui.c.a.f32129a = r0
                android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_NORMAL     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = androidx.media3.ui.c.a.f32129a     // Catch: java.lang.NoSuchFieldError -> L1d
                android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_OPPOSITE     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = androidx.media3.ui.c.a.f32129a     // Catch: java.lang.NoSuchFieldError -> L28
                android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_CENTER     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                return
        }
    }

    public c(android.content.Context r5) {
            r4 = this;
            r0 = 0
            r4.<init>(r5, r0)
            r1 = 1
            r4.f32128y = r1
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            r4.f32119c = r2
            L4.b r2 = L4.b.f11570g
            r4.f32120d = r2
            r2 = 1029329178(0x3d5a511a, float:0.0533)
            r4.f32122f = r2
            r2 = 1045220557(0x3e4ccccd, float:0.2)
            r4.f32123g = r2
            androidx.media3.ui.a r2 = new androidx.media3.ui.a
            r2.<init>(r5)
            r4.f32117a = r2
            L4.r r3 = new L4.r
            r3.<init>(r5, r0)
            r4.f32118b = r3
            r5 = 0
            r3.setBackgroundColor(r5)
            android.webkit.WebSettings r5 = r3.getSettings()
            r5.setJavaScriptEnabled(r1)
            r4.addView(r2)
            r4.addView(r3)
            return
    }

    @Override // androidx.media3.ui.SubtitleView.a
    public final void a(java.util.List r25, L4.b r26, java.util.List r27, float r28, float r29, float r30, float r31, float r32, float r33, float r34) {
            r24 = this;
            r0 = r24
            r3 = r26
            r4 = r27
            r5 = r28
            r6 = r29
            r7 = r30
            r8 = r31
            r9 = r32
            r10 = r33
            r11 = r34
            boolean r1 = r0.f32128y
            r2 = 1
            if (r1 != 0) goto L7c
            L4.b r1 = r0.f32120d
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L7c
            java.util.List<java.lang.String> r1 = r0.f32121e
            boolean r1 = java.util.Objects.equals(r1, r4)
            if (r1 == 0) goto L7c
            float r1 = r0.f32122f
            float r1 = r1 - r5
            float r1 = java.lang.Math.abs(r1)
            r13 = 953267991(0x38d1b717, float:1.0E-4)
            int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r1 > 0) goto L7c
            float r1 = r0.f32123g
            float r1 = r1 - r6
            float r1 = java.lang.Math.abs(r1)
            int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r1 > 0) goto L7c
            float r1 = r0.f32124h
            float r1 = r1 - r7
            float r1 = java.lang.Math.abs(r1)
            int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r1 > 0) goto L7c
            float r1 = r0.f32125j
            float r1 = r1 - r8
            float r1 = java.lang.Math.abs(r1)
            int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r1 > 0) goto L7c
            float r1 = r0.f32126k
            float r1 = r1 - r9
            float r1 = java.lang.Math.abs(r1)
            int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r1 > 0) goto L7c
            float r1 = r0.l
            float r1 = r1 - r10
            float r1 = java.lang.Math.abs(r1)
            int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r1 > 0) goto L7c
            float r1 = r0.f32127x
            float r1 = r1 - r11
            float r1 = java.lang.Math.abs(r1)
            int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r1 <= 0) goto L7a
            goto L7c
        L7a:
            r1 = 0
            goto L7d
        L7c:
            r1 = r2
        L7d:
            r0.f32120d = r3
            r0.f32121e = r4
            r0.f32122f = r5
            r0.f32123g = r6
            r0.f32124h = r7
            r0.f32125j = r8
            r0.f32126k = r9
            r0.l = r10
            r0.f32127x = r11
            r13 = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            r16 = r13
            r15 = 0
        L9d:
            int r13 = r25.size()
            if (r15 >= r13) goto Lbf
            r13 = r25
            java.lang.Object r17 = r13.get(r15)
            r12 = r17
            B3.a r12 = (B3.a) r12
            r17 = r1
            android.graphics.Bitmap r1 = r12.f837d
            if (r1 == 0) goto Lb7
            r2.add(r12)
            goto Lba
        Lb7:
            r14.add(r12)
        Lba:
            int r15 = r15 + 1
            r1 = r17
            goto L9d
        Lbf:
            r17 = r1
            java.util.List<B3.a> r1 = r0.f32119c
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto Ld4
            boolean r1 = r14.isEmpty()
            if (r1 != 0) goto Ld0
            goto Ld4
        Ld0:
            r17 = r2
            goto L190
        Ld4:
            r0.f32119c = r14
            if (r17 == 0) goto L18b
            r1 = 0
            r0.f32128y = r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r12 = "<html><head><style>.default_bg{"
            r1.<init>(r12)
            float r12 = r0.f32127x
            java.lang.Float r17 = java.lang.Float.valueOf(r12)
            float r12 = r0.f32126k
            java.lang.Float r18 = java.lang.Float.valueOf(r12)
            float r12 = r0.f32125j
            java.lang.Float r19 = java.lang.Float.valueOf(r12)
            float r12 = r0.l
            java.lang.Float r20 = java.lang.Float.valueOf(r12)
            float r12 = r0.f32124h
            java.lang.Float r21 = java.lang.Float.valueOf(r12)
            L4.b r12 = r0.f32120d
            int r12 = r12.f11572b
            java.lang.String r22 = E.a.p(r12)
            java.lang.Object[] r12 = new java.lang.Object[]{r17, r18, r19, r20, r21, r22}
            int r13 = C3.d0.f1720a
            java.util.Locale r13 = java.util.Locale.US
            java.lang.String r14 = "border-radius:%.2fpx;padding: %.2fpx %.2fpx %.2fpx %.2fpx;background-color:%s;"
            java.lang.String r12 = java.lang.String.format(r13, r14, r12)
            r1.append(r12)
            java.lang.String r12 = "}"
            r1.append(r12)
            java.util.List<java.lang.String> r12 = r0.f32121e
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            if (r12 == 0) goto L15d
            java.util.Iterator r12 = r12.iterator()
        L12b:
            boolean r14 = r12.hasNext()
            if (r14 == 0) goto L15d
            java.lang.Object r14 = r12.next()
            java.lang.String r14 = (java.lang.String) r14
            r15 = 47
            int r15 = r14.lastIndexOf(r15)
            int r15 = r15 + 1
            r17 = r2
            r2 = 46
            int r2 = r14.lastIndexOf(r2)
            java.lang.String r2 = r14.substring(r15, r2)
            java.lang.String r15 = "@font-face { font-family: "
            r13.append(r15)
            r13.append(r2)
            java.lang.String r2 = "; src: url(\""
            java.lang.String r15 = "\");}"
            T1.a.a(r13, r2, r14, r15)
            r2 = r17
            goto L12b
        L15d:
            r17 = r2
            java.lang.String r2 = r13.toString()
            r1.append(r2)
            java.lang.String r2 = "</style></head><body>"
            r1.append(r2)
            java.lang.String r2 = r0.c()
            r1.append(r2)
            java.lang.String r2 = "</body></html>"
            r1.append(r2)
            java.lang.String r20 = r1.toString()
            java.lang.String r22 = "UTF-8"
            r23 = 0
            L4.r r1 = r0.f32118b
            r19 = 0
            java.lang.String r21 = "text/html"
            r18 = r1
            r18.loadDataWithBaseURL(r19, r20, r21, r22, r23)
            goto L190
        L18b:
            r17 = r2
            r0.d()
        L190:
            androidx.media3.ui.a r1 = r0.f32117a
            r2 = r17
            r1.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r0.invalidate()
            return
    }

    public final java.lang.String b(float r4, int r5) {
            r3 = this;
            int r0 = r3.getHeight()
            int r1 = r3.getHeight()
            int r2 = r3.getPaddingTop()
            int r1 = r1 - r2
            int r2 = r3.getPaddingBottom()
            int r1 = r1 - r2
            float r4 = L4.l.b(r5, r0, r1, r4)
            r5 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 != 0) goto L20
            java.lang.String r3 = "unset"
            return r3
        L20:
            android.content.Context r3 = r3.getContext()
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            float r3 = r3.density
            float r4 = r4 / r3
            java.lang.Float r3 = java.lang.Float.valueOf(r4)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            int r4 = C3.d0.f1720a
            java.util.Locale r4 = java.util.Locale.US
            java.lang.String r5 = "%.2fpx"
            java.lang.String r3 = java.lang.String.format(r4, r5, r3)
            return r3
    }

    public final java.lang.String c() {
            r44 = this;
            r1 = r44
            r2 = 1
            java.util.List<B3.a> r0 = r1.f32119c
            java.util.stream.Stream r0 = r0.stream()
            L4.p r3 = new L4.p
            r3.<init>()
            boolean r0 = r0.anyMatch(r3)
            if (r0 == 0) goto L17
            java.lang.String r3 = "0"
            goto L19
        L17:
            java.lang.String r3 = "5"
        L19:
            if (r0 == 0) goto L1f
            r0 = 1029329178(0x3d5a511a, float:0.0533)
            goto L21
        L1f:
            float r0 = r1.f32122f
        L21:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "<div style='-webkit-user-select:none;position:fixed;top:"
            java.lang.String r6 = "%%;bottom:"
            java.lang.String r7 = "%%;left:"
            java.lang.StringBuilder r5 = A6.m.b(r5, r3, r6, r3, r7)
            java.lang.String r6 = "%%;right:"
            java.lang.String r7 = "%%;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;%s'>"
            java.lang.String r3 = I3.C1283d.e(r5, r3, r6, r3, r7)
            L4.b r5 = r1.f32120d
            int r5 = r5.f11571a
            java.lang.String r5 = E.a.p(r5)
            r6 = 0
            java.lang.String r7 = r1.b(r0, r6)
            r8 = 1067030938(0x3f99999a, float:1.2)
            java.lang.Float r9 = java.lang.Float.valueOf(r8)
            L4.b r0 = r1.f32120d
            int r10 = r0.f11574d
            r11 = 2
            java.lang.String r12 = "unset"
            r13 = 3
            int r0 = r0.f11575e
            if (r10 == r2) goto L8f
            if (r10 == r11) goto L80
            if (r10 == r13) goto L71
            r14 = 4
            if (r10 == r14) goto L61
            r10 = r12
            goto La2
        L61:
            java.lang.String r0 = E.a.p(r0)
            int r10 = C3.d0.f1720a
            java.util.Locale r10 = java.util.Locale.US
            java.lang.String r10 = "-0.05em -0.05em 0.15em "
            java.lang.String r0 = r10.concat(r0)
        L6f:
            r10 = r0
            goto La2
        L71:
            java.lang.String r0 = E.a.p(r0)
            int r10 = C3.d0.f1720a
            java.util.Locale r10 = java.util.Locale.US
            java.lang.String r10 = "0.06em 0.08em 0.15em "
            java.lang.String r0 = r10.concat(r0)
            goto L6f
        L80:
            java.lang.String r0 = E.a.p(r0)
            int r10 = C3.d0.f1720a
            java.util.Locale r10 = java.util.Locale.US
            java.lang.String r10 = "0.1em 0.12em 0.15em "
            java.lang.String r0 = r10.concat(r0)
            goto L6f
        L8f:
            java.lang.String r0 = E.a.p(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            int r10 = C3.d0.f1720a
            java.util.Locale r10 = java.util.Locale.US
            java.lang.String r14 = "1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s"
            java.lang.String r0 = java.lang.String.format(r10, r14, r0)
            goto L6f
        La2:
            L4.b r0 = r1.f32120d
            android.graphics.Typeface r14 = r0.f11576f
            java.util.List<java.lang.String> r15 = r1.f32121e
            r16 = 0
            if (r14 != 0) goto Lb2
            r17 = r8
        Lae:
            r0 = r16
            goto L150
        Lb2:
            int r0 = android.os.Build.VERSION.SDK_INT
            r17 = r8
            r8 = 34
            if (r0 < r8) goto Lc0
            java.lang.String r0 = L4.n.a(r14)
            goto L150
        Lc0:
            java.util.Map<java.lang.String, android.graphics.Typeface> r0 = L4.o.f11621a     // Catch: java.lang.Exception -> L114
            if (r0 != 0) goto L126
            android.graphics.Typeface r0 = android.graphics.Typeface.DEFAULT     // Catch: java.lang.Exception -> L114
            java.lang.Class<android.graphics.Typeface> r8 = android.graphics.Typeface.class
            java.lang.String r13 = "sSystemFontMap"
            java.lang.reflect.Field r8 = r8.getDeclaredField(r13)     // Catch: java.lang.Exception -> L114
            r8.setAccessible(r2)     // Catch: java.lang.Exception -> L114
            java.lang.Object r0 = r8.get(r0)     // Catch: java.lang.Exception -> L114
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Exception -> L114
            L4.o.f11621a = r0     // Catch: java.lang.Exception -> L114
            if (r0 == 0) goto L126
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Exception -> L114
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Exception -> L114
        Le3:
            boolean r8 = r0.hasNext()     // Catch: java.lang.Exception -> L114
            if (r8 == 0) goto L126
            java.lang.Object r8 = r0.next()     // Catch: java.lang.Exception -> L114
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8     // Catch: java.lang.Exception -> L114
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L114
            r13.<init>()     // Catch: java.lang.Exception -> L114
            java.lang.Object r18 = r8.getKey()     // Catch: java.lang.Exception -> L114
            r6 = r18
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> L114
            r13.append(r6)     // Catch: java.lang.Exception -> L114
            java.lang.String r6 = " -> "
            r13.append(r6)     // Catch: java.lang.Exception -> L114
            java.lang.Object r6 = r8.getValue()     // Catch: java.lang.Exception -> L114
            r13.append(r6)     // Catch: java.lang.Exception -> L114
            java.lang.String r6 = r13.toString()     // Catch: java.lang.Exception -> L114
            C3.C1005x.b(r6)     // Catch: java.lang.Exception -> L114
            r6 = 0
            goto Le3
        L114:
            r0 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r8 = "Error getting system font map via reflection "
            r6.<init>(r8)
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            C3.C1005x.b(r0)
        L126:
            java.util.Map<java.lang.String, android.graphics.Typeface> r0 = L4.o.f11621a
            if (r0 == 0) goto Lae
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L132:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto Lae
            java.lang.Object r6 = r0.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r8 = r6.getValue()
            android.graphics.Typeface r8 = (android.graphics.Typeface) r8
            boolean r8 = r8.equals(r14)
            if (r8 == 0) goto L132
            java.lang.Object r0 = r6.getKey()
            java.lang.String r0 = (java.lang.String) r0
        L150:
            java.lang.String r6 = ";"
            java.lang.String r8 = ""
            java.lang.String r13 = "font-family: "
            if (r0 == 0) goto L15d
            java.lang.String r0 = F9.j.c(r13, r0, r6)
            goto L17e
        L15d:
            if (r15 == 0) goto L17d
            java.util.stream.Stream r0 = r15.stream()
            L4.q r14 = new L4.q
            r14.<init>(r1)
            java.util.stream.Stream r0 = r0.map(r14)
            java.lang.String r14 = ","
            java.util.stream.Collector r14 = java.util.stream.Collectors.joining(r14)
            java.lang.Object r0 = r0.collect(r14)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = F9.j.c(r13, r0, r6)
            goto L17e
        L17d:
            r0 = r8
        L17e:
            java.lang.Object[] r0 = new java.lang.Object[]{r5, r7, r9, r10, r0}
            int r5 = C3.d0.f1720a
            java.util.Locale r5 = java.util.Locale.US
            java.lang.String r0 = java.lang.String.format(r5, r3, r0)
            r4.append(r0)
            java.util.List<B3.a> r0 = r1.f32119c
            java.util.List r0 = L4.g.a(r0)
            java.util.stream.Stream r0 = r0.stream()
            L4.c r3 = new L4.c
            r3.<init>()
            java.util.stream.Stream r0 = r0.map(r3)
            java.util.stream.Collector r3 = java.util.stream.Collectors.toList()
            java.lang.Object r0 = r0.collect(r3)
            java.util.List r0 = (java.util.List) r0
            r3 = 0
        L1ab:
            int r5 = r0.size()
            if (r3 >= r5) goto L754
            java.lang.Object r5 = r0.get(r3)
            B3.a r5 = (B3.a) r5
            int r7 = r5.f842i
            if (r7 != r11) goto L1bd
            r9 = r2
            goto L1be
        L1bd:
            r9 = 0
        L1be:
            float r10 = r5.f841h
            r13 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r14 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            r15 = 1120403456(0x42c80000, float:100.0)
            if (r14 == 0) goto L1cb
            float r10 = r10 * r15
            goto L1cd
        L1cb:
            r10 = 1112014848(0x42480000, float:50.0)
        L1cd:
            if (r9 == 0) goto L1d1
            float r10 = r15 - r10
        L1d1:
            if (r7 == r2) goto L1d7
            r7 = 0
        L1d4:
            r18 = r13
            goto L1da
        L1d7:
            r7 = -50
            goto L1d4
        L1da:
            float r13 = r5.f838e
            int r19 = (r13 > r18 ? 1 : (r13 == r18 ? 0 : -1))
            r20 = -100
            r21 = 1065353216(0x3f800000, float:1.0)
            r22 = 0
            java.lang.String r14 = "%.2f%%"
            r24 = r15
            int r15 = r5.f848p
            if (r19 == 0) goto L25d
            int r11 = r5.f839f
            if (r11 == r2) goto L228
            float r13 = r13 * r24
            java.lang.Float r11 = java.lang.Float.valueOf(r13)
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            java.util.Locale r13 = java.util.Locale.US
            java.lang.String r11 = java.lang.String.format(r13, r14, r11)
            int r13 = r5.f840g
            if (r15 != r2) goto L217
            if (r13 == r2) goto L20e
            r2 = 2
            if (r13 == r2) goto L20b
            r13 = 0
            goto L211
        L20b:
            r13 = r20
            goto L211
        L20e:
            r2 = 2
            r13 = -50
        L211:
            int r13 = -r13
            r26 = r3
            r20 = r13
            goto L224
        L217:
            r26 = r3
            r3 = r2
            r2 = 2
            if (r13 == r3) goto L222
            if (r13 == r2) goto L224
            r20 = 0
            goto L224
        L222:
            r20 = -50
        L224:
            r31 = r11
            r2 = 0
            goto L274
        L228:
            r26 = r3
            int r2 = (r13 > r22 ? 1 : (r13 == r22 ? 0 : -1))
            java.lang.String r3 = "%.2fem"
            if (r2 < 0) goto L246
            float r13 = r13 * r17
            java.lang.Float r2 = java.lang.Float.valueOf(r13)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.util.Locale r11 = java.util.Locale.US
            java.lang.String r11 = java.lang.String.format(r11, r3, r2)
            r31 = r11
            r2 = 0
        L243:
            r20 = 0
            goto L274
        L246:
            float r2 = -r13
            float r2 = r2 - r21
            float r2 = r2 * r17
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.util.Locale r11 = java.util.Locale.US
            java.lang.String r11 = java.lang.String.format(r11, r3, r2)
            r31 = r11
            r2 = 1
            goto L243
        L25d:
            r26 = r3
            float r2 = r1.f32123g
            float r21 = r21 - r2
            float r21 = r21 * r24
            java.lang.Float r2 = java.lang.Float.valueOf(r21)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.util.Locale r3 = java.util.Locale.US
            java.lang.String r11 = java.lang.String.format(r3, r14, r2)
            goto L224
        L274:
            float r3 = r5.f843j
            int r11 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r11 == 0) goto L27d
            float r3 = r3 * r24
            goto L27f
        L27d:
            r3 = r24
        L27f:
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.util.Locale r11 = java.util.Locale.US
            java.lang.String r33 = java.lang.String.format(r11, r14, r3)
            java.lang.String r3 = "start"
            java.lang.String r11 = "end"
            java.lang.String r13 = "center"
            int r14 = r5.f842i
            if (r14 == 0) goto L2a3
            r18 = r2
            r2 = 2
            if (r14 == r2) goto L2a0
            r34 = r13
        L29e:
            r14 = 1
            goto L2a9
        L2a0:
            r34 = r11
            goto L29e
        L2a3:
            r18 = r2
            r2 = 2
            r34 = r3
            goto L29e
        L2a9:
            if (r15 == r14) goto L2b5
            if (r15 == r2) goto L2b2
            java.lang.String r2 = "horizontal-tb"
        L2af:
            r35 = r2
            goto L2b8
        L2b2:
            java.lang.String r2 = "vertical-lr"
            goto L2af
        L2b5:
            java.lang.String r2 = "vertical-rl"
            goto L2af
        L2b8:
            int r2 = r5.f846n
            float r14 = r5.f847o
            java.lang.String r36 = r1.b(r14, r2)
            boolean r2 = r5.l
            if (r2 == 0) goto L2c7
            int r2 = r5.f845m
            goto L2cb
        L2c7:
            L4.b r2 = r1.f32120d
            int r2 = r2.f11573c
        L2cb:
            java.lang.String r37 = E.a.p(r2)
            java.lang.String r2 = "top"
            java.lang.String r14 = "left"
            java.lang.String r21 = "right"
            java.lang.String r23 = "bottom"
            r1 = 1
            if (r15 == r1) goto L2f8
            r1 = 2
            if (r15 == r1) goto L2eb
            if (r18 == 0) goto L2e1
            r2 = r23
        L2e1:
            if (r9 == 0) goto L2e5
            r14 = r21
        L2e5:
            r30 = r2
            r28 = r14
        L2e9:
            r2 = 2
            goto L300
        L2eb:
            if (r18 == 0) goto L2ef
            r14 = r21
        L2ef:
            if (r9 == 0) goto L2f3
        L2f1:
            r2 = r23
        L2f3:
            r28 = r2
            r30 = r14
            goto L2e9
        L2f8:
            if (r18 == 0) goto L2fb
            goto L2fd
        L2fb:
            r14 = r21
        L2fd:
            if (r9 == 0) goto L2f3
            goto L2f1
        L300:
            if (r15 == r2) goto L30b
            r1 = 1
            if (r15 != r1) goto L306
            goto L30b
        L306:
            java.lang.String r1 = "width"
        L308:
            r32 = r1
            goto L314
        L30b:
            java.lang.String r1 = "height"
            r32 = r20
            r20 = r7
            r7 = r32
            goto L308
        L314:
            android.content.Context r1 = r44.getContext()
            android.content.res.Resources r1 = r1.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            float r1 = r1.density
            java.util.regex.Pattern r2 = androidx.media3.ui.b.f32106a
            java.lang.String r2 = ";'>"
            java.lang.CharSequence r9 = r5.f834a
            if (r9 != 0) goto L342
            androidx.media3.ui.b$a r1 = new androidx.media3.ui.b$a
            Uf.m0 r9 = Uf.m0.f22823g
            r1.<init>(r8, r9)
        L331:
            r18 = r0
            r23 = r3
            r41 = r6
            r38 = r7
            r42 = r8
            r40 = r10
            r43 = r11
            r10 = 3
            goto L6bc
        L342:
            boolean r14 = r9 instanceof android.text.Spanned
            if (r14 != 0) goto L352
            androidx.media3.ui.b$a r1 = new androidx.media3.ui.b$a
            java.lang.String r9 = androidx.media3.ui.b.a(r9)
            Uf.m0 r14 = Uf.m0.f22823g
            r1.<init>(r9, r14)
            goto L331
        L352:
            android.text.Spanned r9 = (android.text.Spanned) r9
            java.util.HashSet r14 = new java.util.HashSet
            r14.<init>()
            r18 = r0
            int r0 = r9.length()
            r21 = r1
            java.lang.Class<android.text.style.BackgroundColorSpan> r1 = android.text.style.BackgroundColorSpan.class
            r23 = r3
            r3 = 0
            java.lang.Object[] r0 = r9.getSpans(r3, r0, r1)
            android.text.style.BackgroundColorSpan[] r0 = (android.text.style.BackgroundColorSpan[]) r0
            int r1 = r0.length
            r3 = 0
        L36e:
            if (r3 >= r1) goto L386
            r27 = r0[r3]
            int r27 = r27.getBackgroundColor()
            r29 = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r27)
            r14.add(r0)
            r25 = 1
            int r3 = r3 + 1
            r0 = r29
            goto L36e
        L386:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Iterator r1 = r14.iterator()
        L38f:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L3d6
            java.lang.Object r3 = r1.next()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.String r14 = "bg_"
            java.lang.String r14 = F9.c.a(r3, r14)
            r27 = r1
            java.lang.String r1 = "."
            r29 = r3
            java.lang.String r3 = ",."
            r38 = r7
            java.lang.String r7 = " *"
            java.lang.String r1 = J3.C1344j.e(r1, r14, r3, r14, r7)
            java.lang.String r3 = E.a.p(r29)
            int r7 = C3.d0.f1720a
            java.util.Locale r7 = java.util.Locale.US
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r14 = "background-color:"
            r7.<init>(r14)
            r7.append(r3)
            r7.append(r6)
            java.lang.String r3 = r7.toString()
            r0.put(r1, r3)
            r1 = r27
            r7 = r38
            goto L38f
        L3d6:
            r38 = r7
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            int r3 = r9.length()
            java.lang.Class<java.lang.Object> r7 = java.lang.Object.class
            r14 = 0
            java.lang.Object[] r3 = r9.getSpans(r14, r3, r7)
            int r7 = r3.length
        L3e9:
            if (r14 >= r7) goto L633
            r27 = r3
            r3 = r27[r14]
            r41 = r6
            boolean r6 = r3 instanceof android.text.style.StrikethroughSpan
            if (r6 == 0) goto L407
            java.lang.String r29 = "<span style='text-decoration:line-through;'>"
            r39 = r29
            r29 = r6
            r6 = r39
            r39 = r7
        L3ff:
            r42 = r8
        L401:
            r40 = r10
            r43 = r11
            goto L56b
        L407:
            r29 = r6
            boolean r6 = r3 instanceof android.text.style.ForegroundColorSpan
            if (r6 == 0) goto L425
            r6 = r3
            android.text.style.ForegroundColorSpan r6 = (android.text.style.ForegroundColorSpan) r6
            int r6 = r6.getForegroundColor()
            java.lang.String r6 = E.a.p(r6)
            int r39 = C3.d0.f1720a
            java.util.Locale r39 = java.util.Locale.US
            r39 = r7
            java.lang.String r7 = "<span style='color:"
            java.lang.String r6 = F9.j.c(r7, r6, r2)
            goto L3ff
        L425:
            r39 = r7
            boolean r6 = r3 instanceof android.text.style.BackgroundColorSpan
            if (r6 == 0) goto L441
            r6 = r3
            android.text.style.BackgroundColorSpan r6 = (android.text.style.BackgroundColorSpan) r6
            int r6 = r6.getBackgroundColor()
            int r7 = C3.d0.f1720a
            java.util.Locale r7 = java.util.Locale.US
            java.lang.String r7 = "<span class='bg_"
            r42 = r8
            java.lang.String r8 = "'>"
            java.lang.String r6 = J3.C1358q.d(r6, r7, r8)
            goto L401
        L441:
            r42 = r8
            boolean r6 = r3 instanceof B3.e
            if (r6 == 0) goto L44a
            java.lang.String r6 = "<span style='text-combine-upright:all;'>"
            goto L401
        L44a:
            boolean r6 = r3 instanceof android.text.style.AbsoluteSizeSpan
            if (r6 == 0) goto L477
            r6 = r3
            android.text.style.AbsoluteSizeSpan r6 = (android.text.style.AbsoluteSizeSpan) r6
            boolean r7 = r6.getDip()
            if (r7 == 0) goto L45d
            int r6 = r6.getSize()
            float r6 = (float) r6
            goto L464
        L45d:
            int r6 = r6.getSize()
            float r6 = (float) r6
            float r6 = r6 / r21
        L464:
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            int r7 = C3.d0.f1720a
            java.util.Locale r7 = java.util.Locale.US
            java.lang.String r8 = "<span style='font-size:%.2fpx;'>"
            java.lang.String r6 = java.lang.String.format(r7, r8, r6)
            goto L401
        L477:
            boolean r6 = r3 instanceof android.text.style.RelativeSizeSpan
            if (r6 == 0) goto L498
            r6 = r3
            android.text.style.RelativeSizeSpan r6 = (android.text.style.RelativeSizeSpan) r6
            float r6 = r6.getSizeChange()
            float r6 = r6 * r24
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            int r7 = C3.d0.f1720a
            java.util.Locale r7 = java.util.Locale.US
            java.lang.String r8 = "<span style='font-size:%.2f%%;'>"
            java.lang.String r6 = java.lang.String.format(r7, r8, r6)
            goto L401
        L498:
            boolean r6 = r3 instanceof android.text.style.TypefaceSpan
            if (r6 == 0) goto L4bb
            r6 = r3
            android.text.style.TypefaceSpan r6 = (android.text.style.TypefaceSpan) r6
            java.lang.String r6 = r6.getFamily()
            if (r6 == 0) goto L4b3
            int r7 = C3.d0.f1720a
            java.util.Locale r7 = java.util.Locale.US
            java.lang.String r7 = "<span style='font-family:\""
            java.lang.String r8 = "\";'>"
            java.lang.String r6 = F9.j.c(r7, r6, r8)
            goto L401
        L4b3:
            r40 = r10
            r43 = r11
            r6 = r16
            goto L56b
        L4bb:
            boolean r6 = r3 instanceof android.text.style.StyleSpan
            if (r6 == 0) goto L4dc
            r6 = r3
            android.text.style.StyleSpan r6 = (android.text.style.StyleSpan) r6
            int r6 = r6.getStyle()
            r7 = 1
            if (r6 == r7) goto L4d8
            r7 = 2
            if (r6 == r7) goto L4d4
            r7 = 3
            if (r6 == r7) goto L4d0
            goto L4b3
        L4d0:
            java.lang.String r6 = "<b><i>"
            goto L401
        L4d4:
            java.lang.String r6 = "<i>"
            goto L401
        L4d8:
            java.lang.String r6 = "<b>"
            goto L401
        L4dc:
            boolean r6 = r3 instanceof B3.g
            if (r6 == 0) goto L4fb
            r6 = r3
            B3.g r6 = (B3.g) r6
            int r6 = r6.f882b
            r7 = -1
            if (r6 == r7) goto L4f7
            r7 = 1
            if (r6 == r7) goto L4f3
            r7 = 2
            if (r6 == r7) goto L4ef
            goto L4b3
        L4ef:
            java.lang.String r6 = "<ruby style='ruby-position:under;'>"
            goto L401
        L4f3:
            java.lang.String r6 = "<ruby style='ruby-position:over;'>"
            goto L401
        L4f7:
            java.lang.String r6 = "<ruby style='ruby-position:unset;'>"
            goto L401
        L4fb:
            boolean r6 = r3 instanceof android.text.style.UnderlineSpan
            if (r6 == 0) goto L503
            java.lang.String r6 = "<u>"
            goto L401
        L503:
            boolean r6 = r3 instanceof B3.i
            if (r6 == 0) goto L4b3
            r6 = r3
            B3.i r6 = (B3.i) r6
            int r7 = r6.f886a
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r40 = r10
            int r10 = r6.f887b
            r43 = r11
            r11 = 1
            if (r10 == r11) goto L524
            r11 = 2
            if (r10 == r11) goto L51e
            goto L52a
        L51e:
            java.lang.String r10 = "open "
            r8.append(r10)
            goto L52a
        L524:
            r11 = 2
            java.lang.String r10 = "filled "
            r8.append(r10)
        L52a:
            if (r7 == 0) goto L54a
            r10 = 1
            if (r7 == r10) goto L544
            if (r7 == r11) goto L53e
            r10 = 3
            if (r7 == r10) goto L538
            r8.append(r12)
            goto L54f
        L538:
            java.lang.String r7 = "sesame"
            r8.append(r7)
            goto L54f
        L53e:
            java.lang.String r7 = "dot"
            r8.append(r7)
            goto L54f
        L544:
            java.lang.String r7 = "circle"
            r8.append(r7)
            goto L54f
        L54a:
            java.lang.String r7 = "none"
            r8.append(r7)
        L54f:
            java.lang.String r7 = r8.toString()
            int r6 = r6.f888c
            r11 = 2
            if (r6 == r11) goto L55b
            java.lang.String r6 = "over right"
            goto L55d
        L55b:
            java.lang.String r6 = "under left"
        L55d:
            java.lang.Object[] r6 = new java.lang.Object[]{r7, r6}
            int r7 = C3.d0.f1720a
            java.util.Locale r7 = java.util.Locale.US
            java.lang.String r8 = "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>"
            java.lang.String r6 = java.lang.String.format(r7, r8, r6)
        L56b:
            java.lang.String r7 = "</span>"
            if (r29 != 0) goto L595
            boolean r8 = r3 instanceof android.text.style.ForegroundColorSpan
            if (r8 != 0) goto L595
            boolean r8 = r3 instanceof android.text.style.BackgroundColorSpan
            if (r8 != 0) goto L595
            boolean r8 = r3 instanceof B3.e
            if (r8 != 0) goto L595
            boolean r8 = r3 instanceof android.text.style.AbsoluteSizeSpan
            if (r8 != 0) goto L595
            boolean r8 = r3 instanceof android.text.style.RelativeSizeSpan
            if (r8 != 0) goto L595
            boolean r8 = r3 instanceof B3.i
            if (r8 == 0) goto L588
            goto L595
        L588:
            boolean r8 = r3 instanceof android.text.style.TypefaceSpan
            if (r8 == 0) goto L59a
            r8 = r3
            android.text.style.TypefaceSpan r8 = (android.text.style.TypefaceSpan) r8
            java.lang.String r8 = r8.getFamily()
            if (r8 == 0) goto L597
        L595:
            r10 = 3
            goto L5e5
        L597:
            r7 = r16
            goto L595
        L59a:
            boolean r7 = r3 instanceof android.text.style.StyleSpan
            if (r7 == 0) goto L5ba
            r7 = r3
            android.text.style.StyleSpan r7 = (android.text.style.StyleSpan) r7
            int r7 = r7.getStyle()
            r10 = 1
            if (r7 == r10) goto L5b6
            r11 = 2
            if (r7 == r11) goto L5b2
            r10 = 3
            if (r7 == r10) goto L5af
            goto L5e3
        L5af:
            java.lang.String r7 = "</i></b>"
            goto L5e5
        L5b2:
            r10 = 3
            java.lang.String r7 = "</i>"
            goto L5e5
        L5b6:
            r10 = 3
            java.lang.String r7 = "</b>"
            goto L5e5
        L5ba:
            r10 = 3
            boolean r7 = r3 instanceof B3.g
            if (r7 == 0) goto L5dc
            r7 = r3
            B3.g r7 = (B3.g) r7
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r11 = "<rt>"
            r8.<init>(r11)
            java.lang.String r7 = r7.f881a
            java.lang.String r7 = androidx.media3.ui.b.a(r7)
            r8.append(r7)
            java.lang.String r7 = "</rt></ruby>"
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            goto L5e5
        L5dc:
            boolean r7 = r3 instanceof android.text.style.UnderlineSpan
            if (r7 == 0) goto L5e3
            java.lang.String r7 = "</u>"
            goto L5e5
        L5e3:
            r7 = r16
        L5e5:
            int r8 = r9.getSpanStart(r3)
            int r3 = r9.getSpanEnd(r3)
            if (r6 == 0) goto L621
            r7.getClass()
            androidx.media3.ui.b$b r11 = new androidx.media3.ui.b$b
            r11.<init>(r8, r3, r6, r7)
            java.lang.Object r6 = r1.get(r8)
            androidx.media3.ui.b$c r6 = (androidx.media3.ui.b.c) r6
            if (r6 != 0) goto L607
            androidx.media3.ui.b$c r6 = new androidx.media3.ui.b$c
            r6.<init>()
            r1.put(r8, r6)
        L607:
            java.util.ArrayList r6 = r6.f32115a
            r6.add(r11)
            java.lang.Object r6 = r1.get(r3)
            androidx.media3.ui.b$c r6 = (androidx.media3.ui.b.c) r6
            if (r6 != 0) goto L61c
            androidx.media3.ui.b$c r6 = new androidx.media3.ui.b$c
            r6.<init>()
            r1.put(r3, r6)
        L61c:
            java.util.ArrayList r3 = r6.f32116b
            r3.add(r11)
        L621:
            r25 = 1
            int r14 = r14 + 1
            r3 = r27
            r7 = r39
            r10 = r40
            r6 = r41
            r8 = r42
            r11 = r43
            goto L3e9
        L633:
            r41 = r6
            r42 = r8
            r40 = r10
            r43 = r11
            r10 = 3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r6 = r9.length()
            r3.<init>(r6)
            r6 = 0
            r7 = 0
        L647:
            int r8 = r1.size()
            if (r6 >= r8) goto L6a4
            int r8 = r1.keyAt(r6)
            java.lang.CharSequence r7 = r9.subSequence(r7, r8)
            java.lang.String r7 = androidx.media3.ui.b.a(r7)
            r3.append(r7)
            java.lang.Object r7 = r1.get(r8)
            androidx.media3.ui.b$c r7 = (androidx.media3.ui.b.c) r7
            java.util.ArrayList r11 = r7.f32116b
            L4.j r14 = androidx.media3.ui.b.C0378b.f32110f
            java.util.Collections.sort(r11, r14)
            java.util.ArrayList r11 = r7.f32116b
            java.util.Iterator r11 = r11.iterator()
        L66f:
            boolean r14 = r11.hasNext()
            if (r14 == 0) goto L681
            java.lang.Object r14 = r11.next()
            androidx.media3.ui.b$b r14 = (androidx.media3.ui.b.C0378b) r14
            java.lang.String r14 = r14.f32114d
            r3.append(r14)
            goto L66f
        L681:
            java.util.ArrayList r7 = r7.f32115a
            Bg.d r11 = androidx.media3.ui.b.C0378b.f32109e
            java.util.Collections.sort(r7, r11)
            java.util.Iterator r7 = r7.iterator()
        L68c:
            boolean r11 = r7.hasNext()
            if (r11 == 0) goto L69e
            java.lang.Object r11 = r7.next()
            androidx.media3.ui.b$b r11 = (androidx.media3.ui.b.C0378b) r11
            java.lang.String r11 = r11.f32113c
            r3.append(r11)
            goto L68c
        L69e:
            r25 = 1
            int r6 = r6 + 1
            r7 = r8
            goto L647
        L6a4:
            int r1 = r9.length()
            java.lang.CharSequence r1 = r9.subSequence(r7, r1)
            java.lang.String r1 = androidx.media3.ui.b.a(r1)
            r3.append(r1)
            androidx.media3.ui.b$a r1 = new androidx.media3.ui.b$a
            java.lang.String r3 = r3.toString()
            r1.<init>(r3, r0)
        L6bc:
            java.lang.Integer r27 = java.lang.Integer.valueOf(r26)
            java.lang.Float r29 = java.lang.Float.valueOf(r40)
            java.lang.Integer r38 = java.lang.Integer.valueOf(r38)
            java.lang.Integer r39 = java.lang.Integer.valueOf(r20)
            float r0 = r5.f849q
            int r3 = (r0 > r22 ? 1 : (r0 == r22 ? 0 : -1))
            if (r3 == 0) goto L6f3
            r11 = 2
            if (r15 == r11) goto L6dc
            r7 = 1
            if (r15 != r7) goto L6d9
            goto L6dc
        L6d9:
            java.lang.String r3 = "skewX"
            goto L6de
        L6dc:
            java.lang.String r3 = "skewY"
        L6de:
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r3, r0}
            int r3 = C3.d0.f1720a
            java.util.Locale r3 = java.util.Locale.US
            java.lang.String r6 = "%s(%.2fdeg)"
            java.lang.String r0 = java.lang.String.format(r3, r6, r0)
            r40 = r0
            goto L6f5
        L6f3:
            r40 = r42
        L6f5:
            java.lang.Object[] r0 = new java.lang.Object[]{r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40}
            java.util.Locale r3 = java.util.Locale.US
            java.lang.String r6 = "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>"
            java.lang.String r0 = java.lang.String.format(r3, r6, r0)
            r4.append(r0)
            android.text.Layout$Alignment r0 = r5.f836c
            if (r0 == 0) goto L709
            goto L70b
        L709:
            android.text.Layout$Alignment r0 = r5.f835b
        L70b:
            if (r0 != 0) goto L710
            r3 = r13
            r11 = 2
            goto L726
        L710:
            int[] r3 = androidx.media3.ui.c.a.f32129a
            int r0 = r0.ordinal()
            r0 = r3[r0]
            r7 = 1
            if (r0 == r7) goto L723
            r11 = 2
            if (r0 == r11) goto L720
            r3 = r13
            goto L726
        L720:
            r3 = r43
            goto L726
        L723:
            r11 = 2
            r3 = r23
        L726:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = "<span class='default_bg' style='display:inline-block;text-align:"
            r0.<init>(r5)
            r0.append(r3)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r4.append(r0)
            java.lang.String r0 = r1.f32107a
            r4.append(r0)
            java.lang.String r0 = "</span></div>"
            r4.append(r0)
            r25 = 1
            int r3 = r26 + 1
            r1 = r44
            r0 = r18
            r2 = r25
            r6 = r41
            r8 = r42
            goto L1ab
        L754:
            java.lang.String r0 = "</div>"
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            return r0
    }

    public final void d() {
            r4 = this;
            java.lang.String r0 = r4.c()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "(function() { document.body.innerHTML = '"
            r1.<init>(r2)
            java.lang.String r2 = "\\"
            java.lang.String r3 = "\\\\"
            java.lang.String r0 = r0.replace(r2, r3)
            java.lang.String r2 = "'"
            java.lang.String r3 = "\\'"
            java.lang.String r0 = r0.replace(r2, r3)
            java.lang.String r2 = "\""
            java.lang.String r3 = "\\\""
            java.lang.String r0 = r0.replace(r2, r3)
            java.lang.String r2 = "\n"
            java.lang.String r3 = "\\n"
            java.lang.String r0 = r0.replace(r2, r3)
            java.lang.String r2 = "\r"
            java.lang.String r3 = "\\r"
            java.lang.String r0 = r0.replace(r2, r3)
            r1.append(r0)
            java.lang.String r0 = "';})()"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            L4.r r4 = r4.f32118b
            r1 = 0
            r4.evaluateJavascript(r0, r1)
            return
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            super.onLayout(r1, r2, r3, r4, r5)
            if (r1 == 0) goto L10
            java.util.List<B3.a> r1 = r0.f32119c
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L10
            r0.d()
        L10:
            return
    }
}
