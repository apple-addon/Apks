package androidx.media3.ui;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends android.view.View implements androidx.media3.ui.SubtitleView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f32096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.List<B3.a> f32097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f32098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public L4.b f32099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f32100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f32101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f32102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f32103h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f32104j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f32105k;
    public final float l;

    public a(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f32096a = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.f32097b = r0
            r0 = 1029329178(0x3d5a511a, float:0.0533)
            r1.f32098c = r0
            L4.b r0 = L4.b.f11570g
            r1.f32099d = r0
            r0 = 1045220557(0x3e4ccccd, float:0.2)
            r1.f32100e = r0
            android.content.res.Resources r2 = r2.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            float r2 = r2.density
            r1.l = r2
            return
    }

    @Override // androidx.media3.ui.SubtitleView.a
    public final void a(java.util.List r2, L4.b r3, java.util.List r4, float r5, float r6, float r7, float r8, float r9, float r10, float r11) {
            r1 = this;
            java.util.List r4 = L4.g.a(r2)
            java.util.stream.Stream r4 = r4.stream()
            L4.c r0 = new L4.c
            r0.<init>()
            java.util.stream.Stream r4 = r4.map(r0)
            java.util.stream.Collector r0 = java.util.stream.Collectors.toList()
            java.lang.Object r4 = r4.collect(r0)
            java.util.List r4 = (java.util.List) r4
            r1.f32097b = r4
            r1.f32099d = r3
            r1.f32098c = r5
            r1.f32100e = r6
            float r3 = r1.l
            float r7 = r7 * r3
            r1.f32101f = r7
            float r8 = r8 * r3
            r1.f32102g = r8
            float r9 = r9 * r3
            r1.f32103h = r9
            float r10 = r10 * r3
            r1.f32104j = r10
            float r11 = r11 * r3
            r1.f32105k = r11
        L34:
            java.util.ArrayList r3 = r1.f32096a
            int r4 = r3.size()
            int r5 = r2.size()
            if (r4 >= r5) goto L4d
            L4.k r4 = new L4.k
            android.content.Context r5 = r1.getContext()
            r4.<init>(r5)
            r3.add(r4)
            goto L34
        L4d:
            r1.invalidate()
            return
    }

    @Override // android.view.View
    public final void dispatchDraw(android.graphics.Canvas r58) {
            r57 = this;
            r0 = r57
            r1 = r58
            java.util.List<B3.a> r4 = r0.f32097b
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto Le
            goto L6c3
        Le:
            int r5 = r0.getHeight()
            int r6 = r0.getPaddingLeft()
            int r7 = r0.getPaddingTop()
            int r8 = r0.getWidth()
            int r9 = r0.getPaddingRight()
            int r8 = r8 - r9
            int r9 = r0.getPaddingBottom()
            int r9 = r5 - r9
            if (r9 <= r7) goto L6c3
            if (r8 > r6) goto L2f
            goto L6c3
        L2f:
            int r10 = r9 - r7
            float r11 = r0.f32098c
            r12 = 0
            float r11 = L4.l.b(r12, r5, r10, r11)
            r13 = 0
            int r14 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r14 > 0) goto L3f
            goto L6c3
        L3f:
            int r14 = r4.size()
            r15 = r12
        L44:
            if (r15 >= r14) goto L6c3
            java.lang.Object r16 = r4.get(r15)
            r17 = r13
            r13 = r16
            B3.a r13 = (B3.a) r13
            int r2 = r13.f848p
            r18 = 1065353216(0x3f800000, float:1.0)
            r12 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            if (r2 == r12) goto L92
            B3.a$a r2 = r13.a()
            r2.f858h = r3
            r2.f859i = r12
            r12 = 0
            r2.f853c = r12
            r20 = r3
            int r3 = r13.f839f
            float r12 = r13.f838e
            if (r3 != 0) goto L76
            float r3 = r18 - r12
            r2.f855e = r3
            r3 = 0
            r2.f856f = r3
            goto L7e
        L76:
            float r3 = -r12
            float r3 = r3 - r18
            r2.f855e = r3
            r3 = 1
            r2.f856f = r3
        L7e:
            int r3 = r13.f840g
            if (r3 == 0) goto L8a
            r12 = 2
            if (r3 == r12) goto L86
            goto L8d
        L86:
            r3 = 0
            r2.f857g = r3
            goto L8d
        L8a:
            r12 = 2
            r2.f857g = r12
        L8d:
            B3.a r13 = r2.a()
            goto L94
        L92:
            r20 = r3
        L94:
            int r2 = r13.f846n
            float r3 = r13.f847o
            float r2 = L4.l.b(r2, r5, r10, r3)
            float r3 = r13.f838e
            int r12 = (r3 > r20 ? 1 : (r3 == r20 ? 0 : -1))
            r22 = r4
            int r4 = r13.f839f
            if (r12 == 0) goto La9
            r12 = 1
            if (r4 == r12) goto Lad
        La9:
            r12 = r5
            r23 = r6
            goto Lb4
        Lad:
            r12 = r5
            r23 = r6
            r5 = 0
            r26 = 0
            goto Lc5
        Lb4:
            double r5 = (double) r10
            r24 = 4587366580439587226(0x3fa999999999999a, double:0.05)
            double r5 = r5 * r24
            int r5 = (int) r5
            int r6 = r8 - r23
            r26 = r5
            double r5 = (double) r6
            double r5 = r5 * r24
            int r5 = (int) r5
        Lc5:
            java.util.ArrayList r6 = r0.f32096a
            java.lang.Object r6 = r6.get(r15)
            L4.k r6 = (L4.k) r6
            r24 = r5
            L4.b r5 = r0.f32099d
            r25 = r7
            float r7 = r0.f32100e
            r27 = r8
            float r8 = r0.f32101f
            r28 = r9
            float r9 = r0.f32102g
            r29 = r10
            float r10 = r0.f32103h
            r30 = r12
            float r12 = r0.f32104j
            r31 = r14
            float r14 = r0.f32105k
            int r0 = r23 + r26
            r32 = r15
            int r15 = r25 + r24
            r24 = r14
            int r14 = r27 - r26
            r33 = r12
            int r12 = r28 - r26
            r6.getClass()
            r26 = r10
            android.graphics.Bitmap r10 = r13.f837d
            r34 = r9
            if (r10 != 0) goto L106
            r9 = 1
        L103:
            r35 = r8
            goto L108
        L106:
            r9 = 0
            goto L103
        L108:
            java.lang.CharSequence r8 = r13.f834a
            if (r9 == 0) goto L128
            boolean r36 = android.text.TextUtils.isEmpty(r8)
            if (r36 == 0) goto L11a
            r0 = r1
            r1 = r11
        L114:
            r11 = 2
            r12 = 0
        L116:
            r19 = 1
            goto L6a9
        L11a:
            r36 = r7
            boolean r7 = r13.l
            if (r7 == 0) goto L123
            int r7 = r13.f845m
            goto L125
        L123:
            int r7 = r5.f11573c
        L125:
            r37 = r2
            goto L12d
        L128:
            r36 = r7
            r7 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            goto L125
        L12d:
            java.lang.CharSequence r2 = r6.f11606j
            r46 = r11
            android.text.TextPaint r11 = r6.f11602f
            r40 = r11
            float r11 = r13.f844k
            r38 = r11
            float r11 = r13.f843j
            r39 = r11
            int r11 = r13.f842i
            r41 = r11
            float r11 = r13.f841h
            r42 = r11
            int r11 = r13.f840g
            android.text.Layout$Alignment r13 = r13.f835b
            if (r2 == r8) goto L158
            if (r2 == 0) goto L154
            boolean r2 = r2.equals(r8)
            if (r2 == 0) goto L154
            goto L158
        L154:
            r43 = r11
            goto L23d
        L158:
            android.text.Layout$Alignment r2 = r6.f11607k
            boolean r2 = java.util.Objects.equals(r2, r13)
            if (r2 == 0) goto L154
            android.graphics.Bitmap r2 = r6.l
            if (r2 != r10) goto L154
            float r2 = r6.f11608m
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L154
            int r2 = r6.f11609n
            if (r2 != r4) goto L154
            int r2 = r6.f11610o
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r43 = r11
            java.lang.Integer r11 = java.lang.Integer.valueOf(r43)
            boolean r2 = r2.equals(r11)
            if (r2 == 0) goto L23d
            float r2 = r6.f11611p
            int r2 = (r2 > r42 ? 1 : (r2 == r42 ? 0 : -1))
            if (r2 != 0) goto L23d
            int r2 = r6.f11612q
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r41)
            boolean r2 = r2.equals(r11)
            if (r2 == 0) goto L23d
            float r2 = r6.f11613r
            int r2 = (r2 > r39 ? 1 : (r2 == r39 ? 0 : -1))
            if (r2 != 0) goto L23d
            float r2 = r6.f11614s
            int r2 = (r2 > r38 ? 1 : (r2 == r38 ? 0 : -1))
            if (r2 != 0) goto L23d
            int r2 = r6.f11615t
            int r11 = r5.f11571a
            if (r2 != r11) goto L23d
            int r2 = r6.f11616u
            int r11 = r5.f11572b
            if (r2 != r11) goto L23d
            int r2 = r6.f11617v
            if (r2 != r7) goto L23d
            int r2 = r6.f11618x
            int r11 = r5.f11574d
            if (r2 != r11) goto L23d
            int r2 = r6.w
            int r11 = r5.f11575e
            if (r2 != r11) goto L23d
            android.graphics.Typeface r2 = r40.getTypeface()
            android.graphics.Typeface r11 = r5.f11576f
            boolean r2 = java.util.Objects.equals(r2, r11)
            if (r2 == 0) goto L23d
            float r2 = r6.f11619y
            int r2 = (r2 > r46 ? 1 : (r2 == r46 ? 0 : -1))
            if (r2 != 0) goto L23d
            float r2 = r6.f11620z
            int r2 = (r2 > r37 ? 1 : (r2 == r37 ? 0 : -1))
            if (r2 != 0) goto L23d
            float r2 = r6.f11580A
            int r11 = (r2 > r36 ? 1 : (r2 == r36 ? 0 : -1))
            if (r11 != 0) goto L23d
            float r2 = r2 - r36
            float r2 = java.lang.Math.abs(r2)
            r11 = 953267991(0x38d1b717, float:1.0E-4)
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 >= 0) goto L23d
            float r2 = r6.f11581B
            float r2 = r2 - r35
            float r2 = java.lang.Math.abs(r2)
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 >= 0) goto L23d
            float r2 = r6.f11582C
            float r2 = r2 - r34
            float r2 = java.lang.Math.abs(r2)
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 >= 0) goto L23d
            float r2 = r6.f11583D
            float r2 = r2 - r26
            float r2 = java.lang.Math.abs(r2)
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 >= 0) goto L23d
            float r2 = r6.f11584E
            float r2 = r2 - r33
            float r2 = java.lang.Math.abs(r2)
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 >= 0) goto L23d
            float r2 = r6.f11585F
            float r2 = r2 - r24
            float r2 = java.lang.Math.abs(r2)
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 >= 0) goto L23d
            int r2 = r6.f11586G
            if (r2 != r0) goto L23d
            int r2 = r6.f11587H
            if (r2 != r15) goto L23d
            int r2 = r6.f11588I
            if (r2 != r14) goto L23d
            int r2 = r6.f11589J
            if (r2 != r12) goto L23d
            r6.a(r1, r9)
            r0 = r1
            r1 = r46
            goto L114
        L23d:
            Tf.q r2 = L4.a.f11567a
            if (r8 != 0) goto L249
        L241:
            r47 = r9
            r44 = r12
            r50 = r14
            goto L3fa
        L249:
            int r2 = r8.length()
            r11 = 0
        L24e:
            if (r11 >= r2) goto L241
            int r44 = java.lang.Character.codePointAt(r8, r11)
            r45 = r2
            byte r2 = java.lang.Character.getDirectionality(r44)
            r47 = r11
            r11 = 1
            if (r2 == r11) goto L274
            r11 = 2
            if (r2 == r11) goto L274
            r11 = 16
            if (r2 == r11) goto L274
            r11 = 17
            if (r2 != r11) goto L26b
            goto L274
        L26b:
            int r2 = java.lang.Character.charCount(r44)
            int r11 = r2 + r47
            r2 = r45
            goto L24e
        L274:
            android.text.BidiFormatter r2 = android.text.BidiFormatter.getInstance()
            boolean r11 = r8 instanceof android.text.Spanned
            if (r11 == 0) goto L2a2
            r11 = r8
            android.text.Spanned r11 = (android.text.Spanned) r11
            int r1 = r8.length()
            r47 = r9
            java.lang.Class<java.lang.Object> r9 = java.lang.Object.class
            r44 = r12
            r12 = 0
            java.lang.Object[] r1 = r11.getSpans(r12, r1, r9)
            int r9 = r1.length
            int[] r9 = new int[r9]
            int r12 = r1.length
            int[] r12 = new int[r12]
            r21 = r1
            r1 = -1
            java.util.Arrays.fill(r9, r1)
            java.util.Arrays.fill(r12, r1)
            r1 = r21
            r21 = r9
            goto L2ab
        L2a2:
            r47 = r9
            r44 = r12
            r1 = 0
            r11 = 0
            r12 = 0
            r21 = 0
        L2ab:
            java.lang.String r9 = r8.toString()
            r45 = r12
            java.lang.String r12 = "\r\n"
            boolean r9 = r9.contains(r12)
            if (r9 == 0) goto L2c1
            Tf.q r9 = L4.a.f11568b
            java.util.List r8 = r9.b(r8)
            r9 = 2
            goto L2c8
        L2c1:
            Tf.q r9 = L4.a.f11567a
            java.util.List r8 = r9.b(r8)
            r9 = 1
        L2c8:
            java.util.ArrayList r12 = new java.util.ArrayList
            r48 = r8
            int r8 = r48.size()
            r12.<init>(r8)
            java.util.Iterator r8 = r48.iterator()
            r49 = r8
            r8 = 0
            r48 = 0
        L2dc:
            boolean r50 = r49.hasNext()
            if (r50 == 0) goto L37b
            java.lang.Object r50 = r49.next()
            r51 = r9
            r9 = r50
            java.lang.String r9 = (java.lang.String) r9
            r50 = r14
            android.text.TextDirectionHeuristic r14 = android.text.TextDirectionHeuristics.LTR
            java.lang.String r14 = r2.unicodeWrap(r9, r14)
            if (r1 == 0) goto L36e
            r11.getClass()
            r21.getClass()
            r45.getClass()
            int r52 = r14.length()
            int r53 = r9.length()
            int r52 = r52 - r53
            if (r52 <= 0) goto L30f
            r19 = 1
            int r48 = r48 + 1
        L30f:
            r53 = r2
            r54 = r9
            r2 = 0
        L314:
            int r9 = r1.length
            if (r2 >= r9) goto L35f
            r9 = r21[r2]
            if (r9 >= 0) goto L336
            r9 = r1[r2]
            int r9 = r11.getSpanStart(r9)
            if (r9 < r8) goto L336
            r9 = r1[r2]
            int r9 = r11.getSpanStart(r9)
            int r55 = r54.length()
            r56 = r2
            int r2 = r55 + r8
            if (r9 >= r2) goto L338
            r21[r56] = r48
            goto L338
        L336:
            r56 = r2
        L338:
            r2 = r45[r56]
            if (r2 >= 0) goto L35a
            r2 = r1[r56]
            int r2 = r11.getSpanEnd(r2)
            r19 = 1
            int r2 = r2 + (-1)
            if (r2 < r8) goto L35c
            r2 = r1[r56]
            int r2 = r11.getSpanEnd(r2)
            int r2 = r2 + (-1)
            int r9 = r54.length()
            int r9 = r9 + r8
            if (r2 >= r9) goto L35c
            r45[r56] = r48
            goto L35c
        L35a:
            r19 = 1
        L35c:
            int r2 = r56 + 1
            goto L314
        L35f:
            r19 = 1
            int r2 = r54.length()
            int r2 = r2 + r51
            int r2 = r2 + r8
            if (r52 <= 0) goto L36c
            int r48 = r48 + 1
        L36c:
            r8 = r2
            goto L370
        L36e:
            r53 = r2
        L370:
            r12.add(r14)
            r14 = r50
            r9 = r51
            r2 = r53
            goto L2dc
        L37b:
            r50 = r14
            android.text.SpannableStringBuilder r8 = new android.text.SpannableStringBuilder
            Tf.f r2 = L4.a.f11569c
            r2.getClass()
            java.util.Iterator r9 = r12.iterator()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r2.a(r12, r9)
            java.lang.String r2 = r12.toString()
            r8.<init>(r2)
            if (r1 == 0) goto L3fa
            r11.getClass()
            r21.getClass()
            r45.getClass()
            r2 = 0
        L3a3:
            int r9 = r1.length
            if (r2 >= r9) goto L3fa
            r9 = r1[r2]
            int r9 = r11.getSpanStart(r9)
            r12 = r21[r2]
            int r9 = r9 + r12
            r12 = r1[r2]
            int r12 = r11.getSpanEnd(r12)
            r14 = r45[r2]
            int r12 = r12 + r14
            r14 = r1[r2]
            int r14 = r11.getSpanFlags(r14)
            r48 = r1
            if (r9 < 0) goto L3da
            int r1 = r8.length()
            if (r9 >= r1) goto L3da
            if (r12 < 0) goto L3da
            int r1 = r8.length()
            if (r12 > r1) goto L3da
            r1 = r48[r2]
            r8.setSpan(r1, r9, r12, r14)
            r49 = r2
        L3d7:
            r19 = 1
            goto L3f5
        L3da:
            java.lang.String r1 = "Span out of bounds: start="
            java.lang.String r14 = ",end="
            r49 = r2
            java.lang.String r2 = ",len="
            java.lang.StringBuilder r1 = A.e.d(r1, r9, r14, r12, r2)
            int r2 = r8.length()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            C3.C1005x.g(r1)
            goto L3d7
        L3f5:
            int r2 = r49 + 1
            r1 = r48
            goto L3a3
        L3fa:
            r6.f11606j = r8
            r6.f11607k = r13
            r6.l = r10
            r6.f11608m = r3
            r6.f11609n = r4
            r1 = r43
            r6.f11610o = r1
            r1 = r42
            r6.f11611p = r1
            r1 = r41
            r6.f11612q = r1
            r1 = r39
            r6.f11613r = r1
            r1 = r38
            r6.f11614s = r1
            int r1 = r5.f11571a
            r6.f11615t = r1
            int r1 = r5.f11572b
            r6.f11616u = r1
            r6.f11617v = r7
            int r1 = r5.f11574d
            r6.f11618x = r1
            int r1 = r5.f11575e
            r6.w = r1
            android.graphics.Typeface r1 = r5.f11576f
            r2 = r40
            r2.setTypeface(r1)
            r1 = r46
            r6.f11619y = r1
            r3 = r37
            r6.f11620z = r3
            r3 = r36
            r6.f11580A = r3
            r3 = r35
            r6.f11581B = r3
            r3 = r34
            r6.f11582C = r3
            r3 = r26
            r6.f11583D = r3
            r3 = r33
            r6.f11584E = r3
            r3 = r24
            r6.f11585F = r3
            r6.f11586G = r0
            r6.f11587H = r15
            r8 = r50
            r6.f11588I = r8
            r9 = r44
            r6.f11589J = r9
            if (r47 == 0) goto L633
            java.lang.CharSequence r0 = r6.f11606j
            r0.getClass()
            java.lang.CharSequence r0 = r6.f11606j
            boolean r3 = r0 instanceof android.text.SpannableStringBuilder
            if (r3 == 0) goto L46d
            android.text.SpannableStringBuilder r0 = (android.text.SpannableStringBuilder) r0
            goto L474
        L46d:
            android.text.SpannableStringBuilder r0 = new android.text.SpannableStringBuilder
            java.lang.CharSequence r3 = r6.f11606j
            r0.<init>(r3)
        L474:
            int r3 = r6.f11588I
            int r4 = r6.f11586G
            int r3 = r3 - r4
            int r4 = r6.f11589J
            int r5 = r6.f11587H
            int r4 = r4 - r5
            float r5 = r6.f11619y
            r2.setTextSize(r5)
            float r5 = r6.f11619y
            r7 = 1040187392(0x3e000000, float:0.125)
            float r5 = r5 * r7
            r7 = 1056964608(0x3f000000, float:0.5)
            float r5 = r5 + r7
            int r5 = (int) r5
            r16 = 2
            int r7 = r5 * 2
            int r8 = r3 - r7
            float r9 = r6.f11581B
            int r9 = (int) r9
            int r8 = r8 - r9
            float r9 = r6.f11582C
            int r9 = (int) r9
            int r8 = r8 - r9
            float r9 = r6.f11613r
            int r10 = (r9 > r20 ? 1 : (r9 == r20 ? 0 : -1))
            if (r10 == 0) goto L4a3
            float r8 = (float) r8
            float r8 = r8 * r9
            int r8 = (int) r8
        L4a3:
            r41 = r8
            if (r41 > 0) goto L4af
            java.lang.String r0 = "Skipped drawing subtitle cue (insufficient space)"
            C3.C1005x.g(r0)
        L4ac:
            r12 = 0
            goto L62c
        L4af:
            float r8 = r6.f11620z
            int r8 = (r8 > r17 ? 1 : (r8 == r17 ? 0 : -1))
            if (r8 <= 0) goto L4c8
            android.text.style.AbsoluteSizeSpan r8 = new android.text.style.AbsoluteSizeSpan
            float r9 = r6.f11620z
            int r9 = (int) r9
            r8.<init>(r9)
            int r9 = r0.length()
            r10 = 16711680(0xff0000, float:2.3418052E-38)
            r12 = 0
            r0.setSpan(r8, r12, r9, r10)
            goto L4c9
        L4c8:
            r12 = 0
        L4c9:
            android.text.SpannableStringBuilder r8 = new android.text.SpannableStringBuilder
            r8.<init>(r0)
            int r9 = r6.f11618x
            r11 = 1
            if (r9 != r11) goto L4ea
            int r9 = r8.length()
            java.lang.Class<android.text.style.ForegroundColorSpan> r10 = android.text.style.ForegroundColorSpan.class
            java.lang.Object[] r9 = r8.getSpans(r12, r9, r10)
            android.text.style.ForegroundColorSpan[] r9 = (android.text.style.ForegroundColorSpan[]) r9
            int r10 = r9.length
            r12 = 0
        L4e1:
            if (r12 >= r10) goto L4ea
            r13 = r9[r12]
            r8.removeSpan(r13)
            int r12 = r12 + r11
            goto L4e1
        L4ea:
            android.text.Layout$Alignment r9 = r6.f11607k
            if (r9 != 0) goto L4f0
            android.text.Layout$Alignment r9 = android.text.Layout.Alignment.ALIGN_CENTER
        L4f0:
            r42 = r9
            android.text.StaticLayout r38 = new android.text.StaticLayout
            float r9 = r6.f11601e
            r45 = 1
            float r10 = r6.f11600d
            r39 = r0
            r40 = r2
            r44 = r9
            r43 = r10
            r38.<init>(r39, r40, r41, r42, r43, r44, r45)
            r0 = r38
            r9 = r42
            r6.f11590K = r0
            int r0 = r0.getHeight()
            android.text.StaticLayout r2 = r6.f11590K
            int r2 = r2.getLineCount()
            r10 = 0
            r11 = 0
        L517:
            if (r10 >= r2) goto L52e
            android.text.StaticLayout r12 = r6.f11590K
            float r12 = r12.getLineWidth(r10)
            double r12 = (double) r12
            double r12 = java.lang.Math.ceil(r12)
            int r12 = (int) r12
            int r11 = java.lang.Math.max(r12, r11)
            r19 = 1
            int r10 = r10 + 1
            goto L517
        L52e:
            int r11 = r11 + r7
            float r2 = (float) r11
            float r7 = r6.f11611p
            int r10 = (r7 > r20 ? 1 : (r7 == r20 ? 0 : -1))
            if (r10 == 0) goto L55a
            float r3 = (float) r3
            float r3 = r3 * r7
            int r3 = java.lang.Math.round(r3)
            int r7 = r6.f11586G
            int r3 = r3 + r7
            int r10 = r6.f11612q
            r12 = 1
            if (r10 == r12) goto L54a
            r12 = 2
            if (r10 == r12) goto L548
            goto L54e
        L548:
            int r3 = r3 - r11
            goto L54e
        L54a:
            r12 = 2
            int r3 = r3 * r12
            int r3 = r3 - r11
            int r3 = r3 / r12
        L54e:
            int r3 = java.lang.Math.max(r3, r7)
            int r11 = r11 + r3
            int r7 = r6.f11588I
            int r7 = java.lang.Math.min(r11, r7)
            goto L562
        L55a:
            r12 = 2
            int r3 = r3 - r11
            int r3 = r3 / r12
            int r7 = r6.f11586G
            int r3 = r3 + r7
            int r7 = r3 + r11
        L562:
            int r7 = r7 - r3
            if (r7 > 0) goto L56c
            java.lang.String r0 = "Skipped drawing subtitle cue (invalid horizontal positioning)"
            C3.C1005x.g(r0)
            goto L4ac
        L56c:
            float r10 = r6.f11608m
            int r11 = (r10 > r20 ? 1 : (r10 == r20 ? 0 : -1))
            if (r11 == 0) goto L5c7
            int r11 = r6.f11609n
            if (r11 != 0) goto L58e
            float r4 = (float) r4
            float r4 = r4 * r10
            int r4 = java.lang.Math.round(r4)
            int r10 = r6.f11587H
            int r4 = r4 + r10
            int r10 = r6.f11610o
            r12 = 2
            if (r10 != r12) goto L586
            int r4 = r4 - r0
            goto L58c
        L586:
            r11 = 1
            if (r10 != r11) goto L58c
            int r4 = r4 * r12
            int r4 = r4 - r0
            int r4 = r4 / r12
        L58c:
            r12 = 0
            goto L5b8
        L58e:
            android.text.StaticLayout r4 = r6.f11590K
            r12 = 0
            int r4 = r4.getLineBottom(r12)
            android.text.StaticLayout r10 = r6.f11590K
            int r10 = r10.getLineTop(r12)
            int r4 = r4 - r10
            float r10 = r6.f11608m
            int r11 = (r10 > r17 ? 1 : (r10 == r17 ? 0 : -1))
            if (r11 < 0) goto L5ac
            float r4 = (float) r4
            float r10 = r10 * r4
            int r4 = java.lang.Math.round(r10)
            int r10 = r6.f11587H
            int r4 = r4 + r10
            goto L5b8
        L5ac:
            float r10 = r10 + r18
            float r4 = (float) r4
            float r10 = r10 * r4
            int r4 = java.lang.Math.round(r10)
            int r10 = r6.f11589J
            int r4 = r4 + r10
            int r4 = r4 - r0
        L5b8:
            int r10 = r4 + r0
            int r11 = r6.f11589J
            if (r10 <= r11) goto L5c1
            int r4 = r11 - r0
            goto L5d2
        L5c1:
            int r10 = r6.f11587H
            if (r4 >= r10) goto L5d2
            r4 = r10
            goto L5d2
        L5c7:
            r12 = 0
            int r10 = r6.f11589J
            int r10 = r10 - r0
            float r4 = (float) r4
            float r11 = r6.f11580A
            float r4 = r4 * r11
            int r4 = (int) r4
            int r4 = r10 - r4
        L5d2:
            float r10 = (float) r7
            int r11 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r11 >= 0) goto L5e6
            android.text.Layout$Alignment r11 = android.text.Layout.Alignment.ALIGN_CENTER
            if (r9 != r11) goto L5e0
            float r10 = r10 - r2
            r11 = 1073741824(0x40000000, float:2.0)
            float r10 = r10 / r11
            goto L5e8
        L5e0:
            android.text.Layout$Alignment r11 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            if (r9 != r11) goto L5e6
            float r10 = r10 - r2
            goto L5e8
        L5e6:
            r10 = r17
        L5e8:
            android.text.StaticLayout r38 = new android.text.StaticLayout
            float r11 = r6.f11601e
            r45 = 1
            float r13 = r6.f11600d
            r41 = r7
            r42 = r9
            r44 = r11
            r43 = r13
            r38.<init>(r39, r40, r41, r42, r43, r44, r45)
            r7 = r38
            r6.f11590K = r7
            android.text.StaticLayout r38 = new android.text.StaticLayout
            float r7 = r6.f11601e
            float r9 = r6.f11600d
            r44 = r7
            r39 = r8
            r43 = r9
            r38.<init>(r39, r40, r41, r42, r43, r44, r45)
            r7 = r38
            r6.f11591L = r7
            r6.f11592M = r3
            r6.f11593N = r4
            r6.f11594O = r5
            android.graphics.RectF r3 = r6.f11596Q
            float r4 = r6.f11581B
            float r4 = r10 - r4
            float r5 = r6.f11583D
            float r5 = -r5
            float r10 = r10 + r2
            float r2 = r6.f11582C
            float r10 = r10 + r2
            float r0 = (float) r0
            float r2 = r6.f11584E
            float r0 = r0 + r2
            r3.set(r4, r5, r10, r0)
        L62c:
            r11 = 2
        L62d:
            r0 = r58
            r2 = r47
            goto L6a4
        L633:
            r12 = 0
            android.graphics.Bitmap r0 = r6.l
            r0.getClass()
            android.graphics.Bitmap r0 = r6.l
            int r2 = r6.f11588I
            int r3 = r6.f11586G
            int r2 = r2 - r3
            int r4 = r6.f11589J
            int r5 = r6.f11587H
            int r4 = r4 - r5
            float r3 = (float) r3
            float r2 = (float) r2
            float r7 = r6.f11611p
            float r7 = r7 * r2
            float r7 = r7 + r3
            float r3 = (float) r5
            float r4 = (float) r4
            float r5 = r6.f11608m
            float r5 = r5 * r4
            float r5 = r5 + r3
            float r3 = r6.f11613r
            float r2 = r2 * r3
            int r2 = java.lang.Math.round(r2)
            float r3 = r6.f11614s
            int r8 = (r3 > r20 ? 1 : (r3 == r20 ? 0 : -1))
            if (r8 == 0) goto L664
            float r4 = r4 * r3
            int r0 = java.lang.Math.round(r4)
            goto L675
        L664:
            float r3 = (float) r2
            int r4 = r0.getHeight()
            float r4 = (float) r4
            int r0 = r0.getWidth()
            float r0 = (float) r0
            float r4 = r4 / r0
            float r4 = r4 * r3
            int r0 = java.lang.Math.round(r4)
        L675:
            int r3 = r6.f11612q
            r11 = 2
            if (r3 != r11) goto L67d
            float r3 = (float) r2
        L67b:
            float r7 = r7 - r3
            goto L684
        L67d:
            r4 = 1
            if (r3 != r4) goto L684
            int r3 = r2 / 2
            float r3 = (float) r3
            goto L67b
        L684:
            int r3 = java.lang.Math.round(r7)
            int r4 = r6.f11610o
            if (r4 != r11) goto L68f
            float r4 = (float) r0
        L68d:
            float r5 = r5 - r4
            goto L696
        L68f:
            r7 = 1
            if (r4 != r7) goto L696
            int r4 = r0 / 2
            float r4 = (float) r4
            goto L68d
        L696:
            int r4 = java.lang.Math.round(r5)
            android.graphics.Rect r5 = new android.graphics.Rect
            int r2 = r2 + r3
            int r0 = r0 + r4
            r5.<init>(r3, r4, r2, r0)
            r6.f11595P = r5
            goto L62d
        L6a4:
            r6.a(r0, r2)
            goto L116
        L6a9:
            int r15 = r32 + 1
            r11 = r1
            r13 = r17
            r4 = r22
            r6 = r23
            r7 = r25
            r8 = r27
            r9 = r28
            r10 = r29
            r5 = r30
            r14 = r31
            r1 = r0
            r0 = r57
            goto L44
        L6c3:
            return
    }
}
