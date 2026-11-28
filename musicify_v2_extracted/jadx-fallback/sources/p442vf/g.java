package p442vf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g extends android.graphics.drawable.Drawable implements android.graphics.drawable.Animatable {
    public static final vf.g.a l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f77695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p442vf.c f77696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p442vf.a f77697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.animation.ObjectAnimator f77698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.animation.ObjectAnimator f77699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.util.ArrayList f77700f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f77701g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f77702h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final android.graphics.Paint f77703j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f77704k;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.util.Property<p442vf.g, java.lang.Float> {
        @Override // android.util.Property
        public final java.lang.Float get(p442vf.g r1) {
                r0 = this;
                vf.g r1 = (p442vf.g) r1
                float r0 = r1.b()
                java.lang.Float r0 = java.lang.Float.valueOf(r0)
                return r0
        }

        @Override // android.util.Property
        public final void set(p442vf.g r1, java.lang.Float r2) {
                r0 = this;
                vf.g r1 = (p442vf.g) r1
                java.lang.Float r2 = (java.lang.Float) r2
                float r0 = r2.floatValue()
                float r2 = r1.f77702h
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 == 0) goto L13
                r1.f77702h = r0
                r1.invalidateSelf()
            L13:
                return
        }
    }

    static {
            vf.g$a r0 = new vf.g$a
            java.lang.Class<java.lang.Float> r1 = java.lang.Float.class
            java.lang.String r2 = "growFraction"
            r0.<init>(r1, r2)
            p442vf.g.l = r0
            return
    }

    public g(android.content.Context r2, p442vf.c r3) {
            r1 = this;
            r1.<init>()
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r1.f77703j = r0
            r1.f77695a = r2
            r1.f77696b = r3
            vf.a r2 = new vf.a
            r2.<init>()
            r1.f77697c = r2
            r2 = 255(0xff, float:3.57E-43)
            r1.setAlpha(r2)
            return
    }

    public static /* synthetic */ void a(p442vf.g r1) {
            r0 = 0
            super.setVisible(r0, r0)
            return
    }

    public final float b() {
            r2 = this;
            vf.c r0 = r2.f77696b
            int r1 = r0.f77684e
            if (r1 == 0) goto L7
            goto Lb
        L7:
            int r0 = r0.f77685f
            if (r0 == 0) goto Le
        Lb:
            float r2 = r2.f77702h
            return r2
        Le:
            r2 = 1065353216(0x3f800000, float:1.0)
            return r2
    }

    public final boolean c(boolean r4, boolean r5, boolean r6) {
            r3 = this;
            vf.a r0 = r3.f77697c
            android.content.Context r1 = r3.f77695a
            android.content.ContentResolver r1 = r1.getContentResolver()
            r0.getClass()
            java.lang.String r0 = "animator_duration_scale"
            r2 = 1065353216(0x3f800000, float:1.0)
            float r0 = android.provider.Settings.Global.getFloat(r1, r0, r2)
            if (r6 == 0) goto L1c
            r6 = 0
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 <= 0) goto L1c
            r6 = 1
            goto L1d
        L1c:
            r6 = 0
        L1d:
            boolean r3 = r3.d(r4, r5, r6)
            return r3
    }

    public boolean d(boolean r9, boolean r10, boolean r11) {
            r8 = this;
            r0 = 2
            r1 = 1
            r2 = 0
            android.animation.ObjectAnimator r3 = r8.f77698d
            vf.g$a r4 = p442vf.g.l
            r5 = 500(0x1f4, double:2.47E-321)
            if (r3 != 0) goto L3d
            float[] r3 = new float[r0]
            r3 = {x0100: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofFloat(r8, r4, r3)
            r8.f77698d = r3
            r3.setDuration(r5)
            android.animation.ObjectAnimator r3 = r8.f77698d
            o3.b r7 = Xe.b.f26356b
            r3.setInterpolator(r7)
            android.animation.ObjectAnimator r3 = r8.f77698d
            if (r3 == 0) goto L33
            boolean r7 = r3.isRunning()
            if (r7 != 0) goto L2b
            goto L33
        L2b:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Cannot set showAnimator while the current showAnimator is running."
            r8.<init>(r9)
            throw r8
        L33:
            r8.f77698d = r3
            vf.e r7 = new vf.e
            r7.<init>(r8)
            r3.addListener(r7)
        L3d:
            android.animation.ObjectAnimator r3 = r8.f77699e
            if (r3 != 0) goto L73
            float[] r0 = new float[r0]
            r0 = {x0108: FILL_ARRAY_DATA , data: [1065353216, 0} // fill-array
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r8, r4, r0)
            r8.f77699e = r0
            r0.setDuration(r5)
            android.animation.ObjectAnimator r0 = r8.f77699e
            o3.b r3 = Xe.b.f26356b
            r0.setInterpolator(r3)
            android.animation.ObjectAnimator r0 = r8.f77699e
            if (r0 == 0) goto L69
            boolean r3 = r0.isRunning()
            if (r3 != 0) goto L61
            goto L69
        L61:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Cannot set hideAnimator while the current hideAnimator is running."
            r8.<init>(r9)
            throw r8
        L69:
            r8.f77699e = r0
            vf.f r3 = new vf.f
            r3.<init>(r8)
            r0.addListener(r3)
        L73:
            boolean r0 = r8.isVisible()
            if (r0 != 0) goto L7c
            if (r9 != 0) goto L7c
            goto Lc5
        L7c:
            if (r9 == 0) goto L81
            android.animation.ObjectAnimator r0 = r8.f77698d
            goto L83
        L81:
            android.animation.ObjectAnimator r0 = r8.f77699e
        L83:
            if (r9 == 0) goto L88
            android.animation.ObjectAnimator r3 = r8.f77699e
            goto L8a
        L88:
            android.animation.ObjectAnimator r3 = r8.f77698d
        L8a:
            if (r11 != 0) goto Lbf
            boolean r10 = r3.isRunning()
            if (r10 == 0) goto La1
            android.animation.ValueAnimator[] r10 = new android.animation.ValueAnimator[r1]
            r10[r2] = r3
            boolean r11 = r8.f77701g
            r8.f77701g = r1
            r10 = r10[r2]
            r10.cancel()
            r8.f77701g = r11
        La1:
            boolean r10 = r0.isRunning()
            if (r10 == 0) goto Lab
            r0.end()
            goto Lba
        Lab:
            android.animation.ValueAnimator[] r10 = new android.animation.ValueAnimator[r1]
            r10[r2] = r0
            boolean r11 = r8.f77701g
            r8.f77701g = r1
            r10 = r10[r2]
            r10.end()
            r8.f77701g = r11
        Lba:
            boolean r8 = super.setVisible(r9, r2)
            return r8
        Lbf:
            boolean r11 = r0.isRunning()
            if (r11 == 0) goto Lc6
        Lc5:
            return r2
        Lc6:
            if (r9 == 0) goto Ld1
            boolean r11 = super.setVisible(r9, r2)
            if (r11 == 0) goto Lcf
            goto Ld1
        Lcf:
            r11 = r2
            goto Ld2
        Ld1:
            r11 = r1
        Ld2:
            vf.c r3 = r8.f77696b
            if (r9 == 0) goto Ldb
            int r9 = r3.f77684e
            if (r9 == 0) goto Lf0
            goto Ldf
        Ldb:
            int r9 = r3.f77685f
            if (r9 == 0) goto Lf0
        Ldf:
            if (r10 != 0) goto Lec
            boolean r8 = r0.isPaused()
            if (r8 != 0) goto Le8
            goto Lec
        Le8:
            r0.resume()
            return r11
        Lec:
            r0.start()
            return r11
        Lf0:
            android.animation.ValueAnimator[] r9 = new android.animation.ValueAnimator[r1]
            r9[r2] = r0
            boolean r10 = r8.f77701g
            r8.f77701g = r1
            r9 = r9[r2]
            r9.end()
            r8.f77701g = r10
            return r11
    }

    public final void e(vf.b.d r2) {
            r1 = this;
            java.util.ArrayList r0 = r1.f77700f
            if (r0 == 0) goto L1a
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L1a
            java.util.ArrayList r0 = r1.f77700f
            r0.remove(r2)
            java.util.ArrayList r2 = r1.f77700f
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L1a
            r2 = 0
            r1.f77700f = r2
        L1a:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
            r0 = this;
            int r0 = r0.f77704k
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
            r1 = this;
            android.animation.ObjectAnimator r0 = r1.f77698d
            if (r0 == 0) goto La
            boolean r0 = r0.isRunning()
            if (r0 != 0) goto L15
        La:
            android.animation.ObjectAnimator r1 = r1.f77699e
            if (r1 == 0) goto L17
            boolean r1 = r1.isRunning()
            if (r1 != 0) goto L15
            goto L17
        L15:
            r1 = 1
            return r1
        L17:
            r1 = 0
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r1) {
            r0 = this;
            r0.f77704k = r1
            r0.invalidateSelf()
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(android.graphics.ColorFilter r2) {
            r1 = this;
            android.graphics.Paint r0 = r1.f77703j
            r0.setColorFilter(r2)
            r1.invalidateSelf()
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean r2, boolean r3) {
            r1 = this;
            r0 = 1
            boolean r1 = r1.c(r2, r3, r0)
            return r1
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
            r2 = this;
            r0 = 1
            r1 = 0
            r2.d(r0, r0, r1)
            return
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.d(r0, r1, r0)
            return
    }
}
