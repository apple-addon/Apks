package E;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends android.graphics.drawable.Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.graphics.Paint f2997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.graphics.RectF f2998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.graphics.Rect f2999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3002g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.content.res.ColorStateList f3003h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public android.graphics.PorterDuffColorFilter f3004i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.content.res.ColorStateList f3005j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.graphics.PorterDuff.Mode f3006k;

    public c(android.content.res.ColorStateList r3, float r4) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f3001f = r0
            r1 = 1
            r2.f3002g = r1
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_IN
            r2.f3006k = r1
            r2.f2996a = r4
            android.graphics.Paint r4 = new android.graphics.Paint
            r1 = 5
            r4.<init>(r1)
            r2.f2997b = r4
            if (r3 != 0) goto L1d
            android.content.res.ColorStateList r3 = android.content.res.ColorStateList.valueOf(r0)
        L1d:
            r2.f3003h = r3
            int[] r0 = r2.getState()
            android.content.res.ColorStateList r1 = r2.f3003h
            int r1 = r1.getDefaultColor()
            int r3 = r3.getColorForState(r0, r1)
            r4.setColor(r3)
            android.graphics.RectF r3 = new android.graphics.RectF
            r3.<init>()
            r2.f2998c = r3
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            r2.f2999d = r3
            return
    }

    public final android.graphics.PorterDuffColorFilter a(android.content.res.ColorStateList r2, android.graphics.PorterDuff.Mode r3) {
            r1 = this;
            if (r2 == 0) goto L14
            if (r3 != 0) goto L5
            goto L14
        L5:
            int[] r1 = r1.getState()
            r0 = 0
            int r1 = r2.getColorForState(r1, r0)
            android.graphics.PorterDuffColorFilter r2 = new android.graphics.PorterDuffColorFilter
            r2.<init>(r1, r3)
            return r2
        L14:
            r1 = 0
            return r1
    }

    public final void b(android.graphics.Rect r6) {
            r5 = this;
            if (r6 != 0) goto L6
            android.graphics.Rect r6 = r5.getBounds()
        L6:
            android.graphics.RectF r0 = r5.f2998c
            int r1 = r6.left
            float r1 = (float) r1
            int r2 = r6.top
            float r2 = (float) r2
            int r3 = r6.right
            float r3 = (float) r3
            int r4 = r6.bottom
            float r4 = (float) r4
            r0.set(r1, r2, r3, r4)
            android.graphics.Rect r1 = r5.f2999d
            r1.set(r6)
            boolean r6 = r5.f3001f
            if (r6 == 0) goto L46
            float r6 = r5.f3000e
            float r2 = r5.f2996a
            boolean r3 = r5.f3002g
            float r6 = E.d.b(r6, r2, r3)
            float r2 = r5.f3000e
            float r3 = r5.f2996a
            boolean r5 = r5.f3002g
            float r5 = E.d.a(r2, r3, r5)
            double r2 = (double) r5
            double r2 = java.lang.Math.ceil(r2)
            int r5 = (int) r2
            double r2 = (double) r6
            double r2 = java.lang.Math.ceil(r2)
            int r6 = (int) r2
            r1.inset(r5, r6)
            r0.set(r1)
        L46:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r4) {
            r3 = this;
            android.graphics.Paint r0 = r3.f2997b
            android.graphics.PorterDuffColorFilter r1 = r3.f3004i
            if (r1 == 0) goto L13
            android.graphics.ColorFilter r1 = r0.getColorFilter()
            if (r1 != 0) goto L13
            android.graphics.PorterDuffColorFilter r1 = r3.f3004i
            r0.setColorFilter(r1)
            r1 = 1
            goto L14
        L13:
            r1 = 0
        L14:
            android.graphics.RectF r2 = r3.f2998c
            float r3 = r3.f2996a
            r4.drawRoundRect(r2, r3, r3, r0)
            if (r1 == 0) goto L21
            r3 = 0
            r0.setColorFilter(r3)
        L21:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
            r0 = this;
            r0 = -3
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(android.graphics.Outline r2) {
            r1 = this;
            android.graphics.Rect r0 = r1.f2999d
            float r1 = r1.f2996a
            r2.setRoundRect(r0, r1)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f3005j
            if (r0 == 0) goto La
            boolean r0 = r0.isStateful()
            if (r0 != 0) goto L1a
        La:
            android.content.res.ColorStateList r0 = r1.f3003h
            if (r0 == 0) goto L14
            boolean r0 = r0.isStateful()
            if (r0 != 0) goto L1a
        L14:
            boolean r1 = super.isStateful()
            if (r1 == 0) goto L1c
        L1a:
            r1 = 1
            return r1
        L1c:
            r1 = 0
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(android.graphics.Rect r1) {
            r0 = this;
            super.onBoundsChange(r1)
            r0.b(r1)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] r4) {
            r3 = this;
            android.content.res.ColorStateList r0 = r3.f3003h
            int r1 = r0.getDefaultColor()
            int r4 = r0.getColorForState(r4, r1)
            android.graphics.Paint r0 = r3.f2997b
            int r1 = r0.getColor()
            r2 = 1
            if (r4 == r1) goto L15
            r1 = r2
            goto L16
        L15:
            r1 = 0
        L16:
            if (r1 == 0) goto L1b
            r0.setColor(r4)
        L1b:
            android.content.res.ColorStateList r4 = r3.f3005j
            if (r4 == 0) goto L2a
            android.graphics.PorterDuff$Mode r0 = r3.f3006k
            if (r0 == 0) goto L2a
            android.graphics.PorterDuffColorFilter r4 = r3.a(r4, r0)
            r3.f3004i = r4
            return r2
        L2a:
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r1) {
            r0 = this;
            android.graphics.Paint r0 = r0.f2997b
            r0.setAlpha(r1)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(android.graphics.ColorFilter r1) {
            r0 = this;
            android.graphics.Paint r0 = r0.f2997b
            r0.setColorFilter(r1)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(android.content.res.ColorStateList r2) {
            r1 = this;
            r1.f3005j = r2
            android.graphics.PorterDuff$Mode r0 = r1.f3006k
            android.graphics.PorterDuffColorFilter r2 = r1.a(r2, r0)
            r1.f3004i = r2
            r1.invalidateSelf()
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(android.graphics.PorterDuff.Mode r2) {
            r1 = this;
            r1.f3006k = r2
            android.content.res.ColorStateList r0 = r1.f3005j
            android.graphics.PorterDuffColorFilter r2 = r1.a(r0, r2)
            r1.f3004i = r2
            r1.invalidateSelf()
            return
    }
}
