package p250m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b extends android.graphics.drawable.Drawable {
    public static final float l = 0.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Paint f64607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f64608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f64609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f64610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f64611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f64612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.graphics.Path f64613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f64614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f64615i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f64616j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f64617k;

    static {
            r0 = 4631530004285489152(0x4046800000000000, double:45.0)
            double r0 = java.lang.Math.toRadians(r0)
            float r0 = (float) r0
            p250m.b.l = r0
            return
    }

    public b(android.content.Context r11) {
            r10 = this;
            r10.<init>()
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r10.f64607a = r0
            android.graphics.Path r1 = new android.graphics.Path
            r1.<init>()
            r10.f64613g = r1
            r1 = 2
            r10.f64617k = r1
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.STROKE
            r0.setStyle(r2)
            android.graphics.Paint$Join r2 = android.graphics.Paint.Join.MITER
            r0.setStrokeJoin(r2)
            android.graphics.Paint$Cap r2 = android.graphics.Paint.Cap.BUTT
            r0.setStrokeCap(r2)
            r2 = 1
            r0.setAntiAlias(r2)
            android.content.res.Resources$Theme r11 = r11.getTheme()
            int[] r3 = p191j.a.f59956n
            r4 = 2132082964(0x7f150114, float:1.9806057E38)
            r5 = 0
            r6 = 2130969096(0x7f040208, float:1.7546864E38)
            android.content.res.TypedArray r11 = r11.obtainStyledAttributes(r5, r3, r6, r4)
            r3 = 3
            r4 = 0
            int r3 = r11.getColor(r3, r4)
            int r5 = r0.getColor()
            if (r3 == r5) goto L4a
            r0.setColor(r3)
            r10.invalidateSelf()
        L4a:
            r3 = 7
            r5 = 0
            float r3 = r11.getDimension(r3, r5)
            float r6 = r0.getStrokeWidth()
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 == 0) goto L6d
            r0.setStrokeWidth(r3)
            r0 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r0
            double r6 = (double) r3
            float r0 = p250m.b.l
            double r8 = (double) r0
            double r8 = java.lang.Math.cos(r8)
            double r8 = r8 * r6
            float r0 = (float) r8
            r10.f64616j = r0
            r10.invalidateSelf()
        L6d:
            r0 = 6
            boolean r0 = r11.getBoolean(r0, r2)
            boolean r3 = r10.f64612f
            if (r3 == r0) goto L7b
            r10.f64612f = r0
            r10.invalidateSelf()
        L7b:
            r0 = 5
            float r0 = r11.getDimension(r0, r5)
            int r0 = java.lang.Math.round(r0)
            float r0 = (float) r0
            float r3 = r10.f64611e
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 == 0) goto L90
            r10.f64611e = r0
            r10.invalidateSelf()
        L90:
            r0 = 4
            int r0 = r11.getDimensionPixelSize(r0, r4)
            r10.f64614h = r0
            float r0 = r11.getDimension(r1, r5)
            int r0 = java.lang.Math.round(r0)
            float r0 = (float) r0
            r10.f64609c = r0
            float r0 = r11.getDimension(r4, r5)
            int r0 = java.lang.Math.round(r0)
            float r0 = (float) r0
            r10.f64608b = r0
            float r0 = r11.getDimension(r2, r5)
            r10.f64610d = r0
            r11.recycle()
            return
    }

    public static float a(float r0, float r1, float r2) {
            float r0 = I6.P.a(r1, r0, r2, r0)
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r19) {
            r18 = this;
            r0 = r18
            r1 = r19
            android.graphics.Rect r2 = r0.getBounds()
            int r3 = r0.f64617k
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L21
            if (r3 == r5) goto L20
            r6 = 3
            if (r3 == r6) goto L1a
            int r3 = r0.getLayoutDirection()
            if (r3 != r5) goto L21
            goto L20
        L1a:
            int r3 = r0.getLayoutDirection()
            if (r3 != 0) goto L21
        L20:
            r4 = r5
        L21:
            float r3 = r0.f64608b
            float r3 = r3 * r3
            r6 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 * r6
            double r7 = (double) r3
            double r7 = java.lang.Math.sqrt(r7)
            float r3 = (float) r7
            float r7 = r0.f64609c
            float r8 = r0.f64615i
            float r3 = a(r7, r3, r8)
            float r7 = r0.f64609c
            float r8 = r0.f64610d
            float r9 = r0.f64615i
            float r7 = a(r7, r8, r9)
            float r8 = r0.f64616j
            float r9 = r0.f64615i
            r10 = 0
            float r8 = a(r10, r8, r9)
            int r8 = java.lang.Math.round(r8)
            float r8 = (float) r8
            float r9 = p250m.b.l
            float r11 = r0.f64615i
            float r9 = a(r10, r9, r11)
            if (r4 == 0) goto L59
            r11 = r10
            goto L5b
        L59:
            r11 = -1020002304(0xffffffffc3340000, float:-180.0)
        L5b:
            r12 = 1127481344(0x43340000, float:180.0)
            if (r4 == 0) goto L61
            r13 = r12
            goto L62
        L61:
            r13 = r10
        L62:
            float r14 = r0.f64615i
            float r11 = a(r11, r13, r14)
            double r13 = (double) r3
            r15 = r6
            double r5 = (double) r9
            double r16 = java.lang.Math.cos(r5)
            double r16 = r16 * r13
            r9 = r4
            long r3 = java.lang.Math.round(r16)
            float r3 = (float) r3
            double r4 = java.lang.Math.sin(r5)
            double r4 = r4 * r13
            long r4 = java.lang.Math.round(r4)
            float r4 = (float) r4
            android.graphics.Path r5 = r0.f64613g
            r5.rewind()
            float r6 = r0.f64611e
            android.graphics.Paint r13 = r0.f64607a
            float r14 = r13.getStrokeWidth()
            float r14 = r14 + r6
            float r6 = r0.f64616j
            float r6 = -r6
            r16 = r15
            float r15 = r0.f64615i
            float r6 = a(r14, r6, r15)
            float r14 = -r7
            float r14 = r14 / r16
            float r15 = r14 + r8
            r5.moveTo(r15, r10)
            float r8 = r8 * r16
            float r7 = r7 - r8
            r5.rLineTo(r7, r10)
            r5.moveTo(r14, r6)
            r5.rLineTo(r3, r4)
            float r6 = -r6
            r5.moveTo(r14, r6)
            float r4 = -r4
            r5.rLineTo(r3, r4)
            r5.close()
            r1.save()
            float r3 = r13.getStrokeWidth()
            int r4 = r2.height()
            float r4 = (float) r4
            r6 = 1077936128(0x40400000, float:3.0)
            float r6 = r6 * r3
            float r4 = r4 - r6
            float r6 = r0.f64611e
            float r7 = r6 * r16
            float r4 = r4 - r7
            int r4 = (int) r4
            int r4 = r4 / 4
            int r4 = r4 * 2
            float r4 = (float) r4
            r7 = 1069547520(0x3fc00000, float:1.5)
            float r3 = r3 * r7
            float r3 = r3 + r6
            float r3 = r3 + r4
            int r2 = r2.centerX()
            float r2 = (float) r2
            r1.translate(r2, r3)
            boolean r0 = r0.f64612f
            if (r0 == 0) goto Lf0
            if (r9 == 0) goto Le9
            r0 = -1
            goto Lea
        Le9:
            r0 = 1
        Lea:
            float r0 = (float) r0
            float r11 = r11 * r0
            r1.rotate(r11)
            goto Lf5
        Lf0:
            if (r9 == 0) goto Lf5
            r1.rotate(r12)
        Lf5:
            r1.drawPath(r5, r13)
            r1.restore()
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
            r0 = this;
            int r0 = r0.f64614h
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
            r0 = this;
            int r0 = r0.f64614h
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
            r0 = this;
            r0 = -3
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r3) {
            r2 = this;
            android.graphics.Paint r0 = r2.f64607a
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
            android.graphics.Paint r0 = r1.f64607a
            r0.setColorFilter(r2)
            r1.invalidateSelf()
            return
    }

    public void setProgress(float r2) {
            r1 = this;
            float r0 = r1.f64615i
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lb
            r1.f64615i = r2
            r1.invalidateSelf()
        Lb:
            return
    }
}
