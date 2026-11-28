package L8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends android.graphics.drawable.Drawable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f11626q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.graphics.Bitmap f11627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.graphics.BitmapShader f11631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.graphics.Matrix f11632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.graphics.Paint f11633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.graphics.Paint f11634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f11635i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f11636j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f11637k;
    public final float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11638m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final android.graphics.Rect f11639n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final android.graphics.RectF f11640o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final android.graphics.RectF f11641p;

    public a(android.graphics.Bitmap r5, android.content.res.Resources r6, boolean r7) {
            r4 = this;
            r4.<init>()
            android.graphics.BitmapShader r0 = new android.graphics.BitmapShader
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.CLAMP
            r0.<init>(r5, r1, r1)
            r4.f11631e = r0
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r4.f11632f = r0
            android.graphics.Paint r0 = new android.graphics.Paint
            r1 = 3
            r0.<init>(r1)
            r4.f11633g = r0
            android.graphics.Paint r0 = new android.graphics.Paint
            r1 = 1
            r0.<init>(r1)
            r4.f11634h = r0
            android.graphics.Paint r2 = new android.graphics.Paint
            r2.<init>()
            android.graphics.Paint$Style r3 = android.graphics.Paint.Style.STROKE
            r0.setStyle(r3)
            r3 = 2131100653(0x7f0603ed, float:1.7813694E38)
            int r3 = r6.getColor(r3)
            r0.setColor(r3)
            android.graphics.Paint$Style r3 = android.graphics.Paint.Style.FILL
            r2.setStyle(r3)
            r3 = 2131099694(0x7f06002e, float:1.7811748E38)
            int r3 = r6.getColor(r3)
            r2.setColor(r3)
            android.util.DisplayMetrics r2 = r6.getDisplayMetrics()
            int r2 = r2.densityDpi
            r4.f11628b = r2
            r2 = 2131165631(0x7f0701bf, float:1.7945485E38)
            float r2 = r6.getDimension(r2)
            r0.setStrokeWidth(r2)
            float r0 = r0.getStrokeWidth()
            r2 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r2
            r4.l = r0
            r0 = 2131165399(0x7f0700d7, float:1.7945014E38)
            float r6 = r6.getDimension(r0)
            r4.f11635i = r6
            r4.f11637k = r7
            if (r7 == 0) goto L7b
            int r6 = r4.f11629c
            int r7 = r4.f11630d
            int r6 = java.lang.Math.min(r6, r7)
            float r6 = (float) r6
            float r6 = r6 / r2
            r4.f11636j = r6
            goto L7d
        L7b:
            r4.f11636j = r6
        L7d:
            r4.a(r5)
            r4.f11638m = r1
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>()
            r4.f11639n = r5
            android.graphics.RectF r5 = new android.graphics.RectF
            r5.<init>()
            r4.f11640o = r5
            android.graphics.RectF r5 = new android.graphics.RectF
            r5.<init>()
            r4.f11641p = r5
            android.os.SystemClock.uptimeMillis()
            return
    }

    public final void a(android.graphics.Bitmap r3) {
            r2 = this;
            if (r3 == 0) goto L2d
            boolean r0 = r3.isRecycled()
            if (r0 == 0) goto L9
            goto L2d
        L9:
            r2.f11627a = r3
            android.graphics.BitmapShader r0 = new android.graphics.BitmapShader
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.CLAMP
            r0.<init>(r3, r1, r1)
            r2.f11631e = r0
            android.graphics.Paint r1 = r2.f11633g
            r1.setShader(r0)
            int r0 = r2.f11628b
            int r1 = r3.getScaledWidth(r0)
            r2.f11629c = r1
            int r3 = r3.getScaledHeight(r0)
            r2.f11630d = r3
            android.os.SystemClock.uptimeMillis()
            r2.invalidateSelf()
        L2d:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r9) {
            r8 = this;
            android.graphics.Bitmap r0 = r8.f11627a
            if (r0 == 0) goto Lad
            boolean r0 = r0.isRecycled()
            if (r0 == 0) goto Lc
            goto Lad
        Lc:
            r0 = 255(0xff, float:3.57E-43)
            r8.setAlpha(r0)
            boolean r0 = r8.f11638m
            android.graphics.RectF r1 = r8.f11641p
            android.graphics.RectF r2 = r8.f11640o
            if (r0 == 0) goto L71
            android.graphics.Rect r0 = r8.getBounds()
            boolean r3 = r8.f11637k
            r4 = 119(0x77, float:1.67E-43)
            r5 = 0
            android.graphics.Rect r6 = r8.f11639n
            if (r3 == 0) goto L5d
            int r3 = r8.f11629c
            int r7 = r8.f11630d
            int r3 = java.lang.Math.min(r3, r7)
            android.view.Gravity.apply(r4, r3, r3, r0, r6)
            int r0 = r6.width()
            int r3 = r6.height()
            int r0 = java.lang.Math.min(r0, r3)
            int r3 = r6.width()
            int r3 = r3 - r0
            int r3 = r3 / 2
            int r3 = java.lang.Math.max(r5, r3)
            int r4 = r6.height()
            int r4 = r4 - r0
            int r4 = r4 / 2
            int r4 = java.lang.Math.max(r5, r4)
            r6.inset(r3, r4)
            r3 = 1056964608(0x3f000000, float:0.5)
            float r0 = (float) r0
            float r0 = r0 * r3
            r8.f11636j = r0
            goto L64
        L5d:
            int r3 = r8.f11629c
            int r7 = r8.f11630d
            android.view.Gravity.apply(r4, r3, r7, r0, r6)
        L64:
            r2.set(r6)
            r1.set(r6)
            float r0 = r8.l
            r1.inset(r0, r0)
            r8.f11638m = r5
        L71:
            android.graphics.Matrix r0 = r8.f11632f
            float r3 = r2.left
            float r4 = r2.top
            r0.setTranslate(r3, r4)
            float r3 = r2.width()
            android.graphics.Bitmap r4 = r8.f11627a
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r3 = r3 / r4
            float r4 = r2.height()
            android.graphics.Bitmap r5 = r8.f11627a
            int r5 = r5.getHeight()
            float r5 = (float) r5
            float r4 = r4 / r5
            r0.preScale(r3, r4)
            android.graphics.BitmapShader r3 = r8.f11631e
            r3.setLocalMatrix(r0)
            android.graphics.Paint r0 = r8.f11633g
            android.graphics.BitmapShader r3 = r8.f11631e
            r0.setShader(r3)
            float r3 = r8.f11636j
            r9.drawRoundRect(r2, r3, r3, r0)
            float r0 = r8.f11636j
            android.graphics.Paint r8 = r8.f11634h
            r9.drawRoundRect(r1, r0, r0, r8)
        Lad:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
            r0 = this;
            android.graphics.Paint r0 = r0.f11633g
            int r0 = r0.getAlpha()
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
            r0 = this;
            int r0 = r0.f11630d
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
            r0 = this;
            int r0 = r0.f11629c
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
            r0 = this;
            r0 = -3
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(android.graphics.Rect r1) {
            r0 = this;
            super.onBoundsChange(r1)
            r1 = 1
            r0.f11638m = r1
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r3) {
            r2 = this;
            android.graphics.Paint r0 = r2.f11633g
            int r1 = r0.getAlpha()
            if (r3 == r1) goto Le
            r0.setAlpha(r3)
            r2.invalidateSelf()
        Le:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(android.graphics.ColorFilter r2) {
            r1 = this;
            android.graphics.Paint r0 = r1.f11633g
            r0.setColorFilter(r2)
            r1.invalidateSelf()
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean r2) {
            r1 = this;
            android.graphics.Paint r0 = r1.f11633g
            r0.setDither(r2)
            r1.invalidateSelf()
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean r2) {
            r1 = this;
            android.graphics.Paint r0 = r1.f11633g
            r0.setFilterBitmap(r2)
            r1.invalidateSelf()
            return
    }
}
