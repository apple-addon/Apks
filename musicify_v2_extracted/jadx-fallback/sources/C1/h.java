package C1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements android.text.style.LineHeightSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f1567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1569g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1570h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1571i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1572j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1573k;
    public int l;

    public h(float r1, int r2, boolean r3, boolean r4, float r5, int r6) {
            r0 = this;
            r0.<init>()
            r0.f1563a = r1
            r0.f1564b = r2
            r0.f1565c = r3
            r0.f1566d = r4
            r0.f1567e = r5
            r0.f1568f = r6
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.f1569g = r1
            r0.f1570h = r1
            r0.f1571i = r1
            r0.f1572j = r1
            r0 = 0
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 > 0) goto L25
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 > 0) goto L25
            goto L2b
        L25:
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 != 0) goto L2c
        L2b:
            return
        L2c:
            java.lang.String r0 = "topRatio should be in [0..1] range or -1"
            F1.a.c(r0)
            return
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(java.lang.CharSequence r8, int r9, int r10, int r11, int r12, android.graphics.Paint.FontMetricsInt r13) {
            r7 = this;
            int r8 = r13.descent
            int r11 = r13.ascent
            int r12 = r8 - r11
            if (r12 > 0) goto L9
            goto L29
        L9:
            r12 = 0
            r0 = 1
            if (r9 != 0) goto Lf
            r9 = r0
            goto L10
        Lf:
            r9 = r12
        L10:
            int r1 = r7.f1564b
            if (r10 != r1) goto L16
            r10 = r0
            goto L17
        L16:
            r10 = r12
        L17:
            r1 = 2
            int r2 = r7.f1568f
            boolean r3 = r7.f1566d
            boolean r4 = r7.f1565c
            if (r9 == 0) goto L2a
            if (r10 == 0) goto L2a
            if (r4 == 0) goto L2a
            if (r3 == 0) goto L2a
            if (r2 != r1) goto L29
            goto L2a
        L29:
            return
        L2a:
            int r5 = r7.f1569g
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r5 != r6) goto Lce
            int r8 = r8 - r11
            float r11 = r7.f1563a
            double r5 = (double) r11
            double r5 = java.lang.Math.ceil(r5)
            float r11 = (float) r5
            int r11 = (int) r11
            int r8 = r11 - r8
            if (r2 != r0) goto L52
            if (r8 > 0) goto L52
            int r8 = r13.ascent
            r7.f1570h = r8
            int r11 = r13.descent
            r7.f1571i = r11
            r7.f1569g = r8
            r7.f1572j = r11
            r7.f1573k = r12
            r7.l = r12
            goto Lce
        L52:
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r5 = r7.f1567e
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 != 0) goto L69
            int r0 = r13.ascent
            float r0 = (float) r0
            float r0 = java.lang.Math.abs(r0)
            int r5 = r13.descent
            int r6 = r13.ascent
            int r5 = r5 - r6
            float r5 = (float) r5
            float r5 = r0 / r5
        L69:
            if (r8 > 0) goto L75
            float r0 = (float) r8
            float r0 = r0 * r5
            double r5 = (double) r0
            double r5 = java.lang.Math.ceil(r5)
        L72:
            float r0 = (float) r5
            int r0 = (int) r0
            goto L80
        L75:
            float r0 = (float) r8
            r6 = 1065353216(0x3f800000, float:1.0)
            float r6 = r6 - r5
            float r6 = r6 * r0
            double r5 = (double) r6
            double r5 = java.lang.Math.ceil(r5)
            goto L72
        L80:
            int r5 = r13.descent
            int r0 = r0 + r5
            r7.f1571i = r0
            int r11 = r0 - r11
            r7.f1570h = r11
            if (r2 != 0) goto L8c
            goto L8e
        L8c:
            if (r8 < 0) goto La2
        L8e:
            if (r4 == 0) goto L92
            int r11 = r13.ascent
        L92:
            r7.f1569g = r11
            if (r3 == 0) goto L97
            r0 = r5
        L97:
            r7.f1572j = r0
            int r8 = r13.ascent
            int r8 = r8 - r11
            r7.f1573k = r8
            int r0 = r0 - r5
            r7.l = r0
            goto Lce
        La2:
            if (r2 != r1) goto Lce
            if (r4 == 0) goto Lad
            int r8 = r13.ascent
            int r8 = java.lang.Math.max(r8, r11)
            goto Lb3
        Lad:
            int r8 = r13.ascent
            int r8 = java.lang.Math.min(r8, r11)
        Lb3:
            r7.f1569g = r8
            if (r3 == 0) goto Lc0
            int r8 = r13.descent
            int r11 = r7.f1571i
            int r8 = java.lang.Math.min(r8, r11)
            goto Lc8
        Lc0:
            int r8 = r13.descent
            int r11 = r7.f1571i
            int r8 = java.lang.Math.max(r8, r11)
        Lc8:
            r7.f1572j = r8
            r7.f1573k = r12
            r7.l = r12
        Lce:
            if (r9 == 0) goto Ld3
            int r8 = r7.f1569g
            goto Ld5
        Ld3:
            int r8 = r7.f1570h
        Ld5:
            r13.ascent = r8
            if (r10 == 0) goto Ldc
            int r7 = r7.f1572j
            goto Lde
        Ldc:
            int r7 = r7.f1571i
        Lde:
            r13.descent = r7
            return
    }
}
