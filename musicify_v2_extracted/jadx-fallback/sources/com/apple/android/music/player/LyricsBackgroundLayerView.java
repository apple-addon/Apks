package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LyricsBackgroundLayerView extends android.view.View {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final float f46044b0 = 0.0f;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final float f46045c0 = 0.0f;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final android.graphics.Bitmap f46046d0 = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final android.animation.ValueAnimator f46047H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final android.animation.ValueAnimator f46048L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final android.animation.ValueAnimator f46049M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f46050Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f46051T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f46052U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f46053V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f46054W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f46055a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f46056a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.graphics.Bitmap f46057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.graphics.Bitmap f46058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.HashMap f46059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.graphics.Bitmap f46060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.graphics.BitmapShader f46061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.graphics.Paint f46062g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.graphics.BitmapShader f46063h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final android.graphics.Paint f46064j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final android.graphics.Matrix f46065k;
    public android.graphics.Path l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float[] f46066x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final android.animation.ValueAnimator f46067y;


    static {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.densityDpi
            r1 = 420(0x1a4, float:5.89E-43)
            if (r0 < r1) goto L17
            r2 = 1103101952(0x41c00000, float:24.0)
            goto L19
        L17:
            r2 = 1098907648(0x41800000, float:16.0)
        L19:
            com.apple.android.music.player.LyricsBackgroundLayerView.f46044b0 = r2
            if (r0 < r1) goto L20
            r0 = 1116733440(0x42900000, float:72.0)
            goto L22
        L20:
            r0 = 1111490560(0x42400000, float:48.0)
        L22:
            com.apple.android.music.player.LyricsBackgroundLayerView.f46045c0 = r0
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            int[] r0 = new int[]{r0}
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
            r2 = 1
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r0, r2, r2, r1)
            com.apple.android.music.player.LyricsBackgroundLayerView.f46046d0 = r0
            return
    }

    public LyricsBackgroundLayerView(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public LyricsBackgroundLayerView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public LyricsBackgroundLayerView(android.content.Context r4, android.util.AttributeSet r5, int r6) {
            r3 = this;
            r0 = 2
            r1 = 0
            r3.<init>(r4, r5, r6, r1)
            android.content.Context r4 = r3.getContext()
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2131166491(0x7f07051b, float:1.7947229E38)
            float r4 = r4.getDimension(r5)
            r3.f46055a = r4
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r3.f46059d = r4
            r3.f46050Q = r1
            r3.f46051T = r1
            float r4 = com.apple.android.music.player.LyricsBackgroundLayerView.f46044b0
            r3.f46054W = r4
            r5 = 1075838976(0x40200000, float:2.5)
            r3.f46056a0 = r5
            android.graphics.Matrix r5 = new android.graphics.Matrix
            r5.<init>()
            r3.f46065k = r5
            r5.setScale(r4, r4)
            android.graphics.Paint r4 = new android.graphics.Paint
            r5 = 7
            r4.<init>(r5)
            r3.f46062g = r4
            android.graphics.Paint r4 = new android.graphics.Paint
            r4.<init>(r5)
            r3.f46064j = r4
            android.graphics.Paint r4 = r3.f46062g
            r4.setAlpha(r1)
            android.graphics.Paint r4 = r3.f46064j
            r5 = 255(0xff, float:3.57E-43)
            r4.setAlpha(r5)
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            float[] r6 = new float[r0]
            r6 = {x00da: FILL_ARRAY_DATA , data: [1065353216, 0} // fill-array
            android.animation.ValueAnimator r6 = android.animation.ValueAnimator.ofFloat(r6)
            r3.f46067y = r6
            r1 = 1000(0x3e8, double:4.94E-321)
            r6.setDuration(r1)
            android.animation.ValueAnimator r6 = r3.f46067y
            android.view.animation.PathInterpolator r1 = new android.view.animation.PathInterpolator
            r2 = 1050253722(0x3e99999a, float:0.3)
            r1.<init>(r5, r5, r2, r4)
            r6.setInterpolator(r1)
            android.animation.ValueAnimator r4 = r3.f46067y
            com.apple.android.music.player.M r5 = new com.apple.android.music.player.M
            r5.<init>(r3)
            r4.addListener(r5)
            float[] r4 = new float[r0]
            r4 = {x00e2: FILL_ARRAY_DATA , data: [0, -1011613696} // fill-array
            android.animation.ValueAnimator r4 = android.animation.ValueAnimator.ofFloat(r4)
            r3.f46047H = r4
            r5 = 120000(0x1d4c0, double:5.9288E-319)
            r4.setDuration(r5)
            android.animation.ValueAnimator r4 = r3.f46047H
            android.view.animation.LinearInterpolator r5 = new android.view.animation.LinearInterpolator
            r5.<init>()
            r4.setInterpolator(r5)
            android.animation.ValueAnimator r4 = r3.f46047H
            r5 = -1
            r4.setRepeatCount(r5)
            float[] r4 = new float[r0]
            r4 = {x00ea: FILL_ARRAY_DATA , data: [0, 1135869952} // fill-array
            android.animation.ValueAnimator r4 = android.animation.ValueAnimator.ofFloat(r4)
            r3.f46048L = r4
            r1 = 90000(0x15f90, double:4.4466E-319)
            r4.setDuration(r1)
            android.animation.ValueAnimator r4 = r3.f46048L
            android.view.animation.LinearInterpolator r6 = new android.view.animation.LinearInterpolator
            r6.<init>()
            r4.setInterpolator(r6)
            android.animation.ValueAnimator r4 = r3.f46048L
            r4.setRepeatCount(r5)
            float[] r4 = new float[r0]
            r4 = {x00f2: FILL_ARRAY_DATA , data: [0, 1135869952} // fill-array
            android.animation.ValueAnimator r4 = android.animation.ValueAnimator.ofFloat(r4)
            r3.f46049M = r4
            r0 = 70000(0x11170, double:3.45846E-319)
            r4.setDuration(r0)
            android.animation.ValueAnimator r4 = r3.f46049M
            android.view.animation.LinearInterpolator r6 = new android.view.animation.LinearInterpolator
            r6.<init>()
            r4.setInterpolator(r6)
            android.animation.ValueAnimator r3 = r3.f46049M
            r3.setRepeatCount(r5)
            return
    }

    public static android.util.Pair<android.graphics.Bitmap, android.graphics.Canvas> a(android.graphics.Bitmap r5, android.graphics.Canvas r6, int... r7) {
            int r0 = r7.length
            r1 = 0
        L2:
            if (r1 >= r0) goto L1a
            r2 = r7[r1]
            android.graphics.Paint r3 = new android.graphics.Paint
            r4 = 7
            r3.<init>(r4)
            android.graphics.Paint$Style r4 = android.graphics.Paint.Style.FILL
            r3.setStyle(r4)
            r3.setColor(r2)
            r6.drawPaint(r3)
            int r1 = r1 + 1
            goto L2
        L1a:
            android.util.Pair r7 = new android.util.Pair
            r7.<init>(r5, r6)
            return r7
    }

    public static android.graphics.Bitmap b(android.graphics.Bitmap r22, int r23, int r24, long r25, android.content.Context r27) {
            r0 = r22
            r1 = r23
            r2 = r24
            r3 = r25
            r5 = r27
            java.lang.Thread r7 = java.lang.Thread.currentThread()
            r7.getName()
            float r7 = (float) r1
            r8 = 1067869798(0x3fa66666, float:1.3)
            float r7 = r7 * r8
            float r9 = com.apple.android.music.player.LyricsBackgroundLayerView.f46044b0
            float r7 = r7 / r9
            int r7 = java.lang.Math.round(r7)
            float r10 = (float) r2
            float r10 = r10 * r8
            float r10 = r10 / r9
            int r10 = java.lang.Math.round(r10)
            android.graphics.Bitmap$Config r11 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r12 = android.graphics.Bitmap.createBitmap(r7, r10, r11)
            android.graphics.Canvas r13 = new android.graphics.Canvas
            r13.<init>(r12)
            int r14 = java.lang.Math.max(r7, r10)
            float r14 = (float) r14
            float r14 = r14 * r8
            int r14 = java.lang.Math.round(r14)
            float r14 = (float) r14
            int r15 = r0.getHeight()
            float r15 = (float) r15
            float r15 = r14 / r15
            float r7 = (float) r7
            r16 = r8
            float r8 = r14 - r7
            float r8 = -r8
            r17 = 1073741824(0x40000000, float:2.0)
            float r8 = r8 / r17
            float r10 = (float) r10
            float r6 = r14 - r10
            float r6 = -r6
            float r6 = r6 / r17
            r19 = r7
            r18 = r10
            r7 = 2
            float[] r10 = new float[r7]
            r10 = {x01b8: FILL_ARRAY_DATA , data: [0, -1011613696} // fill-array
            android.animation.ValueAnimator r10 = android.animation.ValueAnimator.ofFloat(r10)
            r20 = r8
            r7 = 120000(0x1d4c0, double:5.9288E-319)
            r10.setDuration(r7)
            android.view.animation.LinearInterpolator r7 = new android.view.animation.LinearInterpolator
            r7.<init>()
            r10.setInterpolator(r7)
            r7 = -1
            r10.setRepeatCount(r7)
            r8 = 2
            float[] r7 = new float[r8]
            r7 = {x01c0: FILL_ARRAY_DATA , data: [0, 1135869952} // fill-array
            android.animation.ValueAnimator r7 = android.animation.ValueAnimator.ofFloat(r7)
            r21 = r9
            r8 = 90000(0x15f90, double:4.4466E-319)
            r7.setDuration(r8)
            android.view.animation.LinearInterpolator r8 = new android.view.animation.LinearInterpolator
            r8.<init>()
            r7.setInterpolator(r8)
            r8 = -1
            r7.setRepeatCount(r8)
            r9 = 2
            float[] r9 = new float[r9]
            r9 = {x01c8: FILL_ARRAY_DATA , data: [0, 1135869952} // fill-array
            android.animation.ValueAnimator r9 = android.animation.ValueAnimator.ofFloat(r9)
            r1 = 70000(0x11170, double:3.45846E-319)
            r9.setDuration(r1)
            android.view.animation.LinearInterpolator r1 = new android.view.animation.LinearInterpolator
            r1.<init>()
            r9.setInterpolator(r1)
            r9.setRepeatCount(r8)
            r10.setCurrentPlayTime(r3)
            java.lang.Object r1 = r10.getAnimatedValue()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            android.graphics.Matrix r2 = new android.graphics.Matrix
            r2.<init>()
            r2.setScale(r15, r15)
            float r14 = r14 / r17
            r2.postRotate(r1, r14, r14)
            r8 = r20
            r2.postTranslate(r8, r6)
            android.graphics.ColorMatrix r1 = new android.graphics.ColorMatrix
            r1.<init>()
            r10 = 1075838976(0x40200000, float:2.5)
            r1.setSaturation(r10)
            android.graphics.ColorMatrixColorFilter r10 = new android.graphics.ColorMatrixColorFilter
            r10.<init>(r1)
            android.graphics.Paint r1 = new android.graphics.Paint
            r20 = r11
            r11 = 7
            r1.<init>(r11)
            r1.setColorFilter(r10)
            r13.drawBitmap(r0, r2, r1)
            r7.setCurrentPlayTime(r3)
            java.lang.Object r2 = r7.getAnimatedValue()
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            android.graphics.Matrix r7 = new android.graphics.Matrix
            r7.<init>()
            r7.setScale(r15, r15)
            r7.postRotate(r2, r14, r14)
            r7.postTranslate(r8, r6)
            r2 = -1082969293(0xffffffffbf733333, float:-0.95)
            float r2 = r2 * r19
            r10 = -1087163597(0xffffffffbf333333, float:-0.7)
            float r10 = r10 * r18
            r7.postTranslate(r2, r10)
            r13.drawBitmap(r0, r7, r1)
            r9.setCurrentPlayTime(r3)
            java.lang.Object r2 = r9.getAnimatedValue()
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            android.graphics.Matrix r3 = new android.graphics.Matrix
            r3.<init>()
            r3.setScale(r15, r15)
            r3.postRotate(r2, r14, r14)
            r3.postTranslate(r8, r6)
            r4 = -1090519040(0xffffffffbf000000, float:-0.5)
            float r7 = r19 * r4
            r4 = 1060320051(0x3f333333, float:0.7)
            float r10 = r18 * r4
            r3.postTranslate(r7, r10)
            float r7 = r19 / r17
            float r10 = r18 / r17
            r3.postRotate(r2, r7, r10)
            r13.drawBitmap(r0, r3, r1)
            android.util.Pair r0 = new android.util.Pair
            r0.<init>(r12, r13)
            java.lang.Object r1 = r0.first
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            java.lang.Object r0 = r0.second
            android.graphics.Canvas r0 = (android.graphics.Canvas) r0
            r2 = 2131099926(0x7f060116, float:1.781222E38)
            int r2 = r5.getColor(r2)
            r3 = 2131099927(0x7f060117, float:1.7812221E38)
            int r3 = r5.getColor(r3)
            int[] r2 = new int[]{r2, r3}
            android.util.Pair r0 = a(r1, r0, r2)
            com.google.android.renderscript.Toolkit r1 = com.google.android.renderscript.Toolkit.f55374a
            java.lang.Object r0 = r0.first
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            java.lang.String r2 = "inputBitmap"
            kotlin.jvm.internal.l.g(r0, r2)
            r2 = 25
            android.graphics.Bitmap r0 = com.google.android.renderscript.Toolkit.a(r1, r0, r2)
            int r1 = r0.getWidth()
            int r2 = r0.getHeight()
            float r1 = (float) r1
            float r3 = r1 / r16
            float r1 = r1 - r3
            float r1 = -r1
            float r1 = r1 / r17
            float r2 = (float) r2
            float r3 = r2 / r16
            float r2 = r2 - r3
            float r2 = -r2
            float r2 = r2 / r17
            android.graphics.Matrix r3 = new android.graphics.Matrix
            r3.<init>()
            r4 = r21
            r3.setScale(r4, r4)
            android.graphics.Matrix r4 = new android.graphics.Matrix
            r4.<init>(r3)
            r4.preTranslate(r1, r2)
            r1 = r23
            r2 = r24
            r3 = r20
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r1, r2, r3)
            android.graphics.Paint r2 = new android.graphics.Paint
            r2.<init>(r11)
            android.graphics.Canvas r3 = new android.graphics.Canvas
            r3.<init>(r1)
            r3.drawBitmap(r0, r4, r2)
            return r1
    }

    public final void c(boolean r1) {
            r0 = this;
            r0.f46052U = r1
            if (r1 == 0) goto L8
            r0.d()
            return
        L8:
            r0.e()
            r0.invalidate()
            return
    }

    public final void d() {
            r1 = this;
            android.animation.ValueAnimator r0 = r1.f46047H
            boolean r0 = r0.isStarted()
            if (r0 == 0) goto L17
            android.animation.ValueAnimator r0 = r1.f46047H
            r0.pause()
            android.animation.ValueAnimator r0 = r1.f46048L
            r0.pause()
            android.animation.ValueAnimator r1 = r1.f46049M
            r1.pause()
        L17:
            return
    }

    public final void e() {
            r1 = this;
            android.animation.ValueAnimator r0 = r1.f46047H
            boolean r0 = r0.isStarted()
            if (r0 == 0) goto L1f
            android.animation.ValueAnimator r0 = r1.f46047H
            boolean r0 = r0.isPaused()
            if (r0 == 0) goto L1f
            android.animation.ValueAnimator r0 = r1.f46047H
            r0.resume()
            android.animation.ValueAnimator r0 = r1.f46048L
            r0.resume()
            android.animation.ValueAnimator r1 = r1.f46049M
            r1.resume()
        L1f:
            return
    }

    @Override // android.view.View
    public final void invalidate() {
            r1 = this;
            boolean r0 = r1.f46053V
            if (r0 == 0) goto Le
            android.animation.ValueAnimator r0 = r1.f46067y
            boolean r0 = r0.isStarted()
            if (r0 == 0) goto Ld
            goto Le
        Ld:
            return
        Le:
            super.invalidate()
            return
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
            r3 = this;
            super.onDetachedFromWindow()
            java.util.HashMap r3 = r3.f46059d
            java.util.Collection r0 = r3.values()
            java.util.Iterator r0 = r0.iterator()
        Ld:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L28
            java.lang.Object r1 = r0.next()
            android.util.Pair r1 = (android.util.Pair) r1
            java.lang.Object r2 = r1.first
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            r2.recycle()
            java.lang.Object r1 = r1.second
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            r1.recycle()
            goto Ld
        L28:
            r3.clear()
            return
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r22) {
            r21 = this;
            r0 = r21
            r1 = r22
            android.graphics.Bitmap r2 = r0.f46057b
            if (r2 == 0) goto L300
            boolean r2 = r2.isRecycled()
            if (r2 != 0) goto L300
            int r2 = r0.getWidth()
            if (r2 == 0) goto L300
            int r2 = r0.getHeight()
            if (r2 != 0) goto L1c
            goto L300
        L1c:
            android.graphics.BitmapShader r2 = r0.f46061f
            android.graphics.Bitmap r3 = com.apple.android.music.player.LyricsBackgroundLayerView.f46046d0
            if (r2 == 0) goto L32
            android.animation.ValueAnimator r2 = r0.f46047H
            boolean r2 = r2.isStarted()
            if (r2 == 0) goto L26f
            android.animation.ValueAnimator r2 = r0.f46047H
            boolean r2 = r2.isPaused()
            if (r2 != 0) goto L26f
        L32:
            long r4 = java.lang.System.currentTimeMillis()
            android.graphics.Bitmap r2 = r0.f46057b
            float r6 = r0.f46056a0
            float r7 = r0.f46054W
            int r8 = r0.getWidth()
            float r8 = (float) r8
            r9 = 1067869798(0x3fa66666, float:1.3)
            float r8 = r8 * r9
            float r8 = r8 / r7
            int r8 = java.lang.Math.round(r8)
            int r10 = r0.getHeight()
            float r10 = (float) r10
            float r10 = r10 * r9
            float r10 = r10 / r7
            int r7 = java.lang.Math.round(r10)
            android.util.Pair r10 = new android.util.Pair
            java.lang.Integer r11 = java.lang.Integer.valueOf(r8)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r7)
            r10.<init>(r11, r12)
            java.util.HashMap r11 = r0.f46059d
            boolean r12 = r11.containsKey(r10)
            if (r12 == 0) goto L79
            java.lang.Object r10 = r11.get(r10)
            android.util.Pair r10 = (android.util.Pair) r10
            java.lang.Object r11 = r10.first
            android.graphics.Bitmap r11 = (android.graphics.Bitmap) r11
            java.lang.Object r10 = r10.second
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10
            goto L8d
        L79:
            android.graphics.Bitmap$Config r12 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r13 = android.graphics.Bitmap.createBitmap(r8, r7, r12)
            android.graphics.Bitmap r12 = android.graphics.Bitmap.createBitmap(r8, r7, r12)
            android.util.Pair r14 = new android.util.Pair
            r14.<init>(r13, r12)
            r11.put(r10, r14)
            r10 = r12
            r11 = r13
        L8d:
            android.graphics.Bitmap r12 = r0.f46060e
            if (r12 == r11) goto L92
            r10 = r11
        L92:
            r0.f46060e = r10
            android.graphics.Canvas r10 = new android.graphics.Canvas
            android.graphics.Bitmap r11 = r0.f46060e
            r10.<init>(r11)
            int r11 = java.lang.Math.max(r8, r7)
            float r11 = (float) r11
            float r11 = r11 * r9
            int r11 = java.lang.Math.round(r11)
            float r11 = (float) r11
            int r12 = r2.getHeight()
            float r12 = (float) r12
            float r12 = r11 / r12
            float r8 = (float) r8
            float r13 = r11 - r8
            float r13 = -r13
            r14 = 1073741824(0x40000000, float:2.0)
            float r13 = r13 / r14
            float r7 = (float) r7
            float r15 = r11 - r7
            float r15 = -r15
            float r15 = r15 / r14
            r16 = r9
            android.animation.ValueAnimator r9 = r0.f46047H
            boolean r9 = r9.isStarted()
            r17 = 0
            if (r9 == 0) goto Ld4
            android.animation.ValueAnimator r9 = r0.f46047H
            java.lang.Object r9 = r9.getAnimatedValue()
            java.lang.Float r9 = (java.lang.Float) r9
            float r9 = r9.floatValue()
        Ld1:
            r18 = r14
            goto Ld7
        Ld4:
            r9 = r17
            goto Ld1
        Ld7:
            android.graphics.Matrix r14 = new android.graphics.Matrix
            r14.<init>()
            r14.setScale(r12, r12)
            float r11 = r11 / r18
            r14.postRotate(r9, r11, r11)
            r14.postTranslate(r13, r15)
            android.graphics.ColorMatrix r9 = new android.graphics.ColorMatrix
            r9.<init>()
            r9.setSaturation(r6)
            android.graphics.ColorMatrixColorFilter r6 = new android.graphics.ColorMatrixColorFilter
            r6.<init>(r9)
            android.graphics.Paint r9 = new android.graphics.Paint
            r19 = r4
            r4 = 7
            r9.<init>(r4)
            r9.setColorFilter(r6)
            r10.drawBitmap(r2, r14, r9)
            android.animation.ValueAnimator r4 = r0.f46048L
            boolean r4 = r4.isStarted()
            if (r4 == 0) goto L117
            android.animation.ValueAnimator r4 = r0.f46048L
            java.lang.Object r4 = r4.getAnimatedValue()
            java.lang.Float r4 = (java.lang.Float) r4
            float r4 = r4.floatValue()
            goto L119
        L117:
            r4 = r17
        L119:
            android.graphics.Matrix r5 = new android.graphics.Matrix
            r5.<init>()
            r5.setScale(r12, r12)
            r5.postRotate(r4, r11, r11)
            r5.postTranslate(r13, r15)
            r4 = -1082969293(0xffffffffbf733333, float:-0.95)
            float r4 = r4 * r8
            r6 = -1087163597(0xffffffffbf333333, float:-0.7)
            float r6 = r6 * r7
            r5.postTranslate(r4, r6)
            r10.drawBitmap(r2, r5, r9)
            android.animation.ValueAnimator r4 = r0.f46049M
            boolean r4 = r4.isStarted()
            if (r4 == 0) goto L149
            android.animation.ValueAnimator r4 = r0.f46049M
            java.lang.Object r4 = r4.getAnimatedValue()
            java.lang.Float r4 = (java.lang.Float) r4
            float r17 = r4.floatValue()
        L149:
            r4 = r17
            android.graphics.Matrix r5 = new android.graphics.Matrix
            r5.<init>()
            r5.setScale(r12, r12)
            r5.postRotate(r4, r11, r11)
            r5.postTranslate(r13, r15)
            r6 = -1090519040(0xffffffffbf000000, float:-0.5)
            float r6 = r6 * r8
            r11 = 1060320051(0x3f333333, float:0.7)
            float r11 = r11 * r7
            r5.postTranslate(r6, r11)
            float r8 = r8 / r18
            float r7 = r7 / r18
            r5.postRotate(r4, r8, r7)
            r10.drawBitmap(r2, r5, r9)
            android.util.Pair r2 = new android.util.Pair
            android.graphics.Bitmap r4 = r0.f46060e
            r2.<init>(r4, r10)
            boolean r4 = r0.f46050Q
            r5 = 0
            if (r4 == 0) goto L1c6
            java.lang.Object r4 = r2.first
            r7 = r4
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            java.lang.Object r2 = r2.second
            r6 = r2
            android.graphics.Canvas r6 = (android.graphics.Canvas) r6
            float[] r2 = r0.f46066x
            int r4 = r7.getWidth()
            int r8 = r7.getHeight()
            r9 = 72
            float[] r10 = new float[r9]
            r9 = r5
        L192:
            r11 = 5
            if (r9 > r11) goto L1b8
            r12 = r5
        L196:
            if (r12 > r11) goto L1b5
            int r13 = r9 * 12
            int r14 = r12 * 2
            int r14 = r14 + r13
            int r13 = r14 + 1
            r15 = r2[r14]
            float r11 = (float) r4
            float r15 = r15 * r11
            r10[r14] = r15
            r11 = r2[r13]
            float r15 = (float) r8
            float r11 = r11 * r15
            r10[r13] = r11
            r11 = r2[r14]
            r11 = r10[r14]
            r11 = r2[r13]
            int r12 = r12 + 1
            r11 = 5
            goto L196
        L1b5:
            int r9 = r9 + 1
            goto L192
        L1b8:
            r11 = 0
            r12 = 0
            r8 = 5
            r9 = 5
            r13 = 0
            r14 = 0
            r6.drawBitmapMesh(r7, r8, r9, r10, r11, r12, r13, r14)
            android.util.Pair r2 = new android.util.Pair
            r2.<init>(r7, r6)
        L1c6:
            android.graphics.Bitmap r4 = r0.f46057b
            if (r4 == r3) goto L202
            java.lang.Object r4 = r2.first
            android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4
            java.lang.Object r2 = r2.second
            android.graphics.Canvas r2 = (android.graphics.Canvas) r2
            android.content.Context r6 = r0.getContext()
            r7 = 2131099926(0x7f060116, float:1.781222E38)
            int r6 = r6.getColor(r7)
            android.content.Context r7 = r0.getContext()
            r8 = 2131099927(0x7f060117, float:1.7812221E38)
            int r7 = r7.getColor(r8)
            int[] r6 = new int[]{r6, r7}
            android.util.Pair r2 = a(r4, r2, r6)
            com.google.android.renderscript.Toolkit r4 = com.google.android.renderscript.Toolkit.f55374a
            java.lang.Object r2 = r2.first
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            java.lang.String r6 = "inputBitmap"
            kotlin.jvm.internal.l.g(r2, r6)
            r6 = 25
            android.graphics.Bitmap r2 = com.google.android.renderscript.Toolkit.a(r4, r2, r6)
            goto L206
        L202:
            java.lang.Object r2 = r2.first
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
        L206:
            int r4 = r2.getWidth()
            int r6 = r2.getHeight()
            float r4 = (float) r4
            float r7 = r4 / r16
            float r4 = r4 - r7
            float r4 = -r4
            float r4 = r4 / r18
            float r6 = (float) r6
            float r7 = r6 / r16
            float r6 = r6 - r7
            float r6 = -r6
            float r6 = r6 / r18
            android.graphics.Matrix r7 = new android.graphics.Matrix
            android.graphics.Matrix r8 = r0.f46065k
            r7.<init>(r8)
            r7.preTranslate(r4, r6)
            android.graphics.BitmapShader r4 = new android.graphics.BitmapShader
            android.graphics.Shader$TileMode r6 = android.graphics.Shader.TileMode.MIRROR
            r4.<init>(r2, r6, r6)
            r4.setLocalMatrix(r7)
            r0.f46061f = r4
            boolean r2 = r0.f46050Q
            if (r2 != 0) goto L268
            android.animation.ValueAnimator r2 = r0.f46047H
            boolean r2 = r2.isStarted()
            if (r2 == 0) goto L268
            android.animation.ValueAnimator r2 = r0.f46047H
            boolean r2 = r2.isPaused()
            if (r2 != 0) goto L268
            long r6 = java.lang.System.currentTimeMillis()
            long r6 = r6 - r19
            r8 = 15
            int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r2 <= 0) goto L259
            int r2 = r0.f46051T
            int r2 = r2 + 1
            r0.f46051T = r2
            goto L25b
        L259:
            r0.f46051T = r5
        L25b:
            int r2 = r0.f46051T
            r4 = 3
            if (r2 <= r4) goto L268
            com.apple.android.music.player.N r2 = new com.apple.android.music.player.N
            r2.<init>(r0)
            r0.post(r2)
        L268:
            android.graphics.Paint r2 = r0.f46062g
            android.graphics.BitmapShader r4 = r0.f46061f
            r2.setShader(r4)
        L26f:
            android.graphics.BitmapShader r2 = r0.f46063h
            if (r2 == 0) goto L27a
            android.graphics.Path r2 = r0.l
            android.graphics.Paint r4 = r0.f46064j
            r1.drawPath(r2, r4)
        L27a:
            android.graphics.Path r2 = r0.l
            android.graphics.Paint r4 = r0.f46062g
            r1.drawPath(r2, r4)
            android.animation.ValueAnimator r1 = r0.f46067y
            boolean r1 = r1.isStarted()
            r4 = 42
            if (r1 == 0) goto L2a7
            android.graphics.Paint r1 = r0.f46062g
            android.animation.ValueAnimator r2 = r0.f46067y
            java.lang.Object r2 = r2.getAnimatedValue()
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            r3 = 1065353216(0x3f800000, float:1.0)
            float r3 = r3 - r2
            r2 = 1132396544(0x437f0000, float:255.0)
            float r3 = r3 * r2
            int r2 = (int) r3
            r1.setAlpha(r2)
            r0.postInvalidateDelayed(r4)
            return
        L2a7:
            android.animation.ValueAnimator r1 = r0.f46047H
            boolean r1 = r1.isStarted()
            if (r1 == 0) goto L2bb
            android.animation.ValueAnimator r1 = r0.f46047H
            boolean r1 = r1.isPaused()
            if (r1 != 0) goto L2ff
            r0.postInvalidateDelayed(r4)
            return
        L2bb:
            android.graphics.Paint r1 = r0.f46064j
            r2 = 255(0xff, float:3.57E-43)
            r1.setAlpha(r2)
            android.graphics.Paint r1 = r0.f46062g
            r1.setAlpha(r2)
            android.graphics.Bitmap r1 = r0.f46058c
            if (r1 == 0) goto L2d2
            r2 = 0
            r0.f46058c = r2
            r0.setArtwork(r1)
            return
        L2d2:
            boolean r1 = r0.f46050Q
            if (r1 != 0) goto L2ff
            boolean r1 = r0.f46052U
            if (r1 != 0) goto L2ff
            android.graphics.Bitmap r1 = r0.f46057b
            if (r1 == r3) goto L2ff
            android.animation.ValueAnimator r1 = r0.f46047H
            r1.end()
            android.animation.ValueAnimator r1 = r0.f46048L
            r1.end()
            android.animation.ValueAnimator r1 = r0.f46049M
            r1.end()
            android.animation.ValueAnimator r1 = r0.f46047H
            r1.start()
            android.animation.ValueAnimator r1 = r0.f46048L
            r1.start()
            android.animation.ValueAnimator r1 = r0.f46049M
            r1.start()
            r0.invalidate()
        L2ff:
            return
        L300:
            android.animation.ValueAnimator r1 = r0.f46067y
            r1.cancel()
            android.animation.ValueAnimator r1 = r0.f46047H
            r1.cancel()
            android.animation.ValueAnimator r1 = r0.f46048L
            r1.cancel()
            android.animation.ValueAnimator r0 = r0.f46049M
            r0.cancel()
            return
    }

    @Override // android.view.View
    public final void onSizeChanged(int r3, int r4, int r5, int r6) {
            r2 = this;
            super.onSizeChanged(r3, r4, r5, r6)
            android.graphics.Path r5 = new android.graphics.Path
            r5.<init>()
            r2.l = r5
            float r6 = r2.f46055a
            r0 = 8
            float[] r0 = new float[r0]
            r1 = 0
            r0[r1] = r6
            r1 = 1
            r0[r1] = r6
            r1 = 2
            r0[r1] = r6
            r1 = 3
            r0[r1] = r6
            r6 = 0
            r1 = 4
            r0[r1] = r6
            r1 = 5
            r0[r1] = r6
            r1 = 6
            r0[r1] = r6
            r1 = 7
            r0[r1] = r6
            android.graphics.RectF r1 = new android.graphics.RectF
            float r3 = (float) r3
            float r4 = (float) r4
            r1.<init>(r6, r6, r3, r4)
            android.graphics.Path$Direction r3 = android.graphics.Path.Direction.CW
            r5.addRoundRect(r1, r0, r3)
            android.graphics.Bitmap r3 = r2.f46058c
            if (r3 == 0) goto L40
            r4 = 0
            r2.f46058c = r4
            r2.setArtwork(r3)
            return
        L40:
            android.graphics.Bitmap r3 = r2.f46057b
            if (r3 == 0) goto L47
            r2.setArtwork(r3)
        L47:
            return
    }

    @Override // android.view.View
    public final void onVisibilityChanged(android.view.View r1, int r2) {
            r0 = this;
            super.onVisibilityChanged(r1, r2)
            if (r2 != 0) goto Lc
            r0.e()
            r0.invalidate()
            return
        Lc:
            r0.d()
            return
    }

    public void setArtwork(android.graphics.Bitmap r3) {
            r2 = this;
            android.animation.ValueAnimator r0 = r2.f46067y
            boolean r0 = r0.isStarted()
            if (r0 == 0) goto L18
            android.graphics.Bitmap r0 = r2.f46058c
            if (r3 == r0) goto L15
            if (r3 == 0) goto L15
            boolean r0 = r3.sameAs(r0)
            if (r0 == 0) goto L15
            goto L2f
        L15:
            r2.f46058c = r3
            return
        L18:
            android.graphics.Bitmap r0 = r2.f46057b
            if (r3 == r0) goto L30
            if (r3 == 0) goto L30
            boolean r0 = r3.sameAs(r0)
            if (r0 == 0) goto L30
            android.animation.ValueAnimator r3 = r2.f46047H
            boolean r3 = r3.isStarted()
            if (r3 != 0) goto L2f
            r2.invalidate()
        L2f:
            return
        L30:
            android.animation.ValueAnimator r0 = r2.f46067y
            r0.cancel()
            android.animation.ValueAnimator r0 = r2.f46047H
            r0.cancel()
            android.animation.ValueAnimator r0 = r2.f46048L
            r0.cancel()
            android.animation.ValueAnimator r0 = r2.f46049M
            r0.cancel()
            r2.f46057b = r3
            r3 = 0
            r2.f46058c = r3
            android.graphics.BitmapShader r0 = r2.f46061f
            r2.f46063h = r0
            android.graphics.Paint r1 = r2.f46064j
            r1.setShader(r0)
            r2.f46061f = r3
            float[] r3 = com.apple.android.music.player.EnumC3971v0.a()
            r2.f46066x = r3
            android.animation.ValueAnimator r3 = r2.f46067y
            r3.start()
            android.graphics.Paint r3 = r2.f46062g
            r0 = 0
            r3.setAlpha(r0)
            r2.f46051T = r0
            r2.f46050Q = r0
            r2.invalidate()
            return
    }

    public void setReducedEffects(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L7
            float r3 = com.apple.android.music.player.LyricsBackgroundLayerView.f46045c0
            r0 = 1080033280(0x40600000, float:3.5)
            goto Lb
        L7:
            float r3 = com.apple.android.music.player.LyricsBackgroundLayerView.f46044b0
            r0 = 1075838976(0x40200000, float:2.5)
        Lb:
            float r1 = r2.f46054W
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L17
            float r1 = r2.f46056a0
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 == 0) goto L3c
        L17:
            r2.d()
            r2.f46054W = r3
            r2.f46056a0 = r0
            android.graphics.Matrix r3 = r2.f46065k
            r3.reset()
            android.graphics.Matrix r3 = r2.f46065k
            float r0 = r2.f46054W
            r3.setScale(r0, r0)
            android.graphics.Bitmap r3 = r2.f46058c
            if (r3 == 0) goto L35
            r0 = 0
            r2.f46058c = r0
            r2.setArtwork(r3)
            return
        L35:
            android.graphics.Bitmap r3 = r2.f46057b
            if (r3 == 0) goto L3c
            r2.setArtwork(r3)
        L3c:
            return
    }

    public void setSkipInvalidate(boolean r1) {
            r0 = this;
            r0.f46053V = r1
            if (r1 != 0) goto L7
            r0.invalidate()
        L7:
            return
    }

    public void setViewLifecycleOwner(androidx.lifecycle.C r4) {
            r3 = this;
            Qj.b0 r0 = p202ja.C5143u0.k()
            r1 = 3
            r2 = 0
            androidx.lifecycle.CoroutineLiveData r0 = androidx.lifecycle.C2916n.b(r0, r2, r1)
            com.apple.android.music.player.LyricsBackgroundLayerView$2 r1 = new com.apple.android.music.player.LyricsBackgroundLayerView$2
            r1.<init>(r3)
            r0.observe(r4, r1)
            return
    }
}
