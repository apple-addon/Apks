package L4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f11580A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public float f11581B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public float f11582C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public float f11583D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public float f11584E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public float f11585F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f11586G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f11587H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f11588I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f11589J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public android.text.StaticLayout f11590K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public android.text.StaticLayout f11591L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f11592M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f11593N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f11594O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public android.graphics.Rect f11595P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final android.graphics.RectF f11596Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f11597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f11598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f11599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f11600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f11601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.text.TextPaint f11602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.graphics.Paint f11603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.graphics.Paint f11604h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final android.graphics.Paint f11605i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.lang.CharSequence f11606j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.text.Layout.Alignment f11607k;
    public android.graphics.Bitmap l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f11608m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11609n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11610o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f11611p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11612q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f11613r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f11614s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f11615t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f11616u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f11617v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f11618x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f11619y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f11620z;

    public k(android.content.Context r4) {
            r3 = this;
            r3.<init>()
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r3.f11596Q = r0
            r0 = 16843287(0x1010217, float:2.3695057E-38)
            r1 = 16843288(0x1010218, float:2.369506E-38)
            int[] r0 = new int[]{r0, r1}
            r1 = 0
            r2 = 0
            android.content.res.TypedArray r0 = r4.obtainStyledAttributes(r1, r0, r2, r2)
            int r1 = r0.getDimensionPixelSize(r2, r2)
            float r1 = (float) r1
            r3.f11601e = r1
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = 1
            float r1 = r0.getFloat(r2, r1)
            r3.f11600d = r1
            r0.recycle()
            android.content.res.Resources r4 = r4.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            int r4 = r4.densityDpi
            float r4 = (float) r4
            r0 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 * r0
            r0 = 1126170624(0x43200000, float:160.0)
            float r4 = r4 / r0
            int r4 = java.lang.Math.round(r4)
            float r4 = (float) r4
            r3.f11597a = r4
            r3.f11598b = r4
            r3.f11599c = r4
            android.text.TextPaint r4 = new android.text.TextPaint
            r4.<init>()
            r3.f11602f = r4
            r4.setAntiAlias(r2)
            r4.setSubpixelText(r2)
            android.graphics.Paint r4 = new android.graphics.Paint
            r4.<init>()
            r3.f11603g = r4
            r4.setAntiAlias(r2)
            android.graphics.Paint$Style r0 = android.graphics.Paint.Style.FILL
            r4.setStyle(r0)
            android.graphics.Paint r4 = new android.graphics.Paint
            r4.<init>()
            r3.f11604h = r4
            r4.setAntiAlias(r2)
            r4.setStyle(r0)
            android.graphics.Paint r4 = new android.graphics.Paint
            r4.<init>()
            r3.f11605i = r4
            r4.setAntiAlias(r2)
            r4.setFilterBitmap(r2)
            return
    }

    public final void a(android.graphics.Canvas r10, boolean r11) {
            r9 = this;
            if (r11 == 0) goto Lc5
            android.text.StaticLayout r11 = r9.f11590K
            android.text.StaticLayout r0 = r9.f11591L
            if (r11 == 0) goto Lc4
            if (r0 != 0) goto Lc
            goto Lc4
        Lc:
            int r1 = r10.save()
            int r2 = r9.f11592M
            float r2 = (float) r2
            int r3 = r9.f11593N
            float r3 = (float) r3
            r10.translate(r2, r3)
            int r2 = r9.f11617v
            int r2 = android.graphics.Color.alpha(r2)
            if (r2 <= 0) goto L3f
            android.graphics.Paint r8 = r9.f11603g
            int r2 = r9.f11617v
            r8.setColor(r2)
            int r2 = r9.f11594O
            int r2 = -r2
            float r4 = (float) r2
            int r2 = r11.getWidth()
            int r3 = r9.f11594O
            int r2 = r2 + r3
            float r6 = (float) r2
            int r2 = r11.getHeight()
            float r7 = (float) r2
            r5 = 0
            r3 = r10
            r3.drawRect(r4, r5, r6, r7, r8)
            goto L40
        L3f:
            r3 = r10
        L40:
            int r10 = r9.f11616u
            int r10 = android.graphics.Color.alpha(r10)
            if (r10 <= 0) goto L56
            android.graphics.Paint r10 = r9.f11604h
            int r2 = r9.f11616u
            r10.setColor(r2)
            android.graphics.RectF r2 = r9.f11596Q
            float r4 = r9.f11585F
            r3.drawRoundRect(r2, r4, r4, r10)
        L56:
            int r10 = r9.f11618x
            android.text.TextPaint r2 = r9.f11602f
            r4 = 0
            r5 = 1
            if (r10 != r5) goto L76
            android.graphics.Paint$Join r10 = android.graphics.Paint.Join.ROUND
            r2.setStrokeJoin(r10)
            float r10 = r9.f11597a
            r2.setStrokeWidth(r10)
            int r10 = r9.w
            r2.setColor(r10)
            android.graphics.Paint$Style r10 = android.graphics.Paint.Style.FILL_AND_STROKE
            r2.setStyle(r10)
            r0.draw(r3)
            goto Lb0
        L76:
            r6 = 2
            float r7 = r9.f11598b
            if (r10 != r6) goto L83
            float r10 = r9.f11599c
            int r0 = r9.w
            r2.setShadowLayer(r7, r10, r10, r0)
            goto Lb0
        L83:
            r6 = 3
            if (r10 == r6) goto L89
            r8 = 4
            if (r10 != r8) goto Lb0
        L89:
            if (r10 != r6) goto L8c
            goto L8d
        L8c:
            r5 = r4
        L8d:
            r10 = -1
            if (r5 == 0) goto L92
            r6 = r10
            goto L94
        L92:
            int r6 = r9.w
        L94:
            if (r5 == 0) goto L98
            int r10 = r9.w
        L98:
            r5 = 1073741824(0x40000000, float:2.0)
            float r5 = r7 / r5
            int r8 = r9.f11615t
            r2.setColor(r8)
            android.graphics.Paint$Style r8 = android.graphics.Paint.Style.FILL
            r2.setStyle(r8)
            float r8 = -r5
            r2.setShadowLayer(r7, r8, r8, r6)
            r0.draw(r3)
            r2.setShadowLayer(r7, r5, r5, r10)
        Lb0:
            int r9 = r9.f11615t
            r2.setColor(r9)
            android.graphics.Paint$Style r9 = android.graphics.Paint.Style.FILL
            r2.setStyle(r9)
            r11.draw(r3)
            r9 = 0
            r2.setShadowLayer(r9, r9, r9, r4)
            r3.restoreToCount(r1)
        Lc4:
            return
        Lc5:
            r3 = r10
            android.graphics.Rect r10 = r9.f11595P
            r10.getClass()
            android.graphics.Bitmap r10 = r9.l
            r10.getClass()
            android.graphics.Bitmap r10 = r9.l
            android.graphics.Rect r11 = r9.f11595P
            android.graphics.Paint r9 = r9.f11605i
            r0 = 0
            r3.drawBitmap(r10, r0, r11, r9)
            return
    }
}
