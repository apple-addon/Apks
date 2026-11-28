package p286nh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements p286nh.a {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final p286nh.e f66076H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f66077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f66078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final eightbitlab.com.blurview.BlurView f66079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final eightbitlab.com.blurview.BlurTarget f66080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.graphics.RenderNode f66081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f66082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f66083g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.graphics.drawable.Drawable f66084h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f66085j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f66086k;
    public final boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public android.graphics.Bitmap f66087x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p286nh.g f66088y;

    public f(eightbitlab.com.blurview.BlurView r3, eightbitlab.com.blurview.BlurTarget r4, int r5) {
            r2 = this;
            r2.<init>()
            r0 = 2
            int[] r1 = new int[r0]
            r2.f66077a = r1
            int[] r0 = new int[r0]
            r2.f66078b = r0
            android.graphics.RenderNode r0 = new android.graphics.RenderNode
            java.lang.String r1 = "BlurView node"
            r0.<init>(r1)
            r2.f66081e = r0
            r0 = 1065353216(0x3f800000, float:1.0)
            r2.f66086k = r0
            r0 = 1
            r2.l = r0
            nh.e r1 = new nh.e
            r1.<init>(r2)
            r2.f66076H = r1
            r2.f66079c = r3
            r2.f66085j = r5
            r2.f66080d = r4
            r4 = 1082130432(0x40800000, float:4.0)
            r2.f66082f = r4
            r2.f66083g = r0
            r2 = 0
            r3.setWillNotDraw(r2)
            android.view.ViewTreeObserver r2 = r3.getViewTreeObserver()
            r2.addOnPreDrawListener(r1)
            return
    }

    public final void a() {
            r2 = this;
            float r0 = r2.f66086k
            float r1 = r2.f66082f
            float r0 = r0 * r1
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.CLAMP
            android.graphics.RenderEffect r0 = J3.S.a(r0, r0)
            android.graphics.RenderNode r2 = r2.f66081e
            Y0.l.a(r2, r0)
            return
    }

    @Override // p286nh.a
    public final p286nh.a b(boolean r4) {
            r3 = this;
            eightbitlab.com.blurview.BlurView r0 = r3.f66079c
            android.view.ViewTreeObserver r1 = r0.getViewTreeObserver()
            nh.e r2 = r3.f66076H
            r1.removeOnPreDrawListener(r2)
            if (r4 == 0) goto L14
            android.view.ViewTreeObserver r4 = r0.getViewTreeObserver()
            r4.addOnPreDrawListener(r2)
        L14:
            return r3
    }

    @Override // p286nh.a
    public final p286nh.a c() {
            r1 = this;
            r0 = 1098907648(0x41800000, float:16.0)
            r1.f66086k = r0
            r1.a()
            return r1
    }

    @Override // p286nh.a
    public final p286nh.a d(android.graphics.drawable.Drawable r1) {
            r0 = this;
            r0.f66084h = r1
            return r0
    }

    @Override // p286nh.a
    public final void destroy() {
            r2 = this;
            android.graphics.RenderNode r0 = r2.f66081e
            r0.discardDisplayList()
            nh.g r0 = r2.f66088y
            if (r0 == 0) goto L1d
            android.renderscript.ScriptIntrinsicBlur r1 = r0.f66091c
            r1.destroy()
            android.renderscript.RenderScript r1 = r0.f66090b
            r1.destroy()
            android.renderscript.Allocation r0 = r0.f66092d
            if (r0 == 0) goto L1a
            r0.destroy()
        L1a:
            r0 = 0
            r2.f66088y = r0
        L1d:
            return
    }

    @Override // p286nh.a
    public final void e() {
            r0 = this;
            return
    }

    @Override // p286nh.a
    public final boolean f(android.graphics.Canvas r15) {
            r14 = this;
            boolean r0 = r14.l
            r1 = 1
            if (r0 != 0) goto L7
            goto L128
        L7:
            int[] r0 = r14.f66077a
            eightbitlab.com.blurview.BlurTarget r2 = r14.f66080d
            r2.getLocationOnScreen(r0)
            int[] r3 = r14.f66078b
            eightbitlab.com.blurview.BlurView r4 = r14.f66079c
            r4.getLocationOnScreen(r3)
            boolean r5 = r15.isHardwareAccelerated()
            int r6 = r14.f66085j
            r7 = 0
            boolean r8 = r14.f66083g
            r9 = 0
            if (r5 == 0) goto L74
            int r0 = r2.getWidth()
            int r3 = r2.getHeight()
            android.graphics.RenderNode r5 = r14.f66081e
            r5.setPosition(r7, r7, r0, r3)
            r14.g()
            android.graphics.RecordingCanvas r0 = r5.beginRecording()
            android.graphics.drawable.Drawable r3 = r14.f66084h
            if (r3 == 0) goto L3c
            r3.draw(r0)
        L3c:
            android.graphics.RenderNode r2 = r2.f57345a
            r0.drawRenderNode(r2)
            r14.a()
            r5.endRecording()
            r15.save()
            int r14 = r4.getWidth()
            float r14 = (float) r14
            int r0 = r4.getHeight()
            float r0 = (float) r0
            r15.clipRect(r9, r9, r14, r0)
            r15.drawRenderNode(r5)
            if (r8 == 0) goto L6b
            android.content.Context r14 = r4.getContext()
            int r0 = r4.getWidth()
            int r2 = r4.getHeight()
            p286nh.c.a(r15, r14, r0, r2)
        L6b:
            if (r6 == 0) goto L70
            r15.drawColor(r6)
        L70:
            r15.restore()
            return r1
        L74:
            int r5 = r4.getWidth()
            int r10 = r4.getHeight()
            float r5 = (float) r5
            float r11 = r14.f66082f
            float r11 = r5 / r11
            double r11 = (double) r11
            double r11 = java.lang.Math.ceil(r11)
            int r11 = (int) r11
            int r12 = r11 % 64
            if (r12 != 0) goto L8c
            goto L8f
        L8c:
            int r11 = r11 - r12
            int r11 = r11 + 64
        L8f:
            float r12 = (float) r11
            float r5 = r5 / r12
            float r10 = (float) r10
            float r12 = r10 / r5
            double r12 = (double) r12
            double r12 = java.lang.Math.ceil(r12)
            int r12 = (int) r12
            android.graphics.Bitmap r13 = r14.f66087x
            if (r13 == 0) goto Lac
            int r13 = r13.getWidth()
            if (r13 != r11) goto Lac
            android.graphics.Bitmap r13 = r14.f66087x
            int r13 = r13.getHeight()
            if (r13 == r12) goto Lb4
        Lac:
            android.graphics.Bitmap$Config r13 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r11 = android.graphics.Bitmap.createBitmap(r11, r12, r13)
            r14.f66087x = r11
        Lb4:
            android.graphics.Canvas r11 = new android.graphics.Canvas
            android.graphics.Bitmap r13 = r14.f66087x
            r11.<init>(r13)
            r11.save()
            float r12 = (float) r12
            float r10 = r10 / r12
            r12 = r3[r7]
            r7 = r0[r7]
            int r12 = r12 - r7
            int r7 = -r12
            float r7 = (float) r7
            float r7 = r7 / r5
            r3 = r3[r1]
            r0 = r0[r1]
            int r3 = r3 - r0
            int r0 = -r3
            float r0 = (float) r0
            float r0 = r0 / r10
            r11.translate(r7, r0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r3 = r0 / r5
            float r0 = r0 / r10
            r11.scale(r3, r0)
            android.graphics.drawable.Drawable r0 = r14.f66084h
            if (r0 == 0) goto Le2
            r0.draw(r15)
        Le2:
            r2.draw(r11)     // Catch: java.lang.Exception -> Le5
        Le5:
            r11.restore()
            nh.g r0 = r14.f66088y
            if (r0 != 0) goto Lf7
            nh.g r0 = new nh.g
            android.content.Context r2 = r4.getContext()
            r0.<init>(r2)
            r14.f66088y = r0
        Lf7:
            nh.g r0 = r14.f66088y
            android.graphics.Bitmap r2 = r14.f66087x
            float r3 = r14.f66086k
            r0.a(r2, r3)
            r15.save()
            r15.scale(r5, r10)
            nh.g r0 = r14.f66088y
            android.graphics.Bitmap r14 = r14.f66087x
            android.graphics.Paint r0 = r0.f66089a
            r15.drawBitmap(r14, r9, r9, r0)
            r15.restore()
            if (r8 == 0) goto L123
            android.content.Context r14 = r4.getContext()
            int r0 = r4.getWidth()
            int r2 = r4.getHeight()
            p286nh.c.a(r15, r14, r0, r2)
        L123:
            if (r6 == 0) goto L128
            r15.drawColor(r6)
        L128:
            return r1
    }

    public final void g() {
            r6 = this;
            int[] r0 = r6.f66078b
            r1 = 0
            r2 = r0[r1]
            int[] r3 = r6.f66077a
            r1 = r3[r1]
            int r2 = r2 - r1
            int r1 = -r2
            float r1 = (float) r1
            r2 = 1
            r0 = r0[r2]
            r2 = r3[r2]
            int r0 = r0 - r2
            int r0 = -r0
            float r0 = (float) r0
            eightbitlab.com.blurview.BlurView r2 = r6.f66079c
            int r3 = r2.getWidth()
            float r3 = (float) r3
            r4 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r4
            float r3 = r3 - r1
            android.graphics.RenderNode r5 = r6.f66081e
            r5.setPivotX(r3)
            int r2 = r2.getHeight()
            float r2 = (float) r2
            float r2 = r2 / r4
            float r2 = r2 - r0
            r5.setPivotY(r2)
            r5.setTranslationX(r1)
            r5.setTranslationY(r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 != r1) goto L3d
            r6.a()
        L3d:
            return
    }
}
