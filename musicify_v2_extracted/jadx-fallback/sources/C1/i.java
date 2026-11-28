package C1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends android.text.style.ReplacementSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f1578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f1579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.graphics.Paint.FontMetricsInt f1581h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1582j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1583k;
    public boolean l;

    public i(float r6, int r7, float r8, int r9, O1.c r10, int r11) {
            r5 = this;
            r0 = 0
            r1 = 4294967296(0x100000000, double:2.121995791E-314)
            if (r7 != 0) goto L11
            long r3 = O1.q.p(r1, r6)
            float r3 = r10.H0(r3)
            goto L12
        L11:
            r3 = r0
        L12:
            if (r9 != 0) goto L1c
            long r0 = O1.q.p(r1, r8)
            float r0 = r10.H0(r0)
        L1c:
            r5.<init>()
            r5.f1574a = r6
            r5.f1575b = r7
            r5.f1576c = r8
            r5.f1577d = r9
            r5.f1578e = r3
            r5.f1579f = r0
            r5.f1580g = r11
            return
    }

    public final android.graphics.Paint.FontMetricsInt a() {
            r0 = this;
            android.graphics.Paint$FontMetricsInt r0 = r0.f1581h
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "fontMetrics"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final int b() {
            r1 = this;
            boolean r0 = r1.l
            if (r0 != 0) goto L9
            java.lang.String r0 = "PlaceholderSpan is not laid out yet."
            F1.a.c(r0)
        L9:
            int r1 = r1.f1583k
            return r1
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(android.graphics.Canvas r1, java.lang.CharSequence r2, int r3, int r4, float r5, int r6, int r7, int r8, android.graphics.Paint r9) {
            r0 = this;
            return
    }

    @Override // android.text.style.ReplacementSpan
    @android.annotation.SuppressLint({"DocumentExceptions"})
    public final int getSize(android.graphics.Paint r3, java.lang.CharSequence r4, int r5, int r6, android.graphics.Paint.FontMetricsInt r7) {
            r2 = this;
            r4 = 1
            r2.l = r4
            float r5 = r3.getTextSize()
            android.graphics.Paint$FontMetricsInt r3 = r3.getFontMetricsInt()
            r2.f1581h = r3
            android.graphics.Paint$FontMetricsInt r3 = r2.a()
            int r3 = r3.descent
            android.graphics.Paint$FontMetricsInt r6 = r2.a()
            int r6 = r6.ascent
            if (r3 <= r6) goto L1c
            goto L21
        L1c:
            java.lang.String r3 = "Invalid fontMetrics: line height can not be negative."
            F1.a.a(r3)
        L21:
            java.lang.String r3 = "Unsupported unit."
            int r6 = r2.f1575b
            if (r6 == 0) goto L36
            if (r6 != r4) goto L2d
            float r6 = r2.f1574a
            float r6 = r6 * r5
            goto L38
        L2d:
            F1.a.b(r3)
            ai.h r2 = new ai.h
            r2.<init>()
            throw r2
        L36:
            float r6 = r2.f1578e
        L38:
            double r0 = (double) r6
            double r0 = java.lang.Math.ceil(r0)
            float r6 = (float) r0
            int r6 = (int) r6
            r2.f1582j = r6
            int r6 = r2.f1577d
            if (r6 == 0) goto L54
            if (r6 != r4) goto L4b
            float r3 = r2.f1576c
            float r3 = r3 * r5
            goto L56
        L4b:
            F1.a.b(r3)
            ai.h r2 = new ai.h
            r2.<init>()
            throw r2
        L54:
            float r3 = r2.f1579f
        L56:
            double r3 = (double) r3
            double r3 = java.lang.Math.ceil(r3)
            float r3 = (float) r3
            int r3 = (int) r3
            r2.f1583k = r3
            if (r7 == 0) goto Lfe
            android.graphics.Paint$FontMetricsInt r3 = r2.a()
            int r3 = r3.ascent
            r7.ascent = r3
            android.graphics.Paint$FontMetricsInt r3 = r2.a()
            int r3 = r3.descent
            r7.descent = r3
            android.graphics.Paint$FontMetricsInt r3 = r2.a()
            int r3 = r3.leading
            r7.leading = r3
            int r3 = r2.f1580g
            switch(r3) {
                case 0: goto Ld2;
                case 1: goto Lbd;
                case 2: goto La8;
                case 3: goto L84;
                case 4: goto Lbd;
                case 5: goto La8;
                case 6: goto L84;
                default: goto L7e;
            }
        L7e:
            java.lang.String r3 = "Unknown verticalAlign."
            F1.a.a(r3)
            goto Le2
        L84:
            int r3 = r7.descent
            int r4 = r7.ascent
            int r3 = r3 - r4
            int r4 = r2.b()
            if (r3 >= r4) goto Le2
            int r3 = r7.ascent
            int r4 = r2.b()
            int r5 = r7.descent
            int r6 = r7.ascent
            int r5 = r5 - r6
            int r4 = r4 - r5
            int r4 = r4 / 2
            int r3 = r3 - r4
            r7.ascent = r3
            int r4 = r2.b()
            int r4 = r4 + r3
            r7.descent = r4
            goto Le2
        La8:
            int r3 = r7.ascent
            int r4 = r7.descent
            int r5 = r2.b()
            int r4 = r4 - r5
            if (r3 <= r4) goto Le2
            int r3 = r7.descent
            int r4 = r2.b()
            int r3 = r3 - r4
            r7.ascent = r3
            goto Le2
        Lbd:
            int r3 = r7.ascent
            int r4 = r2.b()
            int r4 = r4 + r3
            int r3 = r7.descent
            if (r4 <= r3) goto Le2
            int r3 = r7.ascent
            int r4 = r2.b()
            int r4 = r4 + r3
            r7.descent = r4
            goto Le2
        Ld2:
            int r3 = r7.ascent
            int r4 = r2.b()
            int r4 = -r4
            if (r3 <= r4) goto Le2
            int r3 = r2.b()
            int r3 = -r3
            r7.ascent = r3
        Le2:
            android.graphics.Paint$FontMetricsInt r3 = r2.a()
            int r3 = r3.top
            int r4 = r7.ascent
            int r3 = java.lang.Math.min(r3, r4)
            r7.top = r3
            android.graphics.Paint$FontMetricsInt r3 = r2.a()
            int r3 = r3.bottom
            int r4 = r7.descent
            int r3 = java.lang.Math.max(r3, r4)
            r7.bottom = r3
        Lfe:
            boolean r3 = r2.l
            if (r3 != 0) goto L107
            java.lang.String r3 = "PlaceholderSpan is not laid out yet."
            F1.a.c(r3)
        L107:
            int r2 = r2.f1582j
            return r2
    }
}
