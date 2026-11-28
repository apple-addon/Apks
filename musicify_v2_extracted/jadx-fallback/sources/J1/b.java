package J1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements android.text.style.LeadingMarginSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p507z1.C7024l f7849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final X0.f f7853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O1.c f7854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7855g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7856h;

    public b(p507z1.C7024l r1, float r2, float r3, float r4, float r5, X0.f r6, O1.c r7, float r8) {
            r0 = this;
            r0.<init>()
            r0.f7849a = r1
            r0.f7850b = r2
            r0.f7851c = r3
            r0.f7852d = r5
            r0.f7853e = r6
            r0.f7854f = r7
            float r2 = r2 + r4
            int r1 = p347qi.a.b(r2)
            r0.f7855g = r1
            int r2 = p347qi.a.b(r8)
            int r2 = r2 - r1
            r0.f7856h = r2
            return
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(android.graphics.Canvas r14, android.graphics.Paint r15, int r16, int r17, int r18, int r19, int r20, java.lang.CharSequence r21, int r22, int r23, boolean r24, android.text.Layout r25) {
            r13 = this;
            r0 = r21
            if (r14 != 0) goto L6
            goto Ld7
        L6:
            int r1 = r18 + r20
            float r1 = (float) r1
            r2 = 1073741824(0x40000000, float:2.0)
            float r11 = r1 / r2
            int r1 = r13.f7855g
            int r1 = r16 - r1
            if (r1 >= 0) goto L14
            r1 = 0
        L14:
            r10 = r1
            java.lang.String r1 = "null cannot be cast to non-null type android.text.Spanned"
            kotlin.jvm.internal.l.e(r0, r1)
            android.text.Spanned r0 = (android.text.Spanned) r0
            int r0 = r0.getSpanStart(r13)
            r1 = r22
            if (r0 != r1) goto Ld7
            if (r15 == 0) goto Ld7
            android.graphics.Paint$Style r0 = r15.getStyle()
            X0.i r1 = X0.i.f25382a
            X0.f r2 = r13.f7853e
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            r12 = 0
            if (r1 == 0) goto L3b
            android.graphics.Paint$Style r1 = android.graphics.Paint.Style.FILL
            r15.setStyle(r1)
            goto L81
        L3b:
            boolean r1 = r2 instanceof X0.j
            if (r1 == 0) goto Ld1
            android.graphics.Paint$Style r1 = android.graphics.Paint.Style.STROKE
            r15.setStyle(r1)
            X0.j r2 = (X0.j) r2
            float r1 = r2.f25383a
            r15.setStrokeWidth(r1)
            float r1 = r2.f25384b
            r15.setStrokeMiter(r1)
            r1 = 2
            r3 = 1
            int r4 = r2.f25385c
            if (r4 != 0) goto L59
            android.graphics.Paint$Cap r4 = android.graphics.Paint.Cap.BUTT
            goto L65
        L59:
            if (r4 != r3) goto L5e
            android.graphics.Paint$Cap r4 = android.graphics.Paint.Cap.ROUND
            goto L65
        L5e:
            if (r4 != r1) goto L63
            android.graphics.Paint$Cap r4 = android.graphics.Paint.Cap.SQUARE
            goto L65
        L63:
            android.graphics.Paint$Cap r4 = android.graphics.Paint.Cap.BUTT
        L65:
            r15.setStrokeCap(r4)
            int r2 = r2.f25386d
            if (r2 != 0) goto L6f
            android.graphics.Paint$Join r1 = android.graphics.Paint.Join.MITER
            goto L7b
        L6f:
            if (r2 != r3) goto L74
            android.graphics.Paint$Join r1 = android.graphics.Paint.Join.ROUND
            goto L7b
        L74:
            if (r2 != r1) goto L79
            android.graphics.Paint$Join r1 = android.graphics.Paint.Join.BEVEL
            goto L7b
        L79:
            android.graphics.Paint$Join r1 = android.graphics.Paint.Join.MITER
        L7b:
            r15.setStrokeJoin(r1)
            r15.setPathEffect(r12)
        L81:
            float r1 = r13.f7850b
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            long r1 = (long) r1
            float r3 = r13.f7851c
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            long r3 = (long) r3
            r5 = 32
            long r1 = r1 << r5
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            long r5 = r1 | r3
            J1.a r3 = new J1.a
            r4 = r13
            r8 = r14
            r9 = r15
            r7 = r17
            r3.<init>(r4, r5, r7, r8, r9, r10, r11)
            float r13 = r13.f7852d
            boolean r14 = java.lang.Float.isNaN(r13)
            if (r14 != 0) goto Lc1
            int r14 = r15.getAlpha()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r14)
            r14 = 1132396544(0x437f0000, float:255.0)
            float r13 = r13 * r14
            double r13 = (double) r13
            double r13 = java.lang.Math.rint(r13)
            float r13 = (float) r13
            int r13 = (int) r13
            r15.setAlpha(r13)
        Lc1:
            r3.invoke()
            if (r12 == 0) goto Lcd
            int r13 = r12.intValue()
            r15.setAlpha(r13)
        Lcd:
            r15.setStyle(r0)
            return
        Ld1:
            ai.n r13 = new ai.n
            r13.<init>()
            throw r13
        Ld7:
            return
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean r1) {
            r0 = this;
            int r0 = r0.f7856h
            if (r0 < 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = java.lang.Math.abs(r0)
            return r0
    }
}
