package S7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f19147A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public float f19148B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f19149C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f19150D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f19151E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f19152F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public android.text.StaticLayout f19153G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f19154H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f19155I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f19156J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public android.graphics.Rect f19157K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.RectF f19158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f19159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f19160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f19161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f19162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f19163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f19164g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.text.TextPaint f19165h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final android.graphics.Paint f19166i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.lang.CharSequence f19167j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.text.Layout.Alignment f19168k;
    public android.graphics.Bitmap l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f19169m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f19170n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f19171o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f19172p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f19173q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f19174r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f19175s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f19176t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f19177u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f19178v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f19179x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f19180y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f19181z;

    public a(android.content.Context r4) {
            r3 = this;
            r3.<init>()
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r3.f19158a = r0
            r0 = 16843287(0x1010217, float:2.3695057E-38)
            r1 = 16843288(0x1010218, float:2.369506E-38)
            int[] r0 = new int[]{r0, r1}
            r1 = 0
            r2 = 0
            android.content.res.TypedArray r0 = r4.obtainStyledAttributes(r1, r0, r2, r2)
            int r1 = r0.getDimensionPixelSize(r2, r2)
            float r1 = (float) r1
            r3.f19164g = r1
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = 1
            float r1 = r0.getFloat(r2, r1)
            r3.f19163f = r1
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
            r3.f19159b = r4
            r3.f19160c = r4
            r3.f19161d = r4
            r3.f19162e = r4
            android.text.TextPaint r4 = new android.text.TextPaint
            r4.<init>()
            r3.f19165h = r4
            r4.setAntiAlias(r2)
            r4.setSubpixelText(r2)
            android.graphics.Paint r4 = new android.graphics.Paint
            r4.<init>()
            r3.f19166i = r4
            r4.setAntiAlias(r2)
            android.graphics.Paint$Style r3 = android.graphics.Paint.Style.FILL
            r4.setStyle(r3)
            return
    }

    public final void a(android.graphics.Canvas r10, boolean r11) {
            r9 = this;
            if (r11 == 0) goto Lea
            android.text.StaticLayout r11 = r9.f19153G
            if (r11 != 0) goto L7
            return
        L7:
            int r0 = r10.save()
            int r1 = r9.f19154H
            float r1 = (float) r1
            int r2 = r9.f19155I
            float r2 = (float) r2
            r10.translate(r1, r2)
            int r1 = r9.f19179x
            int r1 = android.graphics.Color.alpha(r1)
            android.graphics.Paint r7 = r9.f19166i
            if (r1 <= 0) goto L3a
            int r1 = r9.f19179x
            r7.setColor(r1)
            int r1 = r9.f19156J
            int r1 = -r1
            float r3 = (float) r1
            int r1 = r11.getWidth()
            int r2 = r9.f19156J
            int r1 = r1 + r2
            float r5 = (float) r1
            int r1 = r11.getHeight()
            float r6 = (float) r1
            r4 = 0
            r2 = r10
            r2.drawRect(r3, r4, r5, r6, r7)
            goto L3b
        L3a:
            r2 = r10
        L3b:
            int r10 = r9.w
            int r10 = android.graphics.Color.alpha(r10)
            r1 = 0
            if (r10 <= 0) goto L7c
            int r10 = r9.w
            r7.setColor(r10)
            int r10 = r11.getLineTop(r1)
            float r10 = (float) r10
            int r3 = r11.getLineCount()
            r4 = r1
        L53:
            if (r4 >= r3) goto L7c
            android.graphics.RectF r5 = r9.f19158a
            float r6 = r11.getLineLeft(r4)
            int r8 = r9.f19156J
            float r8 = (float) r8
            float r6 = r6 - r8
            r5.left = r6
            float r6 = r11.getLineRight(r4)
            int r8 = r9.f19156J
            float r8 = (float) r8
            float r6 = r6 + r8
            r5.right = r6
            r5.top = r10
            int r10 = r11.getLineBottom(r4)
            float r10 = (float) r10
            r5.bottom = r10
            float r6 = r9.f19159b
            r2.drawRoundRect(r5, r6, r6, r7)
            int r4 = r4 + 1
            goto L53
        L7c:
            int r10 = r9.f19181z
            android.text.TextPaint r3 = r9.f19165h
            r4 = 1
            if (r10 != r4) goto L9b
            android.graphics.Paint$Join r10 = android.graphics.Paint.Join.ROUND
            r3.setStrokeJoin(r10)
            float r10 = r9.f19160c
            r3.setStrokeWidth(r10)
            int r10 = r9.f19180y
            r3.setColor(r10)
            android.graphics.Paint$Style r10 = android.graphics.Paint.Style.FILL_AND_STROKE
            r3.setStyle(r10)
            r11.draw(r2)
            goto Ld5
        L9b:
            r5 = 2
            float r6 = r9.f19161d
            if (r10 != r5) goto La8
            float r10 = r9.f19162e
            int r4 = r9.f19180y
            r3.setShadowLayer(r6, r10, r10, r4)
            goto Ld5
        La8:
            r5 = 3
            if (r10 == r5) goto Lae
            r7 = 4
            if (r10 != r7) goto Ld5
        Lae:
            if (r10 != r5) goto Lb1
            goto Lb2
        Lb1:
            r4 = r1
        Lb2:
            r10 = -1
            if (r4 == 0) goto Lb7
            r5 = r10
            goto Lb9
        Lb7:
            int r5 = r9.f19180y
        Lb9:
            if (r4 == 0) goto Lbd
            int r10 = r9.f19180y
        Lbd:
            r4 = 1073741824(0x40000000, float:2.0)
            float r4 = r6 / r4
            int r7 = r9.f19178v
            r3.setColor(r7)
            android.graphics.Paint$Style r7 = android.graphics.Paint.Style.FILL
            r3.setStyle(r7)
            float r7 = -r4
            r3.setShadowLayer(r6, r7, r7, r5)
            r11.draw(r2)
            r3.setShadowLayer(r6, r4, r4, r10)
        Ld5:
            int r9 = r9.f19178v
            r3.setColor(r9)
            android.graphics.Paint$Style r9 = android.graphics.Paint.Style.FILL
            r3.setStyle(r9)
            r11.draw(r2)
            r9 = 0
            r3.setShadowLayer(r9, r9, r9, r1)
            r2.restoreToCount(r0)
            return
        Lea:
            r2 = r10
            android.graphics.Bitmap r10 = r9.l
            r11 = 0
            android.graphics.Rect r9 = r9.f19157K
            r2.drawBitmap(r10, r11, r9, r11)
            return
    }
}
