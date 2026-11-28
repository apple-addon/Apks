package A1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.text.TextPaint f119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.text.TextUtils.TruncateAt f120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public B1.d f123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.text.Layout f124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f128j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f129k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final android.graphics.Paint.FontMetricsInt f130m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f131n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C1.h[] f132o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final android.graphics.Rect f133p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public A1.o f134q;

    public D(java.lang.CharSequence r29, float r30, android.text.TextPaint r31, int r32, android.text.TextUtils.TruncateAt r33, int r34, boolean r35, int r36, int r37, int r38, int r39, int r40, int r41, A1.q r42) {
            r28 = this;
            r0 = r28
            r1 = r29
            r2 = r30
            r3 = r32
            r6 = r35
            r12 = 1
            r0.<init>()
            r4 = r31
            r0.f119a = r4
            r7 = r33
            r0.f120b = r7
            r0.f121c = r6
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>()
            r0.f133p = r5
            int r5 = r1.length()
            android.text.TextDirectionHeuristic r17 = A1.F.b(r34)
            android.text.Layout$Alignment r8 = A1.B.f116a
            r13 = 2
            if (r3 == 0) goto L45
            if (r3 == r12) goto L42
            if (r3 == r13) goto L3f
            r8 = 3
            if (r3 == r8) goto L3c
            r8 = 4
            if (r3 == r8) goto L39
            android.text.Layout$Alignment r3 = android.text.Layout.Alignment.ALIGN_NORMAL
            goto L47
        L39:
            android.text.Layout$Alignment r3 = A1.B.f117b
            goto L47
        L3c:
            android.text.Layout$Alignment r3 = A1.B.f116a
            goto L47
        L3f:
            android.text.Layout$Alignment r3 = android.text.Layout.Alignment.ALIGN_CENTER
            goto L47
        L42:
            android.text.Layout$Alignment r3 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            goto L47
        L45:
            android.text.Layout$Alignment r3 = android.text.Layout.Alignment.ALIGN_NORMAL
        L47:
            boolean r8 = r1 instanceof android.text.Spanned
            if (r8 == 0) goto L59
            r8 = r1
            android.text.Spanned r8 = (android.text.Spanned) r8
            r9 = -1
            java.lang.Class<C1.a> r10 = C1.a.class
            int r8 = r8.nextSpanTransition(r9, r5, r10)
            if (r8 >= r5) goto L59
            r5 = r12
            goto L5a
        L59:
            r5 = 0
        L5a:
            java.lang.String r8 = "TextLayout:initLayout"
            android.os.Trace.beginSection(r8)
            android.text.BoringLayout$Metrics r8 = r42.a()     // Catch: java.lang.Throwable -> L33d
            double r9 = (double) r2     // Catch: java.lang.Throwable -> L33d
            double r13 = java.lang.Math.ceil(r9)     // Catch: java.lang.Throwable -> L33d
            float r11 = (float) r13     // Catch: java.lang.Throwable -> L33d
            int r11 = (int) r11     // Catch: java.lang.Throwable -> L33d
            r13 = 33
            if (r8 == 0) goto Lb3
            float r14 = r42.c()     // Catch: java.lang.Throwable -> L33d
            int r2 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r2 > 0) goto Lb3
            if (r5 != 0) goto Lb3
            r0.l = r12     // Catch: java.lang.Throwable -> L33d
            if (r11 < 0) goto L7d
            goto L82
        L7d:
            java.lang.String r2 = "negative width"
            F1.a.a(r2)     // Catch: java.lang.Throwable -> L33d
        L82:
            if (r11 < 0) goto L85
            goto L8a
        L85:
            java.lang.String r2 = "negative ellipsized width"
            F1.a.a(r2)     // Catch: java.lang.Throwable -> L33d
        L8a:
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L33d
            if (r2 < r13) goto L98
            r5 = r8
            r8 = r11
            r2 = r4
            r4 = r3
            r3 = r11
            android.text.BoringLayout r2 = A1.h.a(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L33d
            goto Lb0
        L98:
            r4 = r3
            r5 = r8
            r3 = r11
            android.text.BoringLayout r1 = new android.text.BoringLayout     // Catch: java.lang.Throwable -> L33d
            r6 = 1065353216(0x3f800000, float:1.0)
            r7 = 0
            r11 = r3
            r2 = r29
            r10 = r33
            r9 = r35
            r8 = r5
            r5 = r4
            r4 = r3
            r3 = r31
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L33d
            r2 = r1
        Lb0:
            r7 = r36
            goto Le0
        Lb3:
            r4 = r3
            r3 = r11
            r1 = 0
            r0.l = r1     // Catch: java.lang.Throwable -> L33d
            r5 = r4
            int r4 = r29.length()     // Catch: java.lang.Throwable -> L33d
            double r6 = java.lang.Math.ceil(r9)     // Catch: java.lang.Throwable -> L33d
            float r2 = (float) r6     // Catch: java.lang.Throwable -> L33d
            int r9 = (int) r2     // Catch: java.lang.Throwable -> L33d
            r1 = r29
            r2 = r31
            r8 = r33
            r11 = r35
            r7 = r36
            r12 = r37
            r13 = r38
            r14 = r39
            r15 = r40
            r10 = r41
            r6 = r5
            r5 = r17
            android.text.StaticLayout r2 = A1.A.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L33d
            r17 = r5
        Le0:
            r0.f124f = r2     // Catch: java.lang.Throwable -> L33d
            android.os.Trace.endSection()
            int r1 = r2.getLineCount()
            int r1 = java.lang.Math.min(r1, r7)
            r0.f125g = r1
            r3 = 1
            int r4 = r1 + (-1)
            if (r1 >= r7) goto Lf6
        Lf4:
            r12 = 0
            goto L107
        Lf6:
            int r5 = r2.getEllipsisCount(r4)
            if (r5 > 0) goto L106
            int r5 = r2.getLineEnd(r4)
            int r6 = r29.length()
            if (r5 == r6) goto Lf4
        L106:
            r12 = r3
        L107:
            r0.f122d = r12
            java.lang.CharSequence r5 = r2.getText()
            boolean r5 = r5 instanceof android.text.Spanned
            if (r5 != 0) goto L112
            goto L12f
        L112:
            java.lang.CharSequence r5 = r2.getText()
            java.lang.String r7 = "null cannot be cast to non-null type android.text.Spanned"
            kotlin.jvm.internal.l.e(r5, r7)
            android.text.Spanned r5 = (android.text.Spanned) r5
            java.lang.Class<C1.h> r8 = C1.h.class
            boolean r5 = com.apple.android.music.library3.librarypin.p.j(r5, r8)
            if (r5 != 0) goto L132
            java.lang.CharSequence r5 = r2.getText()
            int r5 = r5.length()
            if (r5 <= 0) goto L132
        L12f:
            r5 = 0
            r9 = 0
            goto L14a
        L132:
            java.lang.CharSequence r5 = r2.getText()
            kotlin.jvm.internal.l.e(r5, r7)
            android.text.Spanned r5 = (android.text.Spanned) r5
            java.lang.CharSequence r7 = r2.getText()
            int r7 = r7.length()
            r9 = 0
            java.lang.Object[] r5 = r5.getSpans(r9, r7, r8)
            C1.h[] r5 = (C1.h[]) r5
        L14a:
            r0.f132o = r5
            if (r5 == 0) goto L165
            java.lang.Object r7 = p042bi.n.S(r5)
            C1.h r7 = (C1.h) r7
            if (r7 == 0) goto L165
            boolean r8 = r7.f1565c
            if (r8 == 0) goto L161
            int r7 = r7.f1568f
            r8 = 2
            if (r7 != r8) goto L162
            r12 = r3
            goto L163
        L161:
            r8 = 2
        L162:
            r12 = r9
        L163:
            r14 = r12
            goto L167
        L165:
            r8 = 2
            r14 = r9
        L167:
            if (r5 == 0) goto L17b
            java.lang.Object r7 = p042bi.n.S(r5)
            C1.h r7 = (C1.h) r7
            if (r7 == 0) goto L17b
            boolean r10 = r7.f1566d
            if (r10 == 0) goto L17b
            int r7 = r7.f1568f
            if (r7 != r8) goto L17b
            r12 = r3
            goto L17c
        L17b:
            r12 = r9
        L17c:
            if (r14 == 0) goto L18d
            if (r12 == 0) goto L18d
            long r1 = A1.F.f136b
            r30 = 32
            r31 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r15 = 33
            goto L229
        L18d:
            if (r35 != 0) goto L20c
            boolean r8 = r0.l
            if (r8 == 0) goto L1a3
            r8 = r2
            android.text.BoringLayout r8 = (android.text.BoringLayout) r8
            int r13 = android.os.Build.VERSION.SDK_INT
            r15 = 33
            if (r13 < r15) goto L1a1
            boolean r8 = A1.g.c(r8)
            goto L1b2
        L1a1:
            r8 = r9
            goto L1b2
        L1a3:
            r15 = 33
            r8 = r2
            android.text.StaticLayout r8 = (android.text.StaticLayout) r8
            int r13 = android.os.Build.VERSION.SDK_INT
            if (r13 < r15) goto L1b1
            boolean r8 = A1.t.b(r8)
            goto L1b2
        L1b1:
            r8 = r3
        L1b2:
            if (r8 == 0) goto L1bc
            r30 = 32
            r31 = 4294967295(0xffffffff, double:2.1219957905E-314)
            goto L215
        L1bc:
            android.text.TextPaint r8 = r2.getPaint()
            java.lang.CharSequence r13 = r2.getText()
            int r6 = r2.getLineStart(r9)
            r30 = 32
            int r7 = r2.getLineEnd(r9)
            android.graphics.Rect r6 = A1.r.a(r8, r13, r6, r7)
            int r7 = r2.getLineAscent(r9)
            r31 = 4294967295(0xffffffff, double:2.1219957905E-314)
            int r10 = r6.top
            if (r10 >= r7) goto L1e1
            int r7 = r7 - r10
            goto L1e5
        L1e1:
            int r7 = r2.getTopPadding()
        L1e5:
            if (r1 != r3) goto L1e8
            goto L1f4
        L1e8:
            int r1 = r2.getLineStart(r4)
            int r6 = r2.getLineEnd(r4)
            android.graphics.Rect r6 = A1.r.a(r8, r13, r1, r6)
        L1f4:
            int r1 = r2.getLineDescent(r4)
            int r6 = r6.bottom
            if (r6 <= r1) goto L1fe
            int r6 = r6 - r1
            goto L202
        L1fe:
            int r6 = r2.getBottomPadding()
        L202:
            if (r7 != 0) goto L207
            if (r6 != 0) goto L207
            goto L215
        L207:
            long r1 = A1.F.a(r7, r6)
            goto L217
        L20c:
            r30 = 32
            r31 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r15 = 33
        L215:
            long r1 = A1.F.f136b
        L217:
            if (r14 == 0) goto L21b
            r14 = r9
            goto L21e
        L21b:
            long r6 = r1 >> r30
            int r14 = (int) r6
        L21e:
            if (r12 == 0) goto L222
            r1 = r9
            goto L225
        L222:
            long r1 = r1 & r31
            int r1 = (int) r1
        L225:
            long r1 = A1.F.a(r14, r1)
        L229:
            if (r5 == 0) goto L259
            int r6 = r5.length
            r7 = r9
            r8 = r7
            r14 = r8
        L22f:
            if (r14 >= r6) goto L24d
            r10 = r5[r14]
            int r11 = r10.f1573k
            if (r11 >= 0) goto L23f
            int r11 = java.lang.Math.abs(r11)
            int r7 = java.lang.Math.max(r7, r11)
        L23f:
            int r10 = r10.l
            if (r10 >= 0) goto L24b
            int r8 = java.lang.Math.abs(r10)
            int r8 = java.lang.Math.max(r7, r8)
        L24b:
            int r14 = r14 + r3
            goto L22f
        L24d:
            if (r7 != 0) goto L254
            if (r8 != 0) goto L254
            long r5 = A1.F.f136b
            goto L25b
        L254:
            long r5 = A1.F.a(r7, r8)
            goto L25b
        L259:
            long r5 = A1.F.f136b
        L25b:
            long r7 = r1 >> r30
            int r7 = (int) r7
            long r10 = r5 >> r30
            int r8 = (int) r10
            int r7 = java.lang.Math.max(r7, r8)
            r0.f126h = r7
            long r1 = r1 & r31
            int r1 = (int) r1
            long r5 = r5 & r31
            int r2 = (int) r5
            int r1 = java.lang.Math.max(r1, r2)
            r0.f127i = r1
            android.text.TextPaint r14 = r0.f119a
            C1.h[] r1 = r0.f132o
            int r2 = r0.f125g
            int r2 = r2 - r3
            android.text.Layout r3 = r0.f124f
            int r5 = r3.getLineStart(r2)
            int r3 = r3.getLineEnd(r2)
            if (r5 != r3) goto L30d
            if (r1 == 0) goto L30d
            int r3 = r1.length
            if (r3 != 0) goto L28d
            goto L30d
        L28d:
            android.text.SpannableString r13 = new android.text.SpannableString
            java.lang.String r3 = "\u200b"
            r13.<init>(r3)
            java.lang.Object r1 = p042bi.n.Q(r1)
            C1.h r1 = (C1.h) r1
            int r3 = r13.length()
            if (r2 == 0) goto L2a6
            boolean r2 = r1.f1566d
            if (r2 == 0) goto L2a6
            r2 = r9
            goto L2a8
        L2a6:
            boolean r2 = r1.f1566d
        L2a8:
            C1.h r5 = new C1.h
            int r6 = r1.f1568f
            boolean r7 = r1.f1566d
            float r8 = r1.f1567e
            float r1 = r1.f1563a
            r30 = r1
            r32 = r2
            r31 = r3
            r29 = r5
            r35 = r6
            r33 = r7
            r34 = r8
            r29.<init>(r30, r31, r32, r33, r34, r35)
            r1 = r29
            int r2 = r13.length()
            r13.setSpan(r1, r9, r2, r15)
            int r16 = r13.length()
            android.text.Layout$Alignment r18 = A1.n.f144a
            boolean r1 = r0.f121c
            r26 = 0
            r27 = 0
            r15 = 2147483647(0x7fffffff, float:NaN)
            r19 = 2147483647(0x7fffffff, float:NaN)
            r20 = 0
            r21 = 2147483647(0x7fffffff, float:NaN)
            r22 = 0
            r24 = 0
            r25 = 0
            r23 = r1
            android.text.StaticLayout r1 = A1.A.a(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            android.graphics.Paint$FontMetricsInt r6 = new android.graphics.Paint$FontMetricsInt
            r6.<init>()
            int r2 = r1.getLineAscent(r9)
            r6.ascent = r2
            int r2 = r1.getLineDescent(r9)
            r6.descent = r2
            int r2 = r1.getLineTop(r9)
            r6.top = r2
            int r1 = r1.getLineBottom(r9)
            r6.bottom = r1
            goto L30e
        L30d:
            r6 = 0
        L30e:
            if (r6 == 0) goto L31f
            int r1 = r6.bottom
            float r2 = r0.e(r4)
            float r3 = r0.g(r4)
            float r2 = r2 - r3
            int r2 = (int) r2
            int r14 = r1 - r2
            goto L320
        L31f:
            r14 = r9
        L320:
            r0.f131n = r14
            r0.f130m = r6
            android.text.Layout r1 = r0.f124f
            android.text.TextPaint r2 = r1.getPaint()
            float r1 = C1.d.a(r1, r4, r2)
            r0.f128j = r1
            android.text.Layout r1 = r0.f124f
            android.text.TextPaint r2 = r1.getPaint()
            float r1 = C1.d.b(r1, r4, r2)
            r0.f129k = r1
            return
        L33d:
            r0 = move-exception
            android.os.Trace.endSection()
            throw r0
    }

    public final int a() {
            r2 = this;
            boolean r0 = r2.f122d
            android.text.Layout r1 = r2.f124f
            if (r0 == 0) goto Lf
            int r0 = r2.f125g
            int r0 = r0 + (-1)
            int r0 = r1.getLineBottom(r0)
            goto L13
        Lf:
            int r0 = r1.getHeight()
        L13:
            int r1 = r2.f126h
            int r0 = r0 + r1
            int r1 = r2.f127i
            int r0 = r0 + r1
            int r2 = r2.f131n
            int r0 = r0 + r2
            return r0
    }

    public final float b(int r2) {
            r1 = this;
            int r0 = r1.f125g
            int r0 = r0 + (-1)
            if (r2 != r0) goto Lc
            float r2 = r1.f128j
            float r1 = r1.f129k
            float r2 = r2 + r1
            return r2
        Lc:
            r1 = 0
            return r1
    }

    public final A1.o c() {
            r2 = this;
            A1.o r0 = r2.f134q
            if (r0 != 0) goto Ld
            A1.o r0 = new A1.o
            android.text.Layout r1 = r2.f124f
            r0.<init>(r1)
            r2.f134q = r0
        Ld:
            return r0
    }

    public final float d(int r3) {
            r2 = this;
            int r0 = r2.f126h
            float r0 = (float) r0
            int r1 = r2.f125g
            int r1 = r1 + (-1)
            if (r3 != r1) goto L16
            android.graphics.Paint$FontMetricsInt r1 = r2.f130m
            if (r1 == 0) goto L16
            float r2 = r2.g(r3)
            int r3 = r1.ascent
            float r3 = (float) r3
            float r2 = r2 - r3
            goto L1d
        L16:
            android.text.Layout r2 = r2.f124f
            int r2 = r2.getLineBaseline(r3)
            float r2 = (float) r2
        L1d:
            float r0 = r0 + r2
            return r0
    }

    public final float e(int r4) {
            r3 = this;
            int r0 = r3.f125g
            int r1 = r0 + (-1)
            android.text.Layout r2 = r3.f124f
            if (r4 != r1) goto L18
            android.graphics.Paint$FontMetricsInt r1 = r3.f130m
            if (r1 == 0) goto L18
            int r4 = r4 + (-1)
            int r3 = r2.getLineBottom(r4)
            float r3 = (float) r3
            int r4 = r1.bottom
            float r4 = (float) r4
            float r3 = r3 + r4
            return r3
        L18:
            int r1 = r3.f126h
            float r1 = (float) r1
            int r2 = r2.getLineBottom(r4)
            float r2 = (float) r2
            float r1 = r1 + r2
            int r0 = r0 + (-1)
            if (r4 != r0) goto L28
            int r3 = r3.f127i
            goto L29
        L28:
            r3 = 0
        L29:
            float r3 = (float) r3
            float r1 = r1 + r3
            return r1
    }

    public final int f(int r3) {
            r2 = this;
            java.lang.ThreadLocal<A1.C> r0 = A1.F.f135a
            android.text.Layout r0 = r2.f124f
            int r1 = r0.getEllipsisCount(r3)
            if (r1 <= 0) goto L19
            android.text.TextUtils$TruncateAt r2 = r2.f120b
            android.text.TextUtils$TruncateAt r1 = android.text.TextUtils.TruncateAt.END
            if (r2 != r1) goto L19
            java.lang.CharSequence r2 = r0.getText()
            int r2 = r2.length()
            return r2
        L19:
            int r2 = r0.getLineEnd(r3)
            return r2
    }

    public final float g(int r2) {
            r1 = this;
            android.text.Layout r0 = r1.f124f
            int r0 = r0.getLineTop(r2)
            float r0 = (float) r0
            if (r2 != 0) goto Lb
            r1 = 0
            goto Ld
        Lb:
            int r1 = r1.f126h
        Ld:
            float r1 = (float) r1
            float r0 = r0 + r1
            return r0
    }

    public final float h(int r3, boolean r4) {
            r2 = this;
            A1.o r0 = r2.c()
            r1 = 1
            float r4 = r0.c(r3, r1, r4)
            android.text.Layout r0 = r2.f124f
            int r3 = r0.getLineForOffset(r3)
            float r2 = r2.b(r3)
            float r2 = r2 + r4
            return r2
    }

    public final float i(int r3, boolean r4) {
            r2 = this;
            A1.o r0 = r2.c()
            r1 = 0
            float r4 = r0.c(r3, r1, r4)
            android.text.Layout r0 = r2.f124f
            int r3 = r0.getLineForOffset(r3)
            float r2 = r2.b(r3)
            float r2 = r2 + r4
            return r2
    }

    public final B1.d j() {
            r4 = this;
            B1.d r0 = r4.f123e
            if (r0 == 0) goto L5
            return r0
        L5:
            B1.d r0 = new B1.d
            android.text.Layout r1 = r4.f124f
            java.lang.CharSequence r2 = r1.getText()
            java.lang.CharSequence r1 = r1.getText()
            int r1 = r1.length()
            android.text.TextPaint r3 = r4.f119a
            java.util.Locale r3 = r3.getTextLocale()
            r0.<init>(r2, r1, r3)
            r4.f123e = r0
            return r0
    }
}
