package p286nh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements p286nh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p286nh.g f66064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p286nh.b f66065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.graphics.Bitmap f66066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final eightbitlab.com.blurview.BlurView f66067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f66068e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final eightbitlab.com.blurview.BlurTarget f66069f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f66070g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f66071h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final nh.d.a f66072j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f66073k;
    public android.graphics.drawable.Drawable l;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p286nh.d f66074a;

        public a(p286nh.d r1) {
                r0 = this;
                r0.<init>()
                r0.f66074a = r1
                return
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
                r0 = this;
                nh.d r0 = r0.f66074a
                r0.g()
                r0 = 1
                return r0
        }
    }

    public d(eightbitlab.com.blurview.BlurView r3, eightbitlab.com.blurview.BlurTarget r4, int r5, p286nh.g r6) {
            r2 = this;
            r2.<init>()
            r0 = 2
            int[] r1 = new int[r0]
            r2.f66070g = r1
            int[] r0 = new int[r0]
            r2.f66071h = r0
            nh.d$a r0 = new nh.d$a
            r0.<init>(r2)
            r2.f66072j = r0
            r2.f66069f = r4
            r2.f66067d = r3
            r2.f66068e = r5
            r2.f66064a = r6
            int r4 = r3.getMeasuredWidth()
            int r3 = r3.getMeasuredHeight()
            r2.a(r4, r3)
            return
    }

    public final void a(int r7, int r8) {
            r6 = this;
            r0 = 1
            r6.b(r0)
            float r8 = (float) r8
            r1 = 1082130432(0x40800000, float:4.0)
            float r2 = r8 / r1
            double r2 = (double) r2
            double r2 = java.lang.Math.ceil(r2)
            int r2 = (int) r2
            eightbitlab.com.blurview.BlurView r3 = r6.f66067d
            if (r2 == 0) goto L55
            float r7 = (float) r7
            float r1 = r7 / r1
            double r1 = (double) r1
            double r4 = java.lang.Math.ceil(r1)
            int r4 = (int) r4
            if (r4 != 0) goto L1f
            goto L55
        L1f:
            r4 = 0
            r3.setWillNotDraw(r4)
            double r1 = java.lang.Math.ceil(r1)
            int r1 = (int) r1
            int r2 = r1 % 64
            if (r2 != 0) goto L2d
            goto L30
        L2d:
            int r1 = r1 - r2
            int r1 = r1 + 64
        L30:
            float r2 = (float) r1
            float r7 = r7 / r2
            float r8 = r8 / r7
            double r7 = (double) r8
            double r7 = java.lang.Math.ceil(r7)
            int r7 = (int) r7
            nh.g r8 = r6.f66064a
            r8.getClass()
            android.graphics.Bitmap$Config r8 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r7 = android.graphics.Bitmap.createBitmap(r1, r7, r8)
            r6.f66066c = r7
            nh.b r7 = new nh.b
            android.graphics.Bitmap r8 = r6.f66066c
            r7.<init>(r8)
            r6.f66065b = r7
            r6.f66073k = r0
            r6.g()
            return
        L55:
            r3.setWillNotDraw(r0)
            return
    }

    @Override // p286nh.a
    public final p286nh.a b(boolean r5) {
            r4 = this;
            eightbitlab.com.blurview.BlurTarget r0 = r4.f66069f
            android.view.ViewTreeObserver r1 = r0.getViewTreeObserver()
            nh.d$a r2 = r4.f66072j
            r1.removeOnPreDrawListener(r2)
            eightbitlab.com.blurview.BlurView r1 = r4.f66067d
            android.view.ViewTreeObserver r3 = r1.getViewTreeObserver()
            r3.removeOnPreDrawListener(r2)
            if (r5 == 0) goto L2e
            android.view.ViewTreeObserver r5 = r0.getViewTreeObserver()
            r5.addOnPreDrawListener(r2)
            android.view.WindowId r5 = r0.getWindowId()
            android.view.WindowId r0 = r1.getWindowId()
            if (r5 == r0) goto L2e
            android.view.ViewTreeObserver r5 = r1.getViewTreeObserver()
            r5.addOnPreDrawListener(r2)
        L2e:
            return r4
    }

    @Override // p286nh.a
    public final p286nh.a c() {
            r0 = this;
            return r0
    }

    @Override // p286nh.a
    public final p286nh.a d(android.graphics.drawable.Drawable r1) {
            r0 = this;
            r0.l = r1
            return r0
    }

    @Override // p286nh.a
    public final void destroy() {
            r3 = this;
            r0 = 0
            r3.b(r0)
            nh.g r1 = r3.f66064a
            android.renderscript.ScriptIntrinsicBlur r2 = r1.f66091c
            r2.destroy()
            android.renderscript.RenderScript r2 = r1.f66090b
            r2.destroy()
            android.renderscript.Allocation r1 = r1.f66092d
            if (r1 == 0) goto L17
            r1.destroy()
        L17:
            r3.f66073k = r0
            return
    }

    @Override // p286nh.a
    public final void e() {
            r2 = this;
            eightbitlab.com.blurview.BlurView r0 = r2.f66067d
            int r1 = r0.getMeasuredWidth()
            int r0 = r0.getMeasuredHeight()
            r2.a(r1, r0)
            return
    }

    @Override // p286nh.a
    public final boolean f(android.graphics.Canvas r8) {
            r7 = this;
            boolean r0 = r7.f66073k
            r1 = 1
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r8 instanceof p286nh.b
            if (r0 == 0) goto Lc
            r7 = 0
            return r7
        Lc:
            eightbitlab.com.blurview.BlurView r0 = r7.f66067d
            int r2 = r0.getHeight()
            float r2 = (float) r2
            android.graphics.Bitmap r3 = r7.f66066c
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r2 = r2 / r3
            int r3 = r0.getWidth()
            float r3 = (float) r3
            android.graphics.Bitmap r4 = r7.f66066c
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r3 = r3 / r4
            r8.save()
            int r4 = r0.getWidth()
            float r4 = (float) r4
            int r5 = r0.getHeight()
            float r5 = (float) r5
            r6 = 0
            r8.clipRect(r6, r6, r4, r5)
            r8.save()
            r8.scale(r3, r2)
            android.graphics.Bitmap r2 = r7.f66066c
            nh.g r3 = r7.f66064a
            android.graphics.Paint r3 = r3.f66089a
            r8.drawBitmap(r2, r6, r6, r3)
            r8.restore()
            android.content.Context r2 = r0.getContext()
            int r3 = r0.getWidth()
            int r0 = r0.getHeight()
            p286nh.c.a(r8, r2, r3, r0)
            int r7 = r7.f66068e
            if (r7 == 0) goto L61
            r8.drawColor(r7)
        L61:
            r8.restore()
            return r1
    }

    public final void g() {
            r6 = this;
            boolean r0 = r6.f66073k
            if (r0 != 0) goto L5
            goto L7a
        L5:
            android.graphics.drawable.Drawable r0 = r6.l
            r1 = 0
            if (r0 != 0) goto L10
            android.graphics.Bitmap r0 = r6.f66066c
            r0.eraseColor(r1)
            goto L15
        L10:
            nh.b r2 = r6.f66065b
            r0.draw(r2)
        L15:
            nh.b r0 = r6.f66065b
            r0.save()
            int[] r0 = r6.f66070g
            eightbitlab.com.blurview.BlurTarget r2 = r6.f66069f
            r2.getLocationOnScreen(r0)
            eightbitlab.com.blurview.BlurView r3 = r6.f66067d
            int[] r4 = r6.f66071h
            r3.getLocationOnScreen(r4)
            r5 = r4[r1]
            r1 = r0[r1]
            int r5 = r5 - r1
            r1 = 1
            r4 = r4[r1]
            r0 = r0[r1]
            int r4 = r4 - r0
            int r0 = r3.getHeight()
            float r0 = (float) r0
            android.graphics.Bitmap r1 = r6.f66066c
            int r1 = r1.getHeight()
            float r1 = (float) r1
            float r0 = r0 / r1
            int r1 = r3.getWidth()
            float r1 = (float) r1
            android.graphics.Bitmap r3 = r6.f66066c
            int r3 = r3.getWidth()
            float r3 = (float) r3
            float r1 = r1 / r3
            int r3 = -r5
            float r3 = (float) r3
            float r3 = r3 / r1
            int r4 = -r4
            float r4 = (float) r4
            float r4 = r4 / r0
            nh.b r5 = r6.f66065b
            r5.translate(r3, r4)
            nh.b r3 = r6.f66065b
            r4 = 1065353216(0x3f800000, float:1.0)
            float r1 = r4 / r1
            float r4 = r4 / r0
            r3.scale(r1, r4)
            nh.b r0 = r6.f66065b     // Catch: java.lang.Exception -> L67
            r2.draw(r0)     // Catch: java.lang.Exception -> L67
        L67:
            nh.b r0 = r6.f66065b
            r0.restore()
            android.graphics.Bitmap r0 = r6.f66066c
            nh.g r1 = r6.f66064a
            r2 = 1098907648(0x41800000, float:16.0)
            r1.a(r0, r2)
            r6.f66066c = r0
            r1.getClass()
        L7a:
            return
    }
}
