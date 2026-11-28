package p330q;

/* JADX INFO: renamed from: q.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5745y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.widget.TextView f68906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p330q.V f68907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p330q.V f68908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p330q.V f68909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p330q.V f68910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p330q.V f68911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p330q.V f68912g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p330q.V f68913h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p330q.B f68914i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f68915j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f68916k;
    public android.graphics.Typeface l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f68917m;

    /* JADX INFO: renamed from: q.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends m2.g.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f68918a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f68919b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.ref.WeakReference f68920c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p330q.C5745y f68921d;

        public a(p330q.C5745y r1, int r2, int r3, java.lang.ref.WeakReference r4) {
                r0 = this;
                r0.f68921d = r1
                r0.f68918a = r2
                r0.f68919b = r3
                r0.f68920c = r4
                r0.<init>()
                return
        }

        @Override // m2.g.c
        public final void b(int r1) {
                r0 = this;
                return
        }

        @Override // m2.g.c
        public final void c(android.graphics.Typeface r3) {
                r2 = this;
                r0 = -1
                int r1 = r2.f68918a
                if (r1 == r0) goto L12
                int r0 = r2.f68919b
                r0 = r0 & 2
                if (r0 == 0) goto Ld
                r0 = 1
                goto Le
            Ld:
                r0 = 0
            Le:
                android.graphics.Typeface r3 = p330q.C5745y.d.a(r3, r1, r0)
            L12:
                q.y r0 = r2.f68921d
                boolean r1 = r0.f68917m
                if (r1 == 0) goto L3a
                r0.l = r3
                java.lang.ref.WeakReference r2 = r2.f68920c
                java.lang.Object r2 = r2.get()
                android.widget.TextView r2 = (android.widget.TextView) r2
                if (r2 == 0) goto L3a
                boolean r1 = r2.isAttachedToWindow()
                if (r1 == 0) goto L35
                int r0 = r0.f68915j
                q.z r1 = new q.z
                r1.<init>(r2, r3, r0)
                r2.post(r1)
                return
            L35:
                int r0 = r0.f68915j
                r2.setTypeface(r3, r0)
            L3a:
                return
        }
    }

    /* JADX INFO: renamed from: q.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public static android.os.LocaleList a(java.lang.String r0) {
                android.os.LocaleList r0 = android.os.LocaleList.forLanguageTags(r0)
                return r0
        }

        public static void b(android.widget.TextView r0, android.os.LocaleList r1) {
                r0.setTextLocales(r1)
                return
        }
    }

    /* JADX INFO: renamed from: q.y$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        public static int a(android.widget.TextView r0) {
                int r0 = r0.getAutoSizeStepGranularity()
                return r0
        }

        public static void b(android.widget.TextView r0, int r1, int r2, int r3, int r4) {
                r0.setAutoSizeTextTypeUniformWithConfiguration(r1, r2, r3, r4)
                return
        }

        public static void c(android.widget.TextView r0, int[] r1, int r2) {
                r0.setAutoSizeTextTypeUniformWithPresetSizes(r1, r2)
                return
        }

        public static boolean d(android.widget.TextView r0, java.lang.String r1) {
                boolean r0 = r0.setFontVariationSettings(r1)
                return r0
        }
    }

    /* JADX INFO: renamed from: q.y$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {
        public static android.graphics.Typeface a(android.graphics.Typeface r0, int r1, boolean r2) {
                android.graphics.Typeface r0 = android.graphics.Typeface.create(r0, r1, r2)
                return r0
        }
    }

    public C5745y(android.widget.TextView r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f68915j = r0
            r0 = -1
            r1.f68916k = r0
            r1.f68906a = r2
            q.B r0 = new q.B
            r0.<init>(r2)
            r1.f68914i = r0
            return
    }

    public static p330q.V c(android.content.Context r1, p330q.C5731j r2, int r3) {
            monitor-enter(r2)
            q.N r0 = r2.f68840a     // Catch: java.lang.Throwable -> L17
            android.content.res.ColorStateList r1 = r0.f(r1, r3)     // Catch: java.lang.Throwable -> L17
            monitor-exit(r2)
            if (r1 == 0) goto L15
            q.V r2 = new q.V
            r2.<init>()
            r3 = 1
            r2.f68784d = r3
            r2.f68781a = r1
            return r2
        L15:
            r1 = 0
            return r1
        L17:
            r1 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            throw r1
    }

    public final void a(android.graphics.drawable.Drawable r1, p330q.V r2) {
            r0 = this;
            if (r1 == 0) goto Ld
            if (r2 == 0) goto Ld
            android.widget.TextView r0 = r0.f68906a
            int[] r0 = r0.getDrawableState()
            p330q.C5731j.e(r1, r2, r0)
        Ld:
            return
    }

    public final void b() {
            r6 = this;
            q.V r0 = r6.f68907b
            r1 = 2
            r2 = 0
            android.widget.TextView r3 = r6.f68906a
            if (r0 != 0) goto L14
            q.V r0 = r6.f68908c
            if (r0 != 0) goto L14
            q.V r0 = r6.f68909d
            if (r0 != 0) goto L14
            q.V r0 = r6.f68910e
            if (r0 == 0) goto L36
        L14:
            android.graphics.drawable.Drawable[] r0 = r3.getCompoundDrawables()
            r4 = r0[r2]
            q.V r5 = r6.f68907b
            r6.a(r4, r5)
            r4 = 1
            r4 = r0[r4]
            q.V r5 = r6.f68908c
            r6.a(r4, r5)
            r4 = r0[r1]
            q.V r5 = r6.f68909d
            r6.a(r4, r5)
            r4 = 3
            r0 = r0[r4]
            q.V r4 = r6.f68910e
            r6.a(r0, r4)
        L36:
            q.V r0 = r6.f68911f
            if (r0 != 0) goto L40
            q.V r0 = r6.f68912g
            if (r0 == 0) goto L3f
            goto L40
        L3f:
            return
        L40:
            android.graphics.drawable.Drawable[] r0 = r3.getCompoundDrawablesRelative()
            r2 = r0[r2]
            q.V r3 = r6.f68911f
            r6.a(r2, r3)
            r0 = r0[r1]
            q.V r1 = r6.f68912g
            r6.a(r0, r1)
            return
    }

    public final android.content.res.ColorStateList d() {
            r0 = this;
            q.V r0 = r0.f68913h
            if (r0 == 0) goto L7
            android.content.res.ColorStateList r0 = r0.f68781a
            return r0
        L7:
            r0 = 0
            return r0
    }

    public final android.graphics.PorterDuff.Mode e() {
            r0 = this;
            q.V r0 = r0.f68913h
            if (r0 == 0) goto L7
            android.graphics.PorterDuff$Mode r0 = r0.f68782b
            return r0
        L7:
            r0 = 0
            return r0
    }

    @android.annotation.SuppressLint({"NewApi"})
    public final void f(android.util.AttributeSet r28, int r29) {
            r27 = this;
            r0 = r27
            r3 = r28
            r5 = r29
            r8 = 15
            r9 = 1
            android.widget.TextView r1 = r0.f68906a
            android.content.Context r10 = r1.getContext()
            q.j r11 = p330q.C5731j.a()
            int[] r2 = p191j.a.f59951h
            q.X r12 = p330q.X.f(r10, r3, r2, r5)
            r3 = r2
            android.content.Context r2 = r1.getContext()
            java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
            android.content.res.TypedArray r5 = r12.f68786b
            r7 = 0
            r4 = r28
            r6 = r29
            x2.E.i.b(r1, r2, r3, r4, r5, r6, r7)
            r7 = r1
            r3 = r4
            r5 = r6
            android.content.res.TypedArray r1 = r12.f68786b
            r13 = 0
            r14 = -1
            int r2 = r1.getResourceId(r13, r14)
            r15 = 3
            boolean r4 = r1.hasValue(r15)
            if (r4 == 0) goto L46
            int r4 = r1.getResourceId(r15, r13)
            q.V r4 = c(r10, r11, r4)
            r0.f68907b = r4
        L46:
            boolean r4 = r1.hasValue(r9)
            if (r4 == 0) goto L56
            int r4 = r1.getResourceId(r9, r13)
            q.V r4 = c(r10, r11, r4)
            r0.f68908c = r4
        L56:
            r4 = 4
            boolean r6 = r1.hasValue(r4)
            if (r6 == 0) goto L67
            int r6 = r1.getResourceId(r4, r13)
            q.V r6 = c(r10, r11, r6)
            r0.f68909d = r6
        L67:
            r6 = 2
            boolean r16 = r1.hasValue(r6)
            if (r16 == 0) goto L78
            int r4 = r1.getResourceId(r6, r13)
            q.V r4 = c(r10, r11, r4)
            r0.f68910e = r4
        L78:
            r4 = 5
            boolean r17 = r1.hasValue(r4)
            if (r17 == 0) goto L89
            int r6 = r1.getResourceId(r4, r13)
            q.V r6 = c(r10, r11, r6)
            r0.f68911f = r6
        L89:
            r6 = 6
            boolean r18 = r1.hasValue(r6)
            if (r18 == 0) goto L9a
            int r1 = r1.getResourceId(r6, r13)
            q.V r1 = c(r10, r11, r1)
            r0.f68912g = r1
        L9a:
            r12.g()
            android.text.method.TransformationMethod r1 = r7.getTransformationMethod()
            boolean r1 = r1 instanceof android.text.method.PasswordTransformationMethod
            int[] r12 = p191j.a.f59966y
            r4 = 14
            r15 = 13
            if (r2 == r14) goto Le9
            q.X r6 = new q.X
            android.content.res.TypedArray r2 = r10.obtainStyledAttributes(r2, r12)
            r6.<init>(r10, r2)
            if (r1 != 0) goto Lc5
            boolean r22 = r2.hasValue(r4)
            if (r22 == 0) goto Lc5
            boolean r22 = r2.getBoolean(r4, r13)
            r23 = r22
            r22 = 1
            goto Lc9
        Lc5:
            r22 = r13
            r23 = r22
        Lc9:
            r0.j(r10, r6)
            boolean r24 = r2.hasValue(r8)
            if (r24 == 0) goto Ld7
            java.lang.String r24 = r2.getString(r8)
            goto Ld9
        Ld7:
            r24 = 0
        Ld9:
            boolean r25 = r2.hasValue(r15)
            if (r25 == 0) goto Le4
            java.lang.String r2 = r2.getString(r15)
            goto Le5
        Le4:
            r2 = 0
        Le5:
            r6.g()
            goto Lf0
        Le9:
            r22 = r13
            r23 = r22
            r2 = 0
            r24 = 0
        Lf0:
            q.X r6 = new q.X
            android.content.res.TypedArray r12 = r10.obtainStyledAttributes(r3, r12, r5, r13)
            r6.<init>(r10, r12)
            if (r1 != 0) goto L107
            boolean r25 = r12.hasValue(r4)
            if (r25 == 0) goto L107
            boolean r23 = r12.getBoolean(r4, r13)
            r22 = 1
        L107:
            r4 = r23
            boolean r23 = r12.hasValue(r8)
            if (r23 == 0) goto L113
            java.lang.String r24 = r12.getString(r8)
        L113:
            boolean r23 = r12.hasValue(r15)
            if (r23 == 0) goto L11d
            java.lang.String r2 = r12.getString(r15)
        L11d:
            boolean r23 = r12.hasValue(r13)
            r8 = 0
            if (r23 == 0) goto L12d
            int r12 = r12.getDimensionPixelSize(r13, r14)
            if (r12 != 0) goto L12d
            r7.setTextSize(r13, r8)
        L12d:
            r0.j(r10, r6)
            r6.g()
            if (r1 != 0) goto L13a
            if (r22 == 0) goto L13a
            r7.setAllCaps(r4)
        L13a:
            android.graphics.Typeface r1 = r0.l
            if (r1 == 0) goto L14b
            int r4 = r0.f68916k
            if (r4 != r14) goto L148
            int r4 = r0.f68915j
            r7.setTypeface(r1, r4)
            goto L14b
        L148:
            r7.setTypeface(r1)
        L14b:
            if (r2 == 0) goto L150
            p330q.C5745y.c.d(r7, r2)
        L150:
            if (r24 == 0) goto L159
            android.os.LocaleList r1 = p330q.C5745y.b.a(r24)
            p330q.C5745y.b.b(r7, r1)
        L159:
            int[] r2 = p191j.a.f59952i
            q.B r12 = r0.f68914i
            android.content.Context r0 = r12.f68667h
            android.content.res.TypedArray r4 = r0.obtainStyledAttributes(r3, r2, r5, r13)
            r1 = r0
            android.widget.TextView r0 = r12.f68666g
            r6 = r1
            android.content.Context r1 = r0.getContext()
            r22 = r6
            r6 = 0
            r23 = r8
            r8 = 4
            r9 = 2
            r15 = 5
            x2.E.i.b(r0, r1, r2, r3, r4, r5, r6)
            boolean r0 = r4.hasValue(r15)
            if (r0 == 0) goto L182
            int r0 = r4.getInt(r15, r13)
            r12.f68660a = r0
        L182:
            boolean r0 = r4.hasValue(r8)
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r0 == 0) goto L18f
            float r0 = r4.getDimension(r8, r1)
            goto L190
        L18f:
            r0 = r1
        L190:
            boolean r5 = r4.hasValue(r9)
            if (r5 == 0) goto L19c
            float r5 = r4.getDimension(r9, r1)
        L19a:
            r6 = 1
            goto L19e
        L19c:
            r5 = r1
            goto L19a
        L19e:
            boolean r8 = r4.hasValue(r6)
            if (r8 == 0) goto L1aa
            float r8 = r4.getDimension(r6, r1)
        L1a8:
            r6 = 3
            goto L1ac
        L1aa:
            r8 = r1
            goto L1a8
        L1ac:
            boolean r18 = r4.hasValue(r6)
            if (r18 == 0) goto L1fd
            int r15 = r4.getResourceId(r6, r13)
            if (r15 <= 0) goto L1fd
            android.content.res.Resources r6 = r4.getResources()
            android.content.res.TypedArray r6 = r6.obtainTypedArray(r15)
            int r15 = r6.length()
            r21 = r13
            int[] r13 = new int[r15]
            if (r15 <= 0) goto L1f9
            r9 = r21
        L1cc:
            if (r9 >= r15) goto L1d8
            int r26 = r6.getDimensionPixelSize(r9, r14)
            r13[r9] = r26
            r14 = 1
            int r9 = r9 + r14
            r14 = -1
            goto L1cc
        L1d8:
            r14 = 1
            int[] r9 = p330q.B.a(r13)
            r12.f68664e = r9
            int r13 = r9.length
            if (r13 <= 0) goto L1e4
            r15 = r14
            goto L1e6
        L1e4:
            r15 = r21
        L1e6:
            r12.f68665f = r15
            if (r15 == 0) goto L1f9
            r12.f68660a = r14
            r15 = r9[r21]
            float r15 = (float) r15
            r12.f68662c = r15
            int r13 = r13 - r14
            r9 = r9[r13]
            float r9 = (float) r9
            r12.f68663d = r9
            r12.f68661b = r1
        L1f9:
            r6.recycle()
            goto L1ff
        L1fd:
            r21 = r13
        L1ff:
            r4.recycle()
            boolean r4 = r12.b()
            if (r4 == 0) goto L2e5
            int r4 = r12.f68660a
            r14 = 1
            if (r4 != r14) goto L2e9
            boolean r4 = r12.f68665f
            if (r4 != 0) goto L2a1
            android.content.res.Resources r4 = r22.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            int r6 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r6 != 0) goto L225
            r5 = 1094713344(0x41400000, float:12.0)
            r9 = 2
            float r5 = android.util.TypedValue.applyDimension(r9, r5, r4)
            goto L226
        L225:
            r9 = 2
        L226:
            int r6 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r6 != 0) goto L230
            r6 = 1121976320(0x42e00000, float:112.0)
            float r8 = android.util.TypedValue.applyDimension(r9, r6, r4)
        L230:
            int r4 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r4 != 0) goto L236
            r0 = 1065353216(0x3f800000, float:1.0)
        L236:
            int r4 = (r5 > r23 ? 1 : (r5 == r23 ? 0 : -1))
            java.lang.String r6 = "px) is less or equal to (0px)"
            if (r4 <= 0) goto L28a
            int r4 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r4 <= 0) goto L269
            int r4 = (r0 > r23 ? 1 : (r0 == r23 ? 0 : -1))
            if (r4 <= 0) goto L252
            r14 = 1
            r12.f68660a = r14
            r12.f68662c = r5
            r12.f68663d = r8
            r12.f68661b = r0
            r0 = r21
            r12.f68665f = r0
            goto L2a1
        L252:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "The auto-size step granularity ("
            r2.<init>(r3)
            r2.append(r0)
            r2.append(r6)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L269:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Maximum auto-size text size ("
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r2 = "px) is less or equal to minimum auto-size text size ("
            r1.append(r2)
            r1.append(r5)
            java.lang.String r2 = "px)"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L28a:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Minimum auto-size text size ("
            r1.<init>(r2)
            r1.append(r5)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L2a1:
            boolean r0 = r12.b()
            if (r0 == 0) goto L2e9
            int r0 = r12.f68660a
            r14 = 1
            if (r0 != r14) goto L2e9
            boolean r0 = r12.f68665f
            if (r0 == 0) goto L2b5
            int[] r0 = r12.f68664e
            int r0 = r0.length
            if (r0 != 0) goto L2e9
        L2b5:
            float r0 = r12.f68663d
            float r4 = r12.f68662c
            float r0 = r0 - r4
            float r4 = r12.f68661b
            float r0 = r0 / r4
            double r4 = (double) r0
            double r4 = java.lang.Math.floor(r4)
            int r0 = (int) r4
            r20 = 1
            int r0 = r0 + 1
            int[] r4 = new int[r0]
            r5 = 0
        L2ca:
            if (r5 >= r0) goto L2de
            float r6 = r12.f68662c
            float r8 = (float) r5
            float r9 = r12.f68661b
            float r8 = r8 * r9
            float r8 = r8 + r6
            int r6 = java.lang.Math.round(r8)
            r4[r5] = r6
            int r5 = r5 + 1
            r20 = 1
            goto L2ca
        L2de:
            int[] r0 = p330q.B.a(r4)
            r12.f68664e = r0
            goto L2e9
        L2e5:
            r0 = r21
            r12.f68660a = r0
        L2e9:
            int r0 = r12.f68660a
            if (r0 == 0) goto L316
            int[] r0 = r12.f68664e
            int r4 = r0.length
            if (r4 <= 0) goto L316
            int r4 = p330q.C5745y.c.a(r7)
            float r4 = (float) r4
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 == 0) goto L312
            float r0 = r12.f68662c
            int r0 = java.lang.Math.round(r0)
            float r4 = r12.f68663d
            int r4 = java.lang.Math.round(r4)
            float r5 = r12.f68661b
            int r5 = java.lang.Math.round(r5)
            r6 = 0
            p330q.C5745y.c.b(r7, r0, r4, r5, r6)
            goto L316
        L312:
            r6 = 0
            p330q.C5745y.c.c(r7, r0, r6)
        L316:
            android.content.res.TypedArray r0 = r10.obtainStyledAttributes(r3, r2)
            r2 = 8
            r3 = -1
            int r2 = r0.getResourceId(r2, r3)
            if (r2 == r3) goto L32a
            android.graphics.drawable.Drawable r2 = r11.b(r10, r2)
        L327:
            r4 = 13
            goto L32c
        L32a:
            r2 = 0
            goto L327
        L32c:
            int r4 = r0.getResourceId(r4, r3)
            if (r4 == r3) goto L337
            android.graphics.drawable.Drawable r4 = r11.b(r10, r4)
            goto L338
        L337:
            r4 = 0
        L338:
            r5 = 9
            int r5 = r0.getResourceId(r5, r3)
            if (r5 == r3) goto L346
            android.graphics.drawable.Drawable r5 = r11.b(r10, r5)
        L344:
            r6 = 6
            goto L348
        L346:
            r5 = 0
            goto L344
        L348:
            int r6 = r0.getResourceId(r6, r3)
            if (r6 == r3) goto L353
            android.graphics.drawable.Drawable r6 = r11.b(r10, r6)
            goto L354
        L353:
            r6 = 0
        L354:
            r8 = 10
            int r8 = r0.getResourceId(r8, r3)
            if (r8 == r3) goto L361
            android.graphics.drawable.Drawable r8 = r11.b(r10, r8)
            goto L362
        L361:
            r8 = 0
        L362:
            r9 = 7
            int r9 = r0.getResourceId(r9, r3)
            if (r9 == r3) goto L36e
            android.graphics.drawable.Drawable r3 = r11.b(r10, r9)
            goto L36f
        L36e:
            r3 = 0
        L36f:
            if (r8 != 0) goto L3c6
            if (r3 == 0) goto L374
            goto L3c6
        L374:
            if (r2 != 0) goto L37c
            if (r4 != 0) goto L37c
            if (r5 != 0) goto L37c
            if (r6 == 0) goto L3e9
        L37c:
            android.graphics.drawable.Drawable[] r3 = r7.getCompoundDrawablesRelative()
            r21 = 0
            r8 = r3[r21]
            if (r8 != 0) goto L38c
            r24 = 2
            r9 = r3[r24]
            if (r9 == 0) goto L38f
        L38c:
            r19 = 3
            goto L3b1
        L38f:
            android.graphics.drawable.Drawable[] r3 = r7.getCompoundDrawables()
            if (r2 == 0) goto L396
            goto L398
        L396:
            r2 = r3[r21]
        L398:
            if (r4 == 0) goto L39b
            goto L39f
        L39b:
            r20 = 1
            r4 = r3[r20]
        L39f:
            if (r5 == 0) goto L3a2
            goto L3a6
        L3a2:
            r24 = 2
            r5 = r3[r24]
        L3a6:
            if (r6 == 0) goto L3a9
            goto L3ad
        L3a9:
            r19 = 3
            r6 = r3[r19]
        L3ad:
            r7.setCompoundDrawablesWithIntrinsicBounds(r2, r4, r5, r6)
            goto L3e9
        L3b1:
            if (r4 == 0) goto L3b4
            goto L3b8
        L3b4:
            r20 = 1
            r4 = r3[r20]
        L3b8:
            if (r6 == 0) goto L3bd
        L3ba:
            r24 = 2
            goto L3c0
        L3bd:
            r6 = r3[r19]
            goto L3ba
        L3c0:
            r2 = r3[r24]
            r7.setCompoundDrawablesRelativeWithIntrinsicBounds(r8, r4, r2, r6)
            goto L3e9
        L3c6:
            android.graphics.drawable.Drawable[] r2 = r7.getCompoundDrawablesRelative()
            if (r8 == 0) goto L3cd
            goto L3d1
        L3cd:
            r21 = 0
            r8 = r2[r21]
        L3d1:
            if (r4 == 0) goto L3d4
            goto L3d8
        L3d4:
            r20 = 1
            r4 = r2[r20]
        L3d8:
            if (r3 == 0) goto L3db
            goto L3df
        L3db:
            r24 = 2
            r3 = r2[r24]
        L3df:
            if (r6 == 0) goto L3e2
            goto L3e6
        L3e2:
            r19 = 3
            r6 = r2[r19]
        L3e6:
            r7.setCompoundDrawablesRelativeWithIntrinsicBounds(r8, r4, r3, r6)
        L3e9:
            r2 = 11
            boolean r3 = r0.hasValue(r2)
            if (r3 == 0) goto L40c
            boolean r3 = r0.hasValue(r2)
            if (r3 == 0) goto L405
            r6 = 0
            int r3 = r0.getResourceId(r2, r6)
            if (r3 == 0) goto L405
            android.content.res.ColorStateList r3 = p235l2.a.b(r10, r3)
            if (r3 == 0) goto L405
            goto L409
        L405:
            android.content.res.ColorStateList r3 = r0.getColorStateList(r2)
        L409:
            r7.setCompoundDrawableTintList(r3)
        L40c:
            r2 = 12
            boolean r3 = r0.hasValue(r2)
            if (r3 == 0) goto L424
            r3 = -1
            int r2 = r0.getInt(r2, r3)
            r4 = 0
            android.graphics.PorterDuff$Mode r2 = p330q.F.c(r2, r4)
            r7.setCompoundDrawableTintMode(r2)
        L421:
            r2 = 15
            goto L426
        L424:
            r3 = -1
            goto L421
        L426:
            int r4 = r0.getDimensionPixelSize(r2, r3)
            r2 = 18
            int r2 = r0.getDimensionPixelSize(r2, r3)
            r3 = 19
            boolean r5 = r0.hasValue(r3)
            if (r5 == 0) goto L458
            android.util.TypedValue r5 = r0.peekValue(r3)
            if (r5 == 0) goto L450
            int r6 = r5.type
            r15 = 5
            if (r6 != r15) goto L450
            int r3 = r5.data
            r25 = 15
            r5 = r3 & 15
            float r3 = android.util.TypedValue.complexToFloat(r3)
            r6 = r5
            r5 = -1
            goto L45b
        L450:
            r5 = -1
            int r3 = r0.getDimensionPixelSize(r3, r5)
            float r3 = (float) r3
        L456:
            r6 = r5
            goto L45b
        L458:
            r5 = -1
            r3 = r1
            goto L456
        L45b:
            r0.recycle()
            if (r4 == r5) goto L466
            p133g1.c.e(r4)
            r7.setFirstBaselineToTopHeight(r4)
        L466:
            if (r2 == r5) goto L494
            p133g1.c.e(r2)
            android.text.TextPaint r0 = r7.getPaint()
            android.graphics.Paint$FontMetricsInt r0 = r0.getFontMetricsInt()
            boolean r4 = r7.getIncludeFontPadding()
            if (r4 == 0) goto L47c
            int r0 = r0.bottom
            goto L47e
        L47c:
            int r0 = r0.descent
        L47e:
            int r4 = java.lang.Math.abs(r0)
            if (r2 <= r4) goto L494
            int r2 = r2 - r0
            int r0 = r7.getPaddingLeft()
            int r4 = r7.getPaddingTop()
            int r5 = r7.getPaddingRight()
            r7.setPadding(r0, r4, r5, r2)
        L494:
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L4bd
            r5 = -1
            if (r6 != r5) goto L4a0
            int r0 = (int) r3
            B2.f.b(r7, r0)
            return
        L4a0:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L4aa
            B2.f.a.a(r7, r6, r3)
            return
        L4aa:
            android.content.res.Resources r0 = r7.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r6, r3, r0)
            int r0 = java.lang.Math.round(r0)
            B2.f.b(r7, r0)
        L4bd:
            return
    }

    public final void g(android.content.Context r6, int r7) {
            r5 = this;
            int[] r0 = p191j.a.f59966y
            q.X r1 = new q.X
            android.content.res.TypedArray r7 = r6.obtainStyledAttributes(r7, r0)
            r1.<init>(r6, r7)
            r0 = 14
            boolean r2 = r7.hasValue(r0)
            android.widget.TextView r3 = r5.f68906a
            r4 = 0
            if (r2 == 0) goto L1d
            boolean r0 = r7.getBoolean(r0, r4)
            r3.setAllCaps(r0)
        L1d:
            boolean r0 = r7.hasValue(r4)
            if (r0 == 0) goto L2e
            r0 = -1
            int r0 = r7.getDimensionPixelSize(r4, r0)
            if (r0 != 0) goto L2e
            r0 = 0
            r3.setTextSize(r4, r0)
        L2e:
            r5.j(r6, r1)
            r6 = 13
            boolean r0 = r7.hasValue(r6)
            if (r0 == 0) goto L42
            java.lang.String r6 = r7.getString(r6)
            if (r6 == 0) goto L42
            p330q.C5745y.c.d(r3, r6)
        L42:
            r1.g()
            android.graphics.Typeface r6 = r5.l
            if (r6 == 0) goto L4e
            int r5 = r5.f68915j
            r3.setTypeface(r6, r5)
        L4e:
            return
    }

    public final void h(android.content.res.ColorStateList r2) {
            r1 = this;
            q.V r0 = r1.f68913h
            if (r0 != 0) goto Lb
            q.V r0 = new q.V
            r0.<init>()
            r1.f68913h = r0
        Lb:
            q.V r0 = r1.f68913h
            r0.f68781a = r2
            if (r2 == 0) goto L13
            r2 = 1
            goto L14
        L13:
            r2 = 0
        L14:
            r0.f68784d = r2
            r1.f68907b = r0
            r1.f68908c = r0
            r1.f68909d = r0
            r1.f68910e = r0
            r1.f68911f = r0
            r1.f68912g = r0
            return
    }

    public final void i(android.graphics.PorterDuff.Mode r2) {
            r1 = this;
            q.V r0 = r1.f68913h
            if (r0 != 0) goto Lb
            q.V r0 = new q.V
            r0.<init>()
            r1.f68913h = r0
        Lb:
            q.V r0 = r1.f68913h
            r0.f68782b = r2
            if (r2 == 0) goto L13
            r2 = 1
            goto L14
        L13:
            r2 = 0
        L14:
            r0.f68783c = r2
            r1.f68907b = r0
            r1.f68908c = r0
            r1.f68909d = r0
            r1.f68910e = r0
            r1.f68911f = r0
            r1.f68912g = r0
            return
    }

    public final void j(android.content.Context r10, p330q.X r11) {
            r9 = this;
            int r0 = r9.f68915j
            android.content.res.TypedArray r1 = r11.f68786b
            r2 = 2
            int r0 = r1.getInt(r2, r0)
            r9.f68915j = r0
            r0 = 11
            r3 = -1
            int r0 = r1.getInt(r0, r3)
            r9.f68916k = r0
            if (r0 == r3) goto L1b
            int r0 = r9.f68915j
            r0 = r0 & r2
            r9.f68915j = r0
        L1b:
            r0 = 10
            boolean r4 = r1.hasValue(r0)
            r5 = 12
            r6 = 0
            r7 = 1
            if (r4 != 0) goto L52
            boolean r4 = r1.hasValue(r5)
            if (r4 == 0) goto L2e
            goto L52
        L2e:
            boolean r10 = r1.hasValue(r7)
            if (r10 == 0) goto Lc7
            r9.f68917m = r6
            int r10 = r1.getInt(r7, r7)
            if (r10 == r7) goto L4d
            if (r10 == r2) goto L48
            r11 = 3
            if (r10 == r11) goto L43
            goto Lc7
        L43:
            android.graphics.Typeface r10 = android.graphics.Typeface.MONOSPACE
            r9.l = r10
            return
        L48:
            android.graphics.Typeface r10 = android.graphics.Typeface.SERIF
            r9.l = r10
            return
        L4d:
            android.graphics.Typeface r10 = android.graphics.Typeface.SANS_SERIF
            r9.l = r10
            return
        L52:
            r4 = 0
            r9.l = r4
            boolean r4 = r1.hasValue(r5)
            if (r4 == 0) goto L5c
            r0 = r5
        L5c:
            int r4 = r9.f68916k
            int r5 = r9.f68915j
            boolean r10 = r10.isRestricted()
            if (r10 != 0) goto L9e
            java.lang.ref.WeakReference r10 = new java.lang.ref.WeakReference
            android.widget.TextView r8 = r9.f68906a
            r10.<init>(r8)
            q.y$a r8 = new q.y$a
            r8.<init>(r9, r4, r5, r10)
            int r10 = r9.f68915j     // Catch: java.lang.Throwable -> L9e
            android.graphics.Typeface r10 = r11.d(r0, r10, r8)     // Catch: java.lang.Throwable -> L9e
            if (r10 == 0) goto L95
            int r11 = r9.f68916k     // Catch: java.lang.Throwable -> L9e
            if (r11 == r3) goto L93
            android.graphics.Typeface r10 = android.graphics.Typeface.create(r10, r6)     // Catch: java.lang.Throwable -> L9e
            int r11 = r9.f68916k     // Catch: java.lang.Throwable -> L9e
            int r4 = r9.f68915j     // Catch: java.lang.Throwable -> L9e
            r4 = r4 & r2
            if (r4 == 0) goto L8b
            r4 = r7
            goto L8c
        L8b:
            r4 = r6
        L8c:
            android.graphics.Typeface r10 = p330q.C5745y.d.a(r10, r11, r4)     // Catch: java.lang.Throwable -> L9e
            r9.l = r10     // Catch: java.lang.Throwable -> L9e
            goto L95
        L93:
            r9.l = r10     // Catch: java.lang.Throwable -> L9e
        L95:
            android.graphics.Typeface r10 = r9.l     // Catch: java.lang.Throwable -> L9e
            if (r10 != 0) goto L9b
            r10 = r7
            goto L9c
        L9b:
            r10 = r6
        L9c:
            r9.f68917m = r10     // Catch: java.lang.Throwable -> L9e
        L9e:
            android.graphics.Typeface r10 = r9.l
            if (r10 != 0) goto Lc7
            java.lang.String r10 = r1.getString(r0)
            if (r10 == 0) goto Lc7
            int r11 = r9.f68916k
            if (r11 == r3) goto Lbf
            android.graphics.Typeface r10 = android.graphics.Typeface.create(r10, r6)
            int r11 = r9.f68916k
            int r0 = r9.f68915j
            r0 = r0 & r2
            if (r0 == 0) goto Lb8
            r6 = r7
        Lb8:
            android.graphics.Typeface r10 = p330q.C5745y.d.a(r10, r11, r6)
            r9.l = r10
            goto Lc7
        Lbf:
            int r11 = r9.f68915j
            android.graphics.Typeface r10 = android.graphics.Typeface.create(r10, r11)
            r9.l = r10
        Lc7:
            return
    }
}
