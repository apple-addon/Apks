package p395t5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends android.graphics.drawable.Drawable implements android.graphics.drawable.Animatable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final android.view.animation.LinearInterpolator f76069g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p293o3.b f76070h = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f76071j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t5.d.a f76072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f76073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.res.Resources f76074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.animation.ValueAnimator f76075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f76076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f76077f;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.RectF f76078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.graphics.Paint f76079b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.graphics.Paint f76080c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final android.graphics.Paint f76081d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f76082e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f76083f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f76084g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f76085h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int[] f76086i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f76087j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f76088k;
        public float l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f76089m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f76090n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public android.graphics.Path f76091o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f76092p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public float f76093q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f76094r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f76095s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f76096t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f76097u;

        public a() {
                r4 = this;
                r4.<init>()
                android.graphics.RectF r0 = new android.graphics.RectF
                r0.<init>()
                r4.f76078a = r0
                android.graphics.Paint r0 = new android.graphics.Paint
                r0.<init>()
                r4.f76079b = r0
                android.graphics.Paint r1 = new android.graphics.Paint
                r1.<init>()
                r4.f76080c = r1
                android.graphics.Paint r2 = new android.graphics.Paint
                r2.<init>()
                r4.f76081d = r2
                r3 = 0
                r4.f76082e = r3
                r4.f76083f = r3
                r4.f76084g = r3
                r3 = 1084227584(0x40a00000, float:5.0)
                r4.f76085h = r3
                r3 = 1065353216(0x3f800000, float:1.0)
                r4.f76092p = r3
                r3 = 255(0xff, float:3.57E-43)
                r4.f76096t = r3
                android.graphics.Paint$Cap r4 = android.graphics.Paint.Cap.SQUARE
                r0.setStrokeCap(r4)
                r4 = 1
                r0.setAntiAlias(r4)
                android.graphics.Paint$Style r3 = android.graphics.Paint.Style.STROKE
                r0.setStyle(r3)
                android.graphics.Paint$Style r0 = android.graphics.Paint.Style.FILL
                r1.setStyle(r0)
                r1.setAntiAlias(r4)
                r4 = 0
                r2.setColor(r4)
                return
        }

        public final void a(int r2) {
                r1 = this;
                r1.f76087j = r2
                int[] r0 = r1.f76086i
                r2 = r0[r2]
                r1.f76097u = r2
                return
        }
    }

    static {
            android.view.animation.LinearInterpolator r0 = new android.view.animation.LinearInterpolator
            r0.<init>()
            p395t5.d.f76069g = r0
            o3.b r0 = new o3.b
            r0.<init>()
            p395t5.d.f76070h = r0
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            int[] r0 = new int[]{r0}
            p395t5.d.f76071j = r0
            return
    }

    public d(android.content.Context r3) {
            r2 = this;
            r2.<init>()
            r3.getClass()
            android.content.res.Resources r3 = r3.getResources()
            r2.f76074c = r3
            t5.d$a r3 = new t5.d$a
            r3.<init>()
            r2.f76072a = r3
            int[] r0 = p395t5.d.f76071j
            r3.f76086i = r0
            r0 = 0
            r3.a(r0)
            r0 = 1075838976(0x40200000, float:2.5)
            r3.f76085h = r0
            android.graphics.Paint r1 = r3.f76079b
            r1.setStrokeWidth(r0)
            r2.invalidateSelf()
            r0 = 2
            float[] r0 = new float[r0]
            r0 = {x0052: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r0 = android.animation.ValueAnimator.ofFloat(r0)
            t5.b r1 = new t5.b
            r1.<init>(r2, r3)
            r0.addUpdateListener(r1)
            r1 = -1
            r0.setRepeatCount(r1)
            r1 = 1
            r0.setRepeatMode(r1)
            android.view.animation.LinearInterpolator r1 = p395t5.d.f76069g
            r0.setInterpolator(r1)
            t5.c r1 = new t5.c
            r1.<init>(r2, r3)
            r0.addListener(r1)
            r2.f76075d = r0
            return
    }

    public static void d(float r8, t5.d.a r9) {
            r0 = 1061158912(0x3f400000, float:0.75)
            int r1 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r1 <= 0) goto L53
            float r8 = r8 - r0
            r0 = 1048576000(0x3e800000, float:0.25)
            float r8 = r8 / r0
            int[] r0 = r9.f76086i
            int r1 = r9.f76087j
            r2 = r0[r1]
            int r1 = r1 + 1
            int r3 = r0.length
            int r1 = r1 % r3
            r0 = r0[r1]
            int r1 = r2 >> 24
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r3 = r2 >> 16
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r4 = r2 >> 8
            r4 = r4 & 255(0xff, float:3.57E-43)
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r5 = r0 >> 24
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r6 = r0 >> 16
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r7 = r0 >> 8
            r7 = r7 & 255(0xff, float:3.57E-43)
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r5 = r5 - r1
            float r5 = (float) r5
            float r5 = r5 * r8
            int r5 = (int) r5
            int r1 = r1 + r5
            int r1 = r1 << 24
            int r6 = r6 - r3
            float r5 = (float) r6
            float r5 = r5 * r8
            int r5 = (int) r5
            int r3 = r3 + r5
            int r3 = r3 << 16
            r1 = r1 | r3
            int r7 = r7 - r4
            float r3 = (float) r7
            float r3 = r3 * r8
            int r3 = (int) r3
            int r4 = r4 + r3
            int r3 = r4 << 8
            r1 = r1 | r3
            int r0 = r0 - r2
            float r0 = (float) r0
            float r8 = r8 * r0
            int r8 = (int) r8
            int r2 = r2 + r8
            r8 = r1 | r2
            r9.f76097u = r8
            return
        L53:
            int[] r8 = r9.f76086i
            int r0 = r9.f76087j
            r8 = r8[r0]
            r9.f76097u = r8
            return
    }

    public final void a(float r8, t5.d.a r9, boolean r10) {
            r7 = this;
            boolean r0 = r7.f76077f
            r1 = 1008981770(0x3c23d70a, float:0.01)
            if (r0 == 0) goto L2f
            d(r8, r9)
            float r7 = r9.f76089m
            r10 = 1061997773(0x3f4ccccd, float:0.8)
            float r7 = r7 / r10
            double r2 = (double) r7
            double r2 = java.lang.Math.floor(r2)
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r2 = r2 + r4
            float r7 = (float) r2
            float r10 = r9.f76088k
            float r0 = r9.l
            float r1 = r0 - r1
            float r1 = r1 - r10
            float r1 = r1 * r8
            float r1 = r1 + r10
            r9.f76082e = r1
            r9.f76083f = r0
            float r10 = r9.f76089m
            float r7 = I6.P.a(r7, r10, r8, r10)
            r9.f76084g = r7
            return
        L2f:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r2 != 0) goto L39
            if (r10 == 0) goto L38
            goto L39
        L38:
            return
        L39:
            float r10 = r9.f76089m
            r2 = 1056964608(0x3f000000, float:0.5)
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            o3.b r4 = p395t5.d.f76070h
            r5 = 1061830001(0x3f4a3d71, float:0.79)
            if (r3 >= 0) goto L52
            float r0 = r8 / r2
            float r2 = r9.f76088k
            float r0 = r4.getInterpolation(r0)
            float r0 = r0 * r5
            float r0 = r0 + r1
            float r0 = r0 + r2
            goto L64
        L52:
            float r3 = r8 - r2
            float r3 = r3 / r2
            float r2 = r9.f76088k
            float r2 = r2 + r5
            float r3 = r4.getInterpolation(r3)
            float r0 = r0 - r3
            float r0 = r0 * r5
            float r0 = r0 + r1
            float r0 = r2 - r0
            r6 = r2
            r2 = r0
            r0 = r6
        L64:
            r1 = 1045891644(0x3e570a3c, float:0.20999998)
            float r1 = r1 * r8
            float r1 = r1 + r10
            float r10 = r7.f76076e
            float r8 = r8 + r10
            r10 = 1129840640(0x43580000, float:216.0)
            float r8 = r8 * r10
            r9.f76082e = r2
            r9.f76083f = r0
            r9.f76084g = r1
            r7.f76073b = r8
            return
    }

    public final void b(float r3, float r4, float r5, float r6) {
            r2 = this;
            android.content.res.Resources r0 = r2.f76074c
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            float r4 = r4 * r0
            t5.d$a r2 = r2.f76072a
            r2.f76085h = r4
            android.graphics.Paint r1 = r2.f76079b
            r1.setStrokeWidth(r4)
            float r3 = r3 * r0
            r2.f76093q = r3
            r3 = 0
            r2.a(r3)
            float r5 = r5 * r0
            float r6 = r6 * r0
            int r3 = (int) r5
            r2.f76094r = r3
            int r3 = (int) r6
            r2.f76095s = r3
            return
    }

    public final void c(int r4) {
            r3 = this;
            if (r4 != 0) goto Le
            r4 = 1094713344(0x41400000, float:12.0)
            r0 = 1086324736(0x40c00000, float:6.0)
            r1 = 1093664768(0x41300000, float:11.0)
            r2 = 1077936128(0x40400000, float:3.0)
            r3.b(r1, r2, r4, r0)
            goto L19
        Le:
            r4 = 1092616192(0x41200000, float:10.0)
            r0 = 1084227584(0x40a00000, float:5.0)
            r1 = 1089470464(0x40f00000, float:7.5)
            r2 = 1075838976(0x40200000, float:2.5)
            r3.b(r1, r2, r4, r0)
        L19:
            r3.invalidateSelf()
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r12) {
            r11 = this;
            android.graphics.Rect r0 = r11.getBounds()
            r12.save()
            float r1 = r11.f76073b
            float r2 = r0.exactCenterX()
            float r3 = r0.exactCenterY()
            r12.rotate(r1, r2, r3)
            t5.d$a r11 = r11.f76072a
            android.graphics.RectF r2 = r11.f76078a
            float r1 = r11.f76093q
            float r3 = r11.f76085h
            r7 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r7
            float r3 = r3 + r1
            r8 = 0
            int r1 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r1 > 0) goto L43
            int r1 = r0.width()
            int r3 = r0.height()
            int r1 = java.lang.Math.min(r1, r3)
            float r1 = (float) r1
            float r1 = r1 / r7
            int r3 = r11.f76094r
            float r3 = (float) r3
            float r4 = r11.f76092p
            float r3 = r3 * r4
            float r3 = r3 / r7
            float r4 = r11.f76085h
            float r4 = r4 / r7
            float r3 = java.lang.Math.max(r3, r4)
            float r3 = r1 - r3
        L43:
            int r1 = r0.centerX()
            float r1 = (float) r1
            float r1 = r1 - r3
            int r4 = r0.centerY()
            float r4 = (float) r4
            float r4 = r4 - r3
            int r5 = r0.centerX()
            float r5 = (float) r5
            float r5 = r5 + r3
            int r0 = r0.centerY()
            float r0 = (float) r0
            float r0 = r0 + r3
            r2.set(r1, r4, r5, r0)
            float r0 = r11.f76082e
            float r1 = r11.f76084g
            float r0 = r0 + r1
            r3 = 1135869952(0x43b40000, float:360.0)
            float r0 = r0 * r3
            float r4 = r11.f76083f
            float r4 = r4 + r1
            float r4 = r4 * r3
            float r4 = r4 - r0
            android.graphics.Paint r6 = r11.f76079b
            int r1 = r11.f76097u
            r6.setColor(r1)
            int r1 = r11.f76096t
            r6.setAlpha(r1)
            float r1 = r11.f76085h
            float r1 = r1 / r7
            r2.inset(r1, r1)
            float r3 = r2.centerX()
            float r5 = r2.centerY()
            float r9 = r2.width()
            float r9 = r9 / r7
            android.graphics.Paint r10 = r11.f76081d
            r12.drawCircle(r3, r5, r9, r10)
            float r1 = -r1
            r2.inset(r1, r1)
            r5 = 0
            r1 = r12
            r3 = r0
            r1.drawArc(r2, r3, r4, r5, r6)
            boolean r12 = r11.f76090n
            if (r12 == 0) goto L121
            android.graphics.Path r12 = r11.f76091o
            if (r12 != 0) goto Lae
            android.graphics.Path r12 = new android.graphics.Path
            r12.<init>()
            r11.f76091o = r12
            android.graphics.Path$FillType r0 = android.graphics.Path.FillType.EVEN_ODD
            r12.setFillType(r0)
            goto Lb1
        Lae:
            r12.reset()
        Lb1:
            float r12 = r2.width()
            float r0 = r2.height()
            float r12 = java.lang.Math.min(r12, r0)
            float r12 = r12 / r7
            int r0 = r11.f76094r
            float r0 = (float) r0
            float r5 = r11.f76092p
            float r0 = r0 * r5
            float r0 = r0 / r7
            android.graphics.Path r5 = r11.f76091o
            r5.moveTo(r8, r8)
            android.graphics.Path r5 = r11.f76091o
            int r6 = r11.f76094r
            float r6 = (float) r6
            float r9 = r11.f76092p
            float r6 = r6 * r9
            r5.lineTo(r6, r8)
            android.graphics.Path r5 = r11.f76091o
            int r6 = r11.f76094r
            float r6 = (float) r6
            float r8 = r11.f76092p
            float r6 = r6 * r8
            float r6 = r6 / r7
            int r9 = r11.f76095s
            float r9 = (float) r9
            float r9 = r9 * r8
            r5.lineTo(r6, r9)
            android.graphics.Path r5 = r11.f76091o
            float r6 = r2.centerX()
            float r6 = r6 + r12
            float r6 = r6 - r0
            float r12 = r2.centerY()
            float r0 = r11.f76085h
            float r0 = r0 / r7
            float r0 = r0 + r12
            r5.offset(r6, r0)
            android.graphics.Path r12 = r11.f76091o
            r12.close()
            android.graphics.Paint r12 = r11.f76080c
            int r0 = r11.f76097u
            r12.setColor(r0)
            int r0 = r11.f76096t
            r12.setAlpha(r0)
            r1.save()
            float r0 = r3 + r4
            float r3 = r2.centerX()
            float r2 = r2.centerY()
            r1.rotate(r0, r3, r2)
            android.graphics.Path r11 = r11.f76091o
            r1.drawPath(r11, r12)
            r1.restore()
        L121:
            r1.restore()
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
            r0 = this;
            t5.d$a r0 = r0.f76072a
            int r0 = r0.f76096t
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
            r0 = this;
            r0 = -3
            return r0
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
            r0 = this;
            android.animation.ValueAnimator r0 = r0.f76075d
            boolean r0 = r0.isRunning()
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r2) {
            r1 = this;
            t5.d$a r0 = r1.f76072a
            r0.f76096t = r2
            r1.invalidateSelf()
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(android.graphics.ColorFilter r2) {
            r1 = this;
            t5.d$a r0 = r1.f76072a
            android.graphics.Paint r0 = r0.f76079b
            r0.setColorFilter(r2)
            r1.invalidateSelf()
            return
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
            r4 = this;
            android.animation.ValueAnimator r0 = r4.f76075d
            r0.cancel()
            t5.d$a r0 = r4.f76072a
            float r1 = r0.f76082e
            r0.f76088k = r1
            float r2 = r0.f76083f
            r0.l = r2
            float r3 = r0.f76084g
            r0.f76089m = r3
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 == 0) goto L27
            r0 = 1
            r4.f76077f = r0
            android.animation.ValueAnimator r0 = r4.f76075d
            r1 = 666(0x29a, double:3.29E-321)
            r0.setDuration(r1)
            android.animation.ValueAnimator r4 = r4.f76075d
            r4.start()
            return
        L27:
            r1 = 0
            r0.a(r1)
            r1 = 0
            r0.f76088k = r1
            r0.l = r1
            r0.f76089m = r1
            r0.f76082e = r1
            r0.f76083f = r1
            r0.f76084g = r1
            android.animation.ValueAnimator r0 = r4.f76075d
            r1 = 1332(0x534, double:6.58E-321)
            r0.setDuration(r1)
            android.animation.ValueAnimator r4 = r4.f76075d
            r4.start()
            return
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
            r4 = this;
            android.animation.ValueAnimator r0 = r4.f76075d
            r0.cancel()
            r0 = 0
            r4.f76073b = r0
            t5.d$a r1 = r4.f76072a
            boolean r2 = r1.f76090n
            r3 = 0
            if (r2 == 0) goto L11
            r1.f76090n = r3
        L11:
            r1.a(r3)
            r1.f76088k = r0
            r1.l = r0
            r1.f76089m = r0
            r1.f76082e = r0
            r1.f76083f = r0
            r1.f76084g = r0
            r4.invalidateSelf()
            return
    }
}
