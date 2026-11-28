package com.google.android.material.imageview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ShapeableImageView extends p330q.C5736o implements Bf.n {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final android.graphics.Path f54866H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final int f54867L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final int f54868M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final int f54869Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final int f54870T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final int f54871U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final int f54872V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f54873W;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bf.k f54874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.graphics.RectF f54875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.graphics.RectF f54876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.graphics.Paint f54877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.graphics.Paint f54878h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final android.graphics.Path f54879j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.content.res.ColorStateList f54880k;
    public Bf.g l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Bf.j f54881x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f54882y;

    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.TargetApi(21)
    public class a extends android.view.ViewOutlineProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.Rect f54883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.imageview.ShapeableImageView f54884b;

        public a(com.google.android.material.imageview.ShapeableImageView r1) {
                r0 = this;
                r0.f54884b = r1
                r0.<init>()
                android.graphics.Rect r1 = new android.graphics.Rect
                r1.<init>()
                r0.f54883a = r1
                return
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(android.view.View r3, android.graphics.Outline r4) {
                r2 = this;
                com.google.android.material.imageview.ShapeableImageView r3 = r2.f54884b
                Bf.j r0 = r3.f54881x
                if (r0 != 0) goto L7
                return
            L7:
                Bf.g r0 = r3.l
                if (r0 != 0) goto L14
                Bf.g r0 = new Bf.g
                Bf.j r1 = r3.f54881x
                r0.<init>(r1)
                r3.l = r0
            L14:
                android.graphics.RectF r0 = r3.f54875e
                android.graphics.Rect r2 = r2.f54883a
                r0.round(r2)
                Bf.g r0 = r3.l
                r0.setBounds(r2)
                Bf.g r2 = r3.l
                r2.getOutline(r4)
                return
        }
    }

    public ShapeableImageView(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public ShapeableImageView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public ShapeableImageView(android.content.Context r7, android.util.AttributeSet r8, int r9) {
            r6 = this;
            r0 = 2132084190(0x7f1505de, float:1.9808544E38)
            android.content.Context r7 = If.a.a(r7, r8, r9, r0)
            r6.<init>(r7, r8, r9)
            Bf.k r7 = Bf.k.a.f1381a
            r6.f54874d = r7
            android.graphics.Path r7 = new android.graphics.Path
            r7.<init>()
            r6.f54879j = r7
            r7 = 0
            r6.f54873W = r7
            android.content.Context r1 = r6.getContext()
            android.graphics.Paint r2 = new android.graphics.Paint
            r2.<init>()
            r6.f54878h = r2
            r3 = 1
            r2.setAntiAlias(r3)
            r4 = -1
            r2.setColor(r4)
            android.graphics.PorterDuffXfermode r4 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r5 = android.graphics.PorterDuff.Mode.DST_OUT
            r4.<init>(r5)
            r2.setXfermode(r4)
            android.graphics.RectF r2 = new android.graphics.RectF
            r2.<init>()
            r6.f54875e = r2
            android.graphics.RectF r2 = new android.graphics.RectF
            r2.<init>()
            r6.f54876f = r2
            android.graphics.Path r2 = new android.graphics.Path
            r2.<init>()
            r6.f54866H = r2
            int[] r2 = We.a.f25023S
            android.content.res.TypedArray r2 = r1.obtainStyledAttributes(r8, r2, r9, r0)
            r4 = 2
            r5 = 0
            r6.setLayerType(r4, r5)
            r5 = 9
            android.content.res.ColorStateList r5 = p480xf.c.a(r1, r2, r5)
            r6.f54880k = r5
            r5 = 10
            int r5 = r2.getDimensionPixelSize(r5, r7)
            float r5 = (float) r5
            r6.f54882y = r5
            int r7 = r2.getDimensionPixelSize(r7, r7)
            r6.f54867L = r7
            r6.f54868M = r7
            r6.f54869Q = r7
            r6.f54870T = r7
            r5 = 3
            int r5 = r2.getDimensionPixelSize(r5, r7)
            r6.f54867L = r5
            r5 = 6
            int r5 = r2.getDimensionPixelSize(r5, r7)
            r6.f54868M = r5
            r5 = 4
            int r5 = r2.getDimensionPixelSize(r5, r7)
            r6.f54869Q = r5
            int r7 = r2.getDimensionPixelSize(r3, r7)
            r6.f54870T = r7
            r7 = 5
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            int r7 = r2.getDimensionPixelSize(r7, r5)
            r6.f54871U = r7
            int r7 = r2.getDimensionPixelSize(r4, r5)
            r6.f54872V = r7
            r2.recycle()
            android.graphics.Paint r7 = new android.graphics.Paint
            r7.<init>()
            r6.f54877g = r7
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.STROKE
            r7.setStyle(r2)
            r7.setAntiAlias(r3)
            Bf.j$a r7 = Bf.j.c(r1, r8, r9, r0)
            Bf.j r7 = r7.a()
            r6.f54881x = r7
            com.google.android.material.imageview.ShapeableImageView$a r7 = new com.google.android.material.imageview.ShapeableImageView$a
            r7.<init>(r6)
            r6.setOutlineProvider(r7)
            return
    }

    public int getContentPaddingBottom() {
            r0 = this;
            int r0 = r0.f54870T
            return r0
    }

    public final int getContentPaddingEnd() {
            r2 = this;
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            int r1 = r2.f54872V
            if (r1 == r0) goto L7
            return r1
        L7:
            boolean r0 = r2.i()
            if (r0 == 0) goto L10
            int r2 = r2.f54867L
            return r2
        L10:
            int r2 = r2.f54869Q
            return r2
    }

    public int getContentPaddingLeft() {
            r2 = this;
            int r0 = r2.f54871U
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != r1) goto La
            int r0 = r2.f54872V
            if (r0 == r1) goto L20
        La:
            boolean r0 = r2.i()
            if (r0 == 0) goto L15
            int r0 = r2.f54872V
            if (r0 == r1) goto L15
            return r0
        L15:
            boolean r0 = r2.i()
            if (r0 != 0) goto L20
            int r0 = r2.f54871U
            if (r0 == r1) goto L20
            return r0
        L20:
            int r2 = r2.f54867L
            return r2
    }

    public int getContentPaddingRight() {
            r2 = this;
            int r0 = r2.f54871U
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != r1) goto La
            int r0 = r2.f54872V
            if (r0 == r1) goto L20
        La:
            boolean r0 = r2.i()
            if (r0 == 0) goto L15
            int r0 = r2.f54871U
            if (r0 == r1) goto L15
            return r0
        L15:
            boolean r0 = r2.i()
            if (r0 != 0) goto L20
            int r0 = r2.f54872V
            if (r0 == r1) goto L20
            return r0
        L20:
            int r2 = r2.f54869Q
            return r2
    }

    public final int getContentPaddingStart() {
            r2 = this;
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            int r1 = r2.f54871U
            if (r1 == r0) goto L7
            return r1
        L7:
            boolean r0 = r2.i()
            if (r0 == 0) goto L10
            int r2 = r2.f54869Q
            return r2
        L10:
            int r2 = r2.f54867L
            return r2
    }

    public int getContentPaddingTop() {
            r0 = this;
            int r0 = r0.f54868M
            return r0
    }

    @Override // android.view.View
    public int getPaddingBottom() {
            r1 = this;
            int r0 = super.getPaddingBottom()
            int r1 = r1.getContentPaddingBottom()
            int r0 = r0 - r1
            return r0
    }

    @Override // android.view.View
    public int getPaddingEnd() {
            r1 = this;
            int r0 = super.getPaddingEnd()
            int r1 = r1.getContentPaddingEnd()
            int r0 = r0 - r1
            return r0
    }

    @Override // android.view.View
    public int getPaddingLeft() {
            r1 = this;
            int r0 = super.getPaddingLeft()
            int r1 = r1.getContentPaddingLeft()
            int r0 = r0 - r1
            return r0
    }

    @Override // android.view.View
    public int getPaddingRight() {
            r1 = this;
            int r0 = super.getPaddingRight()
            int r1 = r1.getContentPaddingRight()
            int r0 = r0 - r1
            return r0
    }

    @Override // android.view.View
    public int getPaddingStart() {
            r1 = this;
            int r0 = super.getPaddingStart()
            int r1 = r1.getContentPaddingStart()
            int r0 = r0 - r1
            return r0
    }

    @Override // android.view.View
    public int getPaddingTop() {
            r1 = this;
            int r0 = super.getPaddingTop()
            int r1 = r1.getContentPaddingTop()
            int r0 = r0 - r1
            return r0
    }

    @Override // Bf.n
    public Bf.j getShapeAppearanceModel() {
            r0 = this;
            Bf.j r0 = r0.f54881x
            return r0
    }

    public android.content.res.ColorStateList getStrokeColor() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f54880k
            return r0
    }

    public float getStrokeWidth() {
            r0 = this;
            float r0 = r0.f54882y
            return r0
    }

    public final boolean i() {
            r1 = this;
            int r1 = r1.getLayoutDirection()
            r0 = 1
            if (r1 != r0) goto L8
            return r0
        L8:
            r1 = 0
            return r1
    }

    public final void j(int r7, int r8) {
            r6 = this;
            android.graphics.RectF r3 = r6.f54875e
            int r0 = r6.getPaddingLeft()
            float r0 = (float) r0
            int r1 = r6.getPaddingTop()
            float r1 = (float) r1
            int r2 = r6.getPaddingRight()
            int r2 = r7 - r2
            float r2 = (float) r2
            int r4 = r6.getPaddingBottom()
            int r4 = r8 - r4
            float r4 = (float) r4
            r3.set(r0, r1, r2, r4)
            Bf.j r1 = r6.f54881x
            android.graphics.Path r5 = r6.f54879j
            Bf.k r0 = r6.f54874d
            r2 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            r0.a(r1, r2, r3, r4, r5)
            android.graphics.Path r0 = r6.f54866H
            r0.rewind()
            r0.addPath(r5)
            android.graphics.RectF r6 = r6.f54876f
            float r7 = (float) r7
            float r8 = (float) r8
            r1 = 0
            r6.set(r1, r1, r7, r8)
            android.graphics.Path$Direction r7 = android.graphics.Path.Direction.CCW
            r0.addRect(r6, r7)
            return
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(android.graphics.Canvas r5) {
            r4 = this;
            super.onDraw(r5)
            android.graphics.Path r0 = r4.f54866H
            android.graphics.Paint r1 = r4.f54878h
            r5.drawPath(r0, r1)
            android.content.res.ColorStateList r0 = r4.f54880k
            if (r0 != 0) goto Lf
            goto L37
        Lf:
            android.graphics.Paint r0 = r4.f54877g
            float r1 = r4.f54882y
            r0.setStrokeWidth(r1)
            android.content.res.ColorStateList r1 = r4.f54880k
            int[] r2 = r4.getDrawableState()
            android.content.res.ColorStateList r3 = r4.f54880k
            int r3 = r3.getDefaultColor()
            int r1 = r1.getColorForState(r2, r3)
            float r2 = r4.f54882y
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L37
            if (r1 == 0) goto L37
            r0.setColor(r1)
            android.graphics.Path r4 = r4.f54879j
            r5.drawPath(r4, r0)
        L37:
            return
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int r3, int r4) {
            r2 = this;
            super.onMeasure(r3, r4)
            boolean r3 = r2.f54873W
            if (r3 == 0) goto L8
            goto Le
        L8:
            boolean r3 = r2.isLayoutDirectionResolved()
            if (r3 != 0) goto Lf
        Le:
            return
        Lf:
            r3 = 1
            r2.f54873W = r3
            boolean r3 = r2.isPaddingRelative()
            if (r3 != 0) goto L37
            int r3 = r2.f54871U
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 != r4) goto L37
            int r3 = r2.f54872V
            if (r3 == r4) goto L23
            goto L37
        L23:
            int r3 = super.getPaddingLeft()
            int r4 = super.getPaddingTop()
            int r0 = super.getPaddingRight()
            int r1 = super.getPaddingBottom()
            r2.setPadding(r3, r4, r0, r1)
            return
        L37:
            int r3 = super.getPaddingStart()
            int r4 = super.getPaddingTop()
            int r0 = super.getPaddingEnd()
            int r1 = super.getPaddingBottom()
            r2.setPaddingRelative(r3, r4, r0, r1)
            return
    }

    @Override // android.view.View
    public final void onSizeChanged(int r1, int r2, int r3, int r4) {
            r0 = this;
            super.onSizeChanged(r1, r2, r3, r4)
            r0.j(r1, r2)
            return
    }

    @Override // android.view.View
    public final void setPadding(int r2, int r3, int r4, int r5) {
            r1 = this;
            int r0 = r1.getContentPaddingLeft()
            int r0 = r0 + r2
            int r2 = r1.getContentPaddingTop()
            int r2 = r2 + r3
            int r3 = r1.getContentPaddingRight()
            int r3 = r3 + r4
            int r4 = r1.getContentPaddingBottom()
            int r4 = r4 + r5
            super.setPadding(r0, r2, r3, r4)
            return
    }

    @Override // android.view.View
    public final void setPaddingRelative(int r2, int r3, int r4, int r5) {
            r1 = this;
            int r0 = r1.getContentPaddingStart()
            int r0 = r0 + r2
            int r2 = r1.getContentPaddingTop()
            int r2 = r2 + r3
            int r3 = r1.getContentPaddingEnd()
            int r3 = r3 + r4
            int r4 = r1.getContentPaddingBottom()
            int r4 = r4 + r5
            super.setPaddingRelative(r0, r2, r3, r4)
            return
    }

    @Override // Bf.n
    public void setShapeAppearanceModel(Bf.j r2) {
            r1 = this;
            r1.f54881x = r2
            Bf.g r0 = r1.l
            if (r0 == 0) goto L9
            r0.setShapeAppearanceModel(r2)
        L9:
            int r2 = r1.getWidth()
            int r0 = r1.getHeight()
            r1.j(r2, r0)
            r1.invalidate()
            r1.invalidateOutline()
            return
    }

    public void setStrokeColor(android.content.res.ColorStateList r1) {
            r0 = this;
            r0.f54880k = r1
            r0.invalidate()
            return
    }

    public void setStrokeColorResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            android.content.res.ColorStateList r2 = p235l2.a.b(r0, r2)
            r1.setStrokeColor(r2)
            return
    }

    public void setStrokeWidth(float r2) {
            r1 = this;
            float r0 = r1.f54882y
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lb
            r1.f54882y = r2
            r1.invalidate()
        Lb:
            return
    }

    public void setStrokeWidthResource(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            int r2 = r0.getDimensionPixelSize(r2)
            float r2 = (float) r2
            r1.setStrokeWidth(r2)
            return
    }
}
