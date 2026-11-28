package Ua;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class L extends android.view.View {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f22321H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f22322L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f22323M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public android.animation.ValueAnimator f22324Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Ua.EnumC2454e f22325T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f22326U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float[] f22327V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f22328W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.graphics.Bitmap f22329a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f22330a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f22331b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final android.graphics.Canvas f22332b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f22333c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public android.graphics.Bitmap f22334c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f22335d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final android.graphics.Paint f22336d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f22337e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final android.graphics.Paint f22338e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.LinkedHashMap f22339f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final android.graphics.Paint f22340f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.graphics.Bitmap f22341g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final android.graphics.Paint f22342g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.graphics.BitmapShader f22343h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final android.graphics.Matrix f22344h0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.graphics.Bitmap f22345j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.graphics.BitmapShader f22346k;
    public android.graphics.Bitmap l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f22347x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public android.animation.ValueAnimator f22348y;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22349a = null;

        static {
                Ua.e[] r0 = Ua.EnumC2454e.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Ua.e r1 = Ua.EnumC2454e.FULL     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Ua.e r1 = Ua.EnumC2454e.REDUCED     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Ua.e r1 = Ua.EnumC2454e.STATIC     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                Ua.L.a.f22349a = r0
                return
        }
    }

    public L(android.content.Context r4) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            r3.<init>(r4, r0)
            r4 = 1065353216(0x3f800000, float:1.0)
            r3.f22333c = r4
            r0 = 1075838976(0x40200000, float:2.5)
            r3.f22337e = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r3.f22339f = r0
            r3.f22347x = r4
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r3.f22321H = r0
            r3.f22322L = r0
            r3.f22323M = r4
            Ua.e r4 = Ua.EnumC2454e.FULL
            r3.f22325T = r4
            r4 = 25
            r3.f22330a0 = r4
            android.graphics.Canvas r4 = new android.graphics.Canvas
            r4.<init>()
            r3.f22332b0 = r4
            android.graphics.Paint r4 = new android.graphics.Paint
            r0 = 7
            r4.<init>(r0)
            android.graphics.ColorMatrix r1 = new android.graphics.ColorMatrix
            r1.<init>()
            float r2 = r3.f22337e
            r1.setSaturation(r2)
            android.graphics.ColorMatrixColorFilter r2 = new android.graphics.ColorMatrixColorFilter
            r2.<init>(r1)
            r4.setColorFilter(r2)
            r3.f22336d0 = r4
            android.graphics.Paint r4 = new android.graphics.Paint
            r4.<init>(r0)
            r3.f22338e0 = r4
            android.graphics.Paint r4 = new android.graphics.Paint
            r4.<init>(r0)
            android.graphics.Paint$Style r1 = android.graphics.Paint.Style.FILL
            r4.setStyle(r1)
            r3.f22340f0 = r4
            android.graphics.Paint r4 = new android.graphics.Paint
            r4.<init>(r0)
            r4.setStyle(r1)
            r3.f22342g0 = r4
            android.graphics.Matrix r4 = new android.graphics.Matrix
            r4.<init>()
            r3.f22344h0 = r4
            return
    }

    public final void a(float r3) {
            r2 = this;
            float r0 = r2.f22337e
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L7
            return
        L7:
            r2.f22337e = r3
            android.graphics.ColorMatrix r0 = new android.graphics.ColorMatrix
            r0.<init>()
            r0.setSaturation(r3)
            android.graphics.Paint r3 = r2.f22336d0
            android.graphics.ColorMatrixColorFilter r1 = new android.graphics.ColorMatrixColorFilter
            r1.<init>(r0)
            r3.setColorFilter(r1)
            r2.invalidate()
            return
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
            r5 = this;
            super.onDetachedFromWindow()
            android.animation.ValueAnimator r0 = r5.f22348y
            if (r0 == 0) goto La
            r0.cancel()
        La:
            r0 = 0
            r5.f22348y = r0
            android.animation.ValueAnimator r1 = r5.f22324Q
            if (r1 == 0) goto L14
            r1.cancel()
        L14:
            r5.f22324Q = r0
            android.graphics.Bitmap r1 = r5.f22334c0
            if (r1 == 0) goto L1d
            r1.recycle()
        L1d:
            r5.f22334c0 = r0
            android.graphics.Bitmap r1 = r5.f22345j
            android.graphics.Bitmap r2 = r5.l
            android.graphics.Bitmap[] r1 = new android.graphics.Bitmap[]{r1, r2}
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            r3 = 0
        L2d:
            r4 = 2
            if (r3 >= r4) goto L3a
            r4 = r1[r3]
            if (r4 == 0) goto L37
            r2.add(r4)
        L37:
            int r3 = r3 + 1
            goto L2d
        L3a:
            java.util.Iterator r1 = r2.iterator()
        L3e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L4e
            java.lang.Object r2 = r1.next()
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            r2.recycle()
            goto L3e
        L4e:
            r5.f22345j = r0
            r5.l = r0
            java.util.LinkedHashMap r5 = r5.f22339f
            java.util.Collection r0 = r5.values()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L5e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L7d
            java.lang.Object r1 = r0.next()
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r2 = r1.component1()
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            java.lang.Object r1 = r1.component2()
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            r2.recycle()
            r1.recycle()
            goto L5e
        L7d:
            r5.clear()
            return
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r35) {
            r34 = this;
            r0 = r34
            r1 = r35
            java.lang.String r2 = "canvas"
            kotlin.jvm.internal.l.g(r1, r2)
            super.onDraw(r35)
            int r2 = r0.getWidth()
            if (r2 == 0) goto L3ec
            int r2 = r0.getHeight()
            if (r2 != 0) goto L1a
            goto L3ec
        L1a:
            float r2 = r0.f22323M
            r9 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            android.graphics.Paint r6 = r0.f22338e0
            r10 = 255(0xff, float:3.57E-43)
            if (r2 >= 0) goto L4b
            int r2 = r0.f22322L
            r6.setColor(r2)
            float r2 = r0.f22323M
            float r2 = r9 - r2
            float r3 = (float) r10
            float r2 = r2 * r3
            int r2 = (int) r2
            r6.setAlpha(r2)
            r1.drawPaint(r6)
            int r2 = r0.f22321H
            r6.setColor(r2)
            float r2 = r0.f22323M
            float r2 = r2 * r3
            int r2 = (int) r2
            r6.setAlpha(r2)
            r1.drawPaint(r6)
            r6.setAlpha(r10)
            goto L53
        L4b:
            int r2 = r0.f22321H
            r6.setColor(r2)
            r1.drawPaint(r6)
        L53:
            android.graphics.Bitmap r2 = r0.f22329a
            if (r2 == 0) goto L3ec
            boolean r3 = r2.isRecycled()
            if (r3 == 0) goto L5f
            goto L3ec
        L5f:
            float r3 = r0.f22331b
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            r5 = 0
            if (r3 != 0) goto L75
            float r3 = r0.f22333c
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r3 != 0) goto L75
            float r3 = r0.f22335d
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L75
            r11 = r5
            goto L76
        L75:
            r11 = 1
        L76:
            if (r11 == 0) goto L7d
            long r14 = java.lang.System.currentTimeMillis()
            goto L7f
        L7d:
            r14 = 0
        L7f:
            int r3 = r0.getWidth()
            float r3 = (float) r3
            r16 = 1067869798(0x3fa66666, float:1.3)
            float r3 = r3 * r16
            r17 = r9
            r9 = 24
            r18 = r4
            float r4 = (float) r9
            float r3 = r3 / r4
            int r3 = (int) r3
            int r9 = r0.getHeight()
            float r9 = (float) r9
            float r9 = r9 * r16
            float r9 = r9 / r4
            int r4 = (int) r9
            kotlin.Pair r9 = new kotlin.Pair
            r19 = 0
            java.lang.Integer r12 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r4)
            r9.<init>(r12, r13)
            java.util.LinkedHashMap r12 = r0.f22339f
            boolean r13 = r12.containsKey(r9)
            if (r13 == 0) goto Ldb
            java.lang.Object r9 = r12.get(r9)
            kotlin.Pair r9 = (kotlin.Pair) r9
            if (r9 == 0) goto Lc2
            java.lang.Object r12 = r9.getFirst()
            android.graphics.Bitmap r12 = (android.graphics.Bitmap) r12
            if (r12 != 0) goto Lc8
        Lc2:
            android.graphics.Bitmap$Config r12 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r12 = android.graphics.Bitmap.createBitmap(r3, r4, r12)
        Lc8:
            if (r9 == 0) goto Ld2
            java.lang.Object r9 = r9.getSecond()
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            if (r9 != 0) goto Ld8
        Ld2:
            android.graphics.Bitmap$Config r9 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r9 = android.graphics.Bitmap.createBitmap(r3, r4, r9)
        Ld8:
            r21 = 1
            goto L13f
        Ldb:
            int r13 = r12.size()
            r21 = 1
            r8 = 20
            if (r13 < r8) goto L12b
            java.util.Set r8 = r12.entrySet()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.lang.Object r8 = p042bi.v.c0(r8)
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            if (r8 == 0) goto L106
            java.lang.Object r13 = r8.getValue()
            kotlin.Pair r13 = (kotlin.Pair) r13
            if (r13 == 0) goto L106
            java.lang.Object r13 = r13.getFirst()
            android.graphics.Bitmap r13 = (android.graphics.Bitmap) r13
            if (r13 == 0) goto L106
            r13.recycle()
        L106:
            if (r8 == 0) goto L11b
            java.lang.Object r13 = r8.getValue()
            kotlin.Pair r13 = (kotlin.Pair) r13
            if (r13 == 0) goto L11b
            java.lang.Object r13 = r13.getSecond()
            android.graphics.Bitmap r13 = (android.graphics.Bitmap) r13
            if (r13 == 0) goto L11b
            r13.recycle()
        L11b:
            if (r8 == 0) goto L12b
            java.lang.Object r8 = r8.getKey()
            kotlin.Pair r8 = (kotlin.Pair) r8
            if (r8 == 0) goto L12b
            java.lang.Object r8 = r12.remove(r8)
            kotlin.Pair r8 = (kotlin.Pair) r8
        L12b:
            android.graphics.Bitmap$Config r8 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r13 = android.graphics.Bitmap.createBitmap(r3, r4, r8)
            android.graphics.Bitmap r8 = android.graphics.Bitmap.createBitmap(r3, r4, r8)
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r13, r8)
            r12.put(r9, r10)
            r9 = r8
            r12 = r13
        L13f:
            android.graphics.Bitmap r8 = r0.f22341g
            boolean r8 = kotlin.jvm.internal.l.c(r8, r12)
            if (r8 != 0) goto L148
            r9 = r12
        L148:
            r0.f22341g = r9
            android.graphics.Canvas r8 = r0.f22332b0
            r8.setBitmap(r9)
            android.graphics.PorterDuff$Mode r10 = android.graphics.PorterDuff.Mode.CLEAR
            r8.drawColor(r5, r10)
            int r10 = java.lang.Math.max(r3, r4)
            float r10 = (float) r10
            float r10 = r10 * r16
            int r12 = r2.getHeight()
            float r12 = (float) r12
            float r12 = r10 / r12
            r13 = r5
        L163:
            r5 = 3
            r31 = 1073741824(0x40000000, float:2.0)
            if (r13 >= r5) goto L202
            int r5 = r8.save()
            java.util.List<java.lang.Float> r7 = Ua.c0.f22424c     // Catch: java.lang.Throwable -> L1c0
            java.lang.Object r7 = r7.get(r13)     // Catch: java.lang.Throwable -> L1c0
            java.lang.Number r7 = (java.lang.Number) r7     // Catch: java.lang.Throwable -> L1c0
            float r7 = r7.floatValue()     // Catch: java.lang.Throwable -> L1c0
            float r1 = r0.f22333c     // Catch: java.lang.Throwable -> L1c0
            float r7 = r7 * r1
            float r1 = r0.f22331b     // Catch: java.lang.Throwable -> L1c0
            r22 = r1
            java.util.List<java.lang.Integer> r1 = Ua.c0.f22425d     // Catch: java.lang.Throwable -> L1c0
            java.lang.Object r1 = r1.get(r13)     // Catch: java.lang.Throwable -> L1c0
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> L1c0
            float r1 = r1.floatValue()     // Catch: java.lang.Throwable -> L1c0
            float r1 = r1 * r22
            r22 = r7
            java.util.List<java.lang.Float> r7 = Ua.c0.f22422a     // Catch: java.lang.Throwable -> L1c0
            java.lang.Object r7 = r7.get(r13)     // Catch: java.lang.Throwable -> L1c0
            java.lang.Number r7 = (java.lang.Number) r7     // Catch: java.lang.Throwable -> L1c0
            float r7 = r7.floatValue()     // Catch: java.lang.Throwable -> L1c0
            r23 = r7
            java.util.List<java.lang.Float> r7 = Ua.c0.f22423b     // Catch: java.lang.Throwable -> L1c0
            java.lang.Object r7 = r7.get(r13)     // Catch: java.lang.Throwable -> L1c0
            java.lang.Number r7 = (java.lang.Number) r7     // Catch: java.lang.Throwable -> L1c0
            float r7 = r7.floatValue()     // Catch: java.lang.Throwable -> L1c0
            r24 = r7
            float r7 = (float) r4     // Catch: java.lang.Throwable -> L1c0
            float r24 = r24 * r7
            if (r13 == 0) goto L1c2
            r25 = r4
            r26 = r7
            r4 = 2
            float r7 = (float) r4     // Catch: java.lang.Throwable -> L1c0
            float r7 = r7 * r10
            float r7 = r7 + r26
            float r4 = r0.f22335d     // Catch: java.lang.Throwable -> L1c0
            float r4 = r4 * r7
            float r4 = r4 - r10
            float r24 = r4 + r24
            goto L1c6
        L1c0:
            r0 = move-exception
            goto L1fe
        L1c2:
            r25 = r4
            r26 = r7
        L1c6:
            float r4 = (float) r3     // Catch: java.lang.Throwable -> L1c0
            float r7 = r4 / r31
            float r4 = r4 * r23
            float r4 = r4 + r7
            float r7 = r26 / r31
            float r7 = r7 + r24
            r8.translate(r4, r7)     // Catch: java.lang.Throwable -> L1c0
            r8.rotate(r1)     // Catch: java.lang.Throwable -> L1c0
            float r7 = r12 * r22
            r8.scale(r7, r7)     // Catch: java.lang.Throwable -> L1c0
            int r1 = r2.getWidth()     // Catch: java.lang.Throwable -> L1c0
            int r1 = -r1
            float r1 = (float) r1     // Catch: java.lang.Throwable -> L1c0
            float r1 = r1 / r31
            int r4 = r2.getHeight()     // Catch: java.lang.Throwable -> L1c0
            int r4 = -r4
            float r4 = (float) r4     // Catch: java.lang.Throwable -> L1c0
            float r4 = r4 / r31
            android.graphics.Paint r7 = r0.f22336d0     // Catch: java.lang.Throwable -> L1c0
            r8.drawBitmap(r2, r1, r4, r7)     // Catch: java.lang.Throwable -> L1c0
            r8.restore()     // Catch: java.lang.Throwable -> L1c0
            r8.restoreToCount(r5)
            int r13 = r13 + 1
            r1 = r35
            r4 = r25
            goto L163
        L1fe:
            r8.restoreToCount(r5)
            throw r0
        L202:
            float r1 = r0.f22328W
            int r2 = (r1 > r18 ? 1 : (r1 == r18 ? 0 : -1))
            if (r2 <= 0) goto L227
            android.graphics.Paint r2 = r0.f22340f0
            r3 = 255(0xff, float:3.57E-43)
            float r4 = (float) r3
            float r1 = r1 * r4
            int r1 = (int) r1
            r4 = 0
            int r1 = android.graphics.Color.argb(r1, r4, r4, r4)
            r2.setColor(r1)
            r8.drawPaint(r2)
            android.graphics.Paint r1 = r0.f22342g0
            r2 = 5
            int r2 = android.graphics.Color.argb(r2, r3, r3, r3)
            r1.setColor(r2)
            r8.drawPaint(r1)
        L227:
            Ua.e r1 = r0.f22325T
            Ua.e r2 = Ua.EnumC2454e.STATIC
            r3 = 6
            if (r1 != r2) goto L2c9
            float[] r1 = r0.f22327V
            if (r1 == 0) goto L2c9
            android.graphics.Bitmap r1 = r0.f22334c0
            if (r1 == 0) goto L254
            int r2 = r1.getWidth()
            int r4 = r9.getWidth()
            if (r2 != r4) goto L251
            int r2 = r1.getHeight()
            int r4 = r9.getHeight()
            if (r2 != r4) goto L251
            boolean r2 = r1.isRecycled()
            if (r2 != 0) goto L251
            goto L252
        L251:
            r1 = 0
        L252:
            if (r1 != 0) goto L264
        L254:
            int r1 = r9.getWidth()
            int r2 = r9.getHeight()
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r1, r2, r4)
            r0.f22334c0 = r1
        L264:
            android.graphics.Canvas r2 = new android.graphics.Canvas
            r2.<init>(r1)
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.CLEAR
            r7 = 0
            r2.drawColor(r7, r4)
            float[] r4 = r0.f22327V
            kotlin.jvm.internal.l.d(r4)
            z0.T r7 = Ua.X.f22387a
            java.lang.String r7 = "bm"
            kotlin.jvm.internal.l.g(r9, r7)
            int r7 = r9.getWidth()
            int r8 = r9.getHeight()
            r10 = 72
            float[] r10 = new float[r10]
            r12 = 0
        L288:
            if (r12 >= r3) goto L2ae
            r13 = 0
        L28b:
            if (r13 >= r3) goto L2a9
            int r18 = r12 * 12
            r32 = 2
            int r22 = r13 * 2
            int r22 = r22 + r18
            int r18 = r22 + 1
            r23 = r4[r22]
            float r5 = (float) r7
            float r23 = r23 * r5
            r10[r22] = r23
            r5 = r4[r18]
            float r3 = (float) r8
            float r5 = r5 * r3
            r10[r18] = r5
            int r13 = r13 + 1
            r3 = 6
            r5 = 3
            goto L28b
        L2a9:
            int r12 = r12 + 1
            r3 = 6
            r5 = 3
            goto L288
        L2ae:
            r27 = 0
            r28 = 0
            r24 = 5
            r25 = 5
            r29 = 0
            r30 = 0
            r22 = r2
            r23 = r9
            r26 = r10
            r22.drawBitmapMesh(r23, r24, r25, r26, r27, r28, r29, r30)
            android.util.Pair r3 = new android.util.Pair
            r3.<init>(r9, r2)
            r9 = r1
        L2c9:
            com.google.android.renderscript.Toolkit r1 = com.google.android.renderscript.Toolkit.f55374a
            int r2 = r0.f22330a0
            android.graphics.Bitmap r1 = com.google.android.renderscript.Toolkit.a(r1, r9, r2)
            android.graphics.Matrix r2 = r0.f22344h0
            r2.reset()
            r3 = 1103101952(0x41c00000, float:24.0)
            r2.setScale(r3, r3)
            int r3 = r1.getWidth()
            int r4 = r1.getHeight()
            float r3 = (float) r3
            float r5 = r3 / r16
            float r3 = r3 - r5
            float r3 = -r3
            float r3 = r3 / r31
            float r4 = (float) r4
            float r5 = r4 / r16
            float r4 = r4 - r5
            float r4 = -r4
            float r4 = r4 / r31
            r2.preTranslate(r3, r4)
            android.graphics.BitmapShader r3 = new android.graphics.BitmapShader
            android.graphics.Shader$TileMode r4 = android.graphics.Shader.TileMode.CLAMP
            android.graphics.Shader$TileMode r5 = android.graphics.Shader.TileMode.MIRROR
            r3.<init>(r1, r4, r5)
            r3.setLocalMatrix(r2)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r3, r1)
            java.lang.Object r1 = r2.component1()
            android.graphics.BitmapShader r1 = (android.graphics.BitmapShader) r1
            java.lang.Object r2 = r2.component2()
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            r0.f22343h = r1
            r0.f22345j = r2
            if (r11 == 0) goto L352
            int r1 = (r14 > r19 ? 1 : (r14 == r19 ? 0 : -1))
            if (r1 <= 0) goto L352
            long r1 = java.lang.System.currentTimeMillis()
            long r1 = r1 - r14
            r3 = 15
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L32d
            int r1 = r0.f22326U
            int r1 = r1 + 1
            r0.f22326U = r1
            goto L338
        L32d:
            Ua.e r1 = r0.f22325T
            Ua.e r2 = Ua.EnumC2454e.FULL
            if (r1 == r2) goto L335
            r0.f22325T = r2
        L335:
            r4 = 0
            r0.f22326U = r4
        L338:
            int r1 = r0.f22326U
            r2 = 6
            if (r1 <= r2) goto L346
            Ua.e r1 = r0.f22325T
            Ua.e r2 = Ua.EnumC2454e.STATIC
            if (r1 == r2) goto L352
            r0.f22325T = r2
            goto L352
        L346:
            r2 = 3
            if (r1 <= r2) goto L353
            Ua.e r1 = r0.f22325T
            Ua.e r3 = Ua.EnumC2454e.REDUCED
            if (r1 == r3) goto L353
            r0.f22325T = r3
            goto L353
        L352:
            r2 = 3
        L353:
            float r1 = r0.f22347x
            int r1 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            if (r1 >= 0) goto L3a2
            android.graphics.BitmapShader r1 = r0.f22346k
            if (r1 == 0) goto L3a2
            r6.setShader(r1)
            float r1 = r0.f22347x
            float r9 = r17 - r1
            r3 = 255(0xff, float:3.57E-43)
            float r7 = (float) r3
            float r9 = r9 * r7
            int r1 = (int) r9
            r6.setAlpha(r1)
            int r1 = r0.getWidth()
            float r4 = (float) r1
            int r1 = r0.getHeight()
            float r5 = (float) r1
            r33 = r2
            r2 = 0
            r3 = 0
            r1 = r35
            r8 = r33
            r1.drawRect(r2, r3, r4, r5, r6)
            android.graphics.BitmapShader r1 = r0.f22343h
            r6.setShader(r1)
            float r1 = r0.f22347x
            float r1 = r1 * r7
            int r1 = (int) r1
            r6.setAlpha(r1)
            int r1 = r0.getWidth()
            float r4 = (float) r1
            int r1 = r0.getHeight()
            float r5 = (float) r1
            r1 = r35
            r1.drawRect(r2, r3, r4, r5, r6)
            r3 = 255(0xff, float:3.57E-43)
            r6.setAlpha(r3)
            goto L3b9
        L3a2:
            r8 = r2
            android.graphics.BitmapShader r1 = r0.f22343h
            r6.setShader(r1)
            int r1 = r0.getWidth()
            float r4 = (float) r1
            int r1 = r0.getHeight()
            float r5 = (float) r1
            r2 = 0
            r3 = 0
            r1 = r35
            r1.drawRect(r2, r3, r4, r5, r6)
        L3b9:
            if (r11 != 0) goto L3c7
            float r1 = r0.f22347x
            int r1 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            if (r1 < 0) goto L3c7
            float r1 = r0.f22323M
            int r1 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            if (r1 >= 0) goto L3ec
        L3c7:
            Ua.e r1 = r0.f22325T
            int[] r2 = Ua.L.a.f22349a
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = r21
            if (r1 == r2) goto L3e3
            r4 = 2
            if (r1 == r4) goto L3da
            if (r1 != r8) goto L3dd
        L3da:
            r9 = 24
            goto L3e5
        L3dd:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L3e3:
            r9 = 60
        L3e5:
            r1 = 1000(0x3e8, double:4.94E-321)
            long r3 = (long) r9
            long r1 = r1 / r3
            r0.postInvalidateDelayed(r1)
        L3ec:
            return
    }

    @Override // android.view.View
    public final void setRotation(float r2) {
            r1 = this;
            float r0 = r1.f22331b
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            return
        L7:
            r1.f22331b = r2
            return
    }

    @Override // android.view.View
    public final void setTranslationY(float r2) {
            r1 = this;
            float r0 = r1.f22335d
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            return
        L7:
            r1.f22335d = r2
            return
    }
}
