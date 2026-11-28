package p428v0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lv0/f;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "pressed", "", "setRippleState", "(Z)V", "material-ripple"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f extends android.view.View {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f77109f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f77110g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p428v0.l f77111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Boolean f77112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Long f77113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public R1.a f77114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Sa.C2145t f77115e;

    static {
            r0 = 16842919(0x10100a7, float:2.3694026E-38)
            r1 = 16842910(0x101009e, float:2.3694E-38)
            int[] r0 = new int[]{r0, r1}
            p428v0.f.f77109f = r0
            r0 = 0
            int[] r0 = new int[r0]
            p428v0.f.f77110g = r0
            return
    }

    public f(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ void a(p428v0.f r0) {
            setRippleState$lambda$1(r0)
            return
    }

    private final void setRippleState(boolean r7) {
            r6 = this;
            long r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
            R1.a r2 = r6.f77114d
            if (r2 == 0) goto Le
            r6.removeCallbacks(r2)
            r2.run()
        Le:
            java.lang.Long r2 = r6.f77113c
            if (r2 == 0) goto L17
            long r2 = r2.longValue()
            goto L19
        L17:
            r2 = 0
        L19:
            long r2 = r0 - r2
            if (r7 != 0) goto L31
            r4 = 5
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L31
            R1.a r7 = new R1.a
            r2 = 6
            r7.<init>(r6, r2)
            r6.f77114d = r7
            r2 = 50
            r6.postDelayed(r7, r2)
            goto L3f
        L31:
            if (r7 == 0) goto L36
            int[] r7 = p428v0.f.f77109f
            goto L38
        L36:
            int[] r7 = p428v0.f.f77110g
        L38:
            v0.l r2 = r6.f77111a
            if (r2 == 0) goto L3f
            r2.setState(r7)
        L3f:
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
            r6.f77113c = r7
            return
    }

    private static final void setRippleState$lambda$1(p428v0.f r2) {
            v0.l r0 = r2.f77111a
            if (r0 == 0) goto L9
            int[] r1 = p428v0.f.f77110g
            r0.setState(r1)
        L9:
            r0 = 0
            r2.f77114d = r0
            return
    }

    public final void b(Q.m.b r3, boolean r4, long r5, int r7, long r8, float r10, Sa.C2145t r11) {
            r2 = this;
            v0.l r0 = r2.f77111a
            if (r0 == 0) goto L10
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            java.lang.Boolean r1 = r2.f77112b
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L20
        L10:
            v0.l r0 = new v0.l
            r0.<init>(r4)
            r2.setBackground(r0)
            r2.f77111a = r0
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            r2.f77112b = r0
        L20:
            v0.l r0 = r2.f77111a
            kotlin.jvm.internal.l.d(r0)
            r2.f77115e = r11
            r11 = r10
            r9 = r8
            r8 = r7
            r6 = r5
            r5 = r2
            r5.e(r6, r8, r9, r11)
            if (r4 == 0) goto L4c
            long r6 = r3.f15577a
            r2 = 32
            long r6 = r6 >> r2
            int r2 = (int) r6
            float r2 = java.lang.Float.intBitsToFloat(r2)
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3.f15577a
            long r3 = r3 & r6
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            r0.setHotspot(r2, r3)
            goto L61
        L4c:
            android.graphics.Rect r2 = r0.getBounds()
            int r2 = r2.centerX()
            float r2 = (float) r2
            android.graphics.Rect r3 = r0.getBounds()
            int r3 = r3.centerY()
            float r3 = (float) r3
            r0.setHotspot(r2, r3)
        L61:
            r2 = 1
            r5.setRippleState(r2)
            return
    }

    public final void c() {
            r2 = this;
            r0 = 0
            r2.f77115e = r0
            R1.a r0 = r2.f77114d
            if (r0 == 0) goto L13
            r2.removeCallbacks(r0)
            R1.a r0 = r2.f77114d
            kotlin.jvm.internal.l.d(r0)
            r0.run()
            goto L1c
        L13:
            v0.l r0 = r2.f77111a
            if (r0 == 0) goto L1c
            int[] r1 = p428v0.f.f77110g
            r0.setState(r1)
        L1c:
            v0.l r0 = r2.f77111a
            if (r0 != 0) goto L21
            return
        L21:
            r1 = 0
            r0.setVisible(r1, r1)
            r2.unscheduleDrawable(r0)
            return
    }

    public final void d() {
            r1 = this;
            r0 = 0
            r1.setRippleState(r0)
            return
    }

    @Override // android.view.View
    public final void draw(android.graphics.Canvas r2) {
            r1 = this;
            boolean r0 = r1.isAttachedToWindow()
            if (r0 != 0) goto La
            r1.c()
            return
        La:
            super.draw(r2)
            return
    }

    public final void e(long r4, int r6, long r7, float r9) {
            r3 = this;
            v0.l r0 = r3.f77111a
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.Integer r1 = r0.f77146c
            if (r1 != 0) goto La
            goto L10
        La:
            int r1 = r1.intValue()
            if (r1 == r6) goto L19
        L10:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            r0.f77146c = r1
            r0.setRadius(r6)
        L19:
            r6 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r1 <= 0) goto L20
            r9 = r6
        L20:
            long r6 = V0.C2558y.b(r7, r9)
            V0.y r8 = r0.f77145b
            r9 = 0
            if (r8 != 0) goto L2b
            r8 = r9
            goto L31
        L2b:
            long r1 = r8.f23313a
            boolean r8 = V0.C2558y.c(r1, r6)
        L31:
            if (r8 != 0) goto L45
            V0.y r8 = new V0.y
            r8.<init>(r6)
            r0.f77145b = r8
            int r6 = F3.m.L(r6)
            android.content.res.ColorStateList r6 = android.content.res.ColorStateList.valueOf(r6)
            r0.setColor(r6)
        L45:
            android.graphics.Rect r6 = new android.graphics.Rect
            float r7 = U0.f.d(r4)
            int r7 = p347qi.a.b(r7)
            float r4 = U0.f.b(r4)
            int r4 = p347qi.a.b(r4)
            r6.<init>(r9, r9, r7, r4)
            int r4 = r6.left
            r3.setLeft(r4)
            int r4 = r6.top
            r3.setTop(r4)
            int r4 = r6.right
            r3.setRight(r4)
            int r4 = r6.bottom
            r3.setBottom(r4)
            r0.setBounds(r6)
            return
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            Sa.t r0 = r0.f77115e
            if (r0 == 0) goto L7
            r0.invoke()
        L7:
            return
    }

    @Override // android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r1, int r2) {
            r0 = this;
            r1 = 0
            r0.setMeasuredDimension(r1, r1)
            return
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
            r0 = this;
            return
    }
}
