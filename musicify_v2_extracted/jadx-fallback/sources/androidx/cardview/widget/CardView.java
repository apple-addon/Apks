package androidx.cardview.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class CardView extends android.widget.FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f29962f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final E.a f29963g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f29964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f29965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.graphics.Rect f29966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.graphics.Rect f29967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.cardview.widget.CardView.a f29968e;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements E.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.graphics.drawable.Drawable f29969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.cardview.widget.CardView f29970b;

        public a(androidx.cardview.widget.CardView r1) {
                r0 = this;
                r0.<init>()
                r0.f29970b = r1
                return
        }

        public final void a(int r3, int r4, int r5, int r6) {
                r2 = this;
                androidx.cardview.widget.CardView r2 = r2.f29970b
                android.graphics.Rect r0 = r2.f29967d
                r0.set(r3, r4, r5, r6)
                android.graphics.Rect r0 = r2.f29966c
                int r1 = r0.left
                int r3 = r3 + r1
                int r1 = r0.top
                int r4 = r4 + r1
                int r1 = r0.right
                int r5 = r5 + r1
                int r0 = r0.bottom
                int r6 = r6 + r0
                androidx.cardview.widget.CardView.e(r2, r3, r4, r5, r6)
                return
        }
    }

    static {
            r0 = 16842801(0x1010031, float:2.3693695E-38)
            int[] r0 = new int[]{r0}
            androidx.cardview.widget.CardView.f29962f = r0
            E.a r0 = new E.a
            r1 = 0
            r0.<init>(r1)
            androidx.cardview.widget.CardView.f29963g = r0
            return
    }

    public CardView(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public CardView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130968776(0x7f0400c8, float:1.7546215E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public CardView(android.content.Context r9, android.util.AttributeSet r10, int r11) {
            r8 = this;
            r8.<init>(r9, r10, r11)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r8.f29966c = r0
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r8.f29967d = r1
            androidx.cardview.widget.CardView$a r1 = new androidx.cardview.widget.CardView$a
            r1.<init>(r8)
            r8.f29968e = r1
            int[] r2 = D.a.f2458a
            r3 = 2132083087(0x7f15018f, float:1.9806306E38)
            android.content.res.TypedArray r9 = r9.obtainStyledAttributes(r10, r2, r11, r3)
            r10 = 2
            boolean r11 = r9.hasValue(r10)
            r2 = 3
            r3 = 0
            if (r11 == 0) goto L2f
            android.content.res.ColorStateList r10 = r9.getColorStateList(r10)
            goto L68
        L2f:
            android.content.Context r11 = r8.getContext()
            int[] r4 = androidx.cardview.widget.CardView.f29962f
            android.content.res.TypedArray r11 = r11.obtainStyledAttributes(r4)
            int r4 = r11.getColor(r3, r3)
            r11.recycle()
            float[] r11 = new float[r2]
            android.graphics.Color.colorToHSV(r4, r11)
            r10 = r11[r10]
            r11 = 1056964608(0x3f000000, float:0.5)
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 <= 0) goto L59
            android.content.res.Resources r10 = r8.getResources()
            r11 = 2131099751(0x7f060067, float:1.7811864E38)
            int r10 = r10.getColor(r11)
            goto L64
        L59:
            android.content.res.Resources r10 = r8.getResources()
            r11 = 2131099750(0x7f060066, float:1.7811862E38)
            int r10 = r10.getColor(r11)
        L64:
            android.content.res.ColorStateList r10 = android.content.res.ColorStateList.valueOf(r10)
        L68:
            r11 = 0
            float r2 = r9.getDimension(r2, r11)
            r4 = 4
            float r4 = r9.getDimension(r4, r11)
            r5 = 5
            float r11 = r9.getDimension(r5, r11)
            r5 = 7
            boolean r5 = r9.getBoolean(r5, r3)
            r8.f29964a = r5
            r5 = 6
            r6 = 1
            boolean r5 = r9.getBoolean(r5, r6)
            r8.f29965b = r5
            r5 = 8
            int r5 = r9.getDimensionPixelSize(r5, r3)
            r7 = 10
            int r7 = r9.getDimensionPixelSize(r7, r5)
            r0.left = r7
            r7 = 12
            int r7 = r9.getDimensionPixelSize(r7, r5)
            r0.top = r7
            r7 = 11
            int r7 = r9.getDimensionPixelSize(r7, r5)
            r0.right = r7
            r7 = 9
            int r5 = r9.getDimensionPixelSize(r7, r5)
            r0.bottom = r5
            int r0 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r0 <= 0) goto Lb1
            r11 = r4
        Lb1:
            r9.getDimensionPixelSize(r3, r3)
            r9.getDimensionPixelSize(r6, r3)
            r9.recycle()
            E.a r9 = androidx.cardview.widget.CardView.f29963g
            E.c r0 = new E.c
            r0.<init>(r10, r2)
            r1.f29969a = r0
            r8.setBackgroundDrawable(r0)
            r8.setClipToOutline(r6)
            r8.setElevation(r4)
            r9.j(r1, r11)
            return
    }

    public static /* synthetic */ void e(androidx.cardview.widget.CardView r0, int r1, int r2, int r3, int r4) {
            super.setPadding(r1, r2, r3, r4)
            return
    }

    public android.content.res.ColorStateList getCardBackgroundColor() {
            r0 = this;
            androidx.cardview.widget.CardView$a r0 = r0.f29968e
            android.graphics.drawable.Drawable r0 = r0.f29969a
            E.c r0 = (E.c) r0
            android.content.res.ColorStateList r0 = r0.f3003h
            return r0
    }

    public float getCardElevation() {
            r0 = this;
            androidx.cardview.widget.CardView$a r0 = r0.f29968e
            androidx.cardview.widget.CardView r0 = r0.f29970b
            float r0 = r0.getElevation()
            return r0
    }

    public int getContentPaddingBottom() {
            r0 = this;
            android.graphics.Rect r0 = r0.f29966c
            int r0 = r0.bottom
            return r0
    }

    public int getContentPaddingLeft() {
            r0 = this;
            android.graphics.Rect r0 = r0.f29966c
            int r0 = r0.left
            return r0
    }

    public int getContentPaddingRight() {
            r0 = this;
            android.graphics.Rect r0 = r0.f29966c
            int r0 = r0.right
            return r0
    }

    public int getContentPaddingTop() {
            r0 = this;
            android.graphics.Rect r0 = r0.f29966c
            int r0 = r0.top
            return r0
    }

    public float getMaxCardElevation() {
            r0 = this;
            androidx.cardview.widget.CardView$a r0 = r0.f29968e
            android.graphics.drawable.Drawable r0 = r0.f29969a
            E.c r0 = (E.c) r0
            float r0 = r0.f3000e
            return r0
    }

    public boolean getPreventCornerOverlap() {
            r0 = this;
            boolean r0 = r0.f29965b
            return r0
    }

    public float getRadius() {
            r0 = this;
            androidx.cardview.widget.CardView$a r0 = r0.f29968e
            android.graphics.drawable.Drawable r0 = r0.f29969a
            E.c r0 = (E.c) r0
            float r0 = r0.f2996a
            return r0
    }

    public boolean getUseCompatPadding() {
            r0 = this;
            boolean r0 = r0.f29964a
            return r0
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int r1, int r2) {
            r0 = this;
            super.onMeasure(r1, r2)
            return
    }

    public void setCardBackgroundColor(int r3) {
            r2 = this;
            android.content.res.ColorStateList r3 = android.content.res.ColorStateList.valueOf(r3)
            androidx.cardview.widget.CardView$a r2 = r2.f29968e
            E.c r2 = E.a.f(r2)
            if (r3 != 0) goto L14
            r2.getClass()
            r3 = 0
            android.content.res.ColorStateList r3 = android.content.res.ColorStateList.valueOf(r3)
        L14:
            r2.f3003h = r3
            int[] r0 = r2.getState()
            android.content.res.ColorStateList r1 = r2.f3003h
            int r1 = r1.getDefaultColor()
            int r3 = r3.getColorForState(r0, r1)
            android.graphics.Paint r0 = r2.f2997b
            r0.setColor(r3)
            r2.invalidateSelf()
            return
    }

    public void setCardBackgroundColor(android.content.res.ColorStateList r3) {
            r2 = this;
            androidx.cardview.widget.CardView$a r2 = r2.f29968e
            E.c r2 = E.a.f(r2)
            if (r3 != 0) goto L10
            r2.getClass()
            r3 = 0
            android.content.res.ColorStateList r3 = android.content.res.ColorStateList.valueOf(r3)
        L10:
            r2.f3003h = r3
            int[] r0 = r2.getState()
            android.content.res.ColorStateList r1 = r2.f3003h
            int r1 = r1.getDefaultColor()
            int r3 = r3.getColorForState(r0, r1)
            android.graphics.Paint r0 = r2.f2997b
            r0.setColor(r3)
            r2.invalidateSelf()
            return
    }

    public void setCardElevation(float r1) {
            r0 = this;
            androidx.cardview.widget.CardView$a r0 = r0.f29968e
            androidx.cardview.widget.CardView r0 = r0.f29970b
            r0.setElevation(r1)
            return
    }

    public void setMaxCardElevation(float r2) {
            r1 = this;
            E.a r0 = androidx.cardview.widget.CardView.f29963g
            androidx.cardview.widget.CardView$a r1 = r1.f29968e
            r0.j(r1, r2)
            return
    }

    @Override // android.view.View
    public void setMinimumHeight(int r1) {
            r0 = this;
            super.setMinimumHeight(r1)
            return
    }

    @Override // android.view.View
    public void setMinimumWidth(int r1) {
            r0 = this;
            super.setMinimumWidth(r1)
            return
    }

    @Override // android.view.View
    public final void setPadding(int r1, int r2, int r3, int r4) {
            r0 = this;
            return
    }

    @Override // android.view.View
    public final void setPaddingRelative(int r1, int r2, int r3, int r4) {
            r0 = this;
            return
    }

    public void setPreventCornerOverlap(boolean r2) {
            r1 = this;
            boolean r0 = r1.f29965b
            if (r2 == r0) goto L13
            r1.f29965b = r2
            E.a r2 = androidx.cardview.widget.CardView.f29963g
            androidx.cardview.widget.CardView$a r1 = r1.f29968e
            android.graphics.drawable.Drawable r0 = r1.f29969a
            E.c r0 = (E.c) r0
            float r0 = r0.f3000e
            r2.j(r1, r0)
        L13:
            return
    }

    public void setRadius(float r2) {
            r1 = this;
            androidx.cardview.widget.CardView$a r1 = r1.f29968e
            android.graphics.drawable.Drawable r1 = r1.f29969a
            E.c r1 = (E.c) r1
            float r0 = r1.f2996a
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto Ld
            return
        Ld:
            r1.f2996a = r2
            r2 = 0
            r1.b(r2)
            r1.invalidateSelf()
            return
    }

    public void setUseCompatPadding(boolean r2) {
            r1 = this;
            boolean r0 = r1.f29964a
            if (r0 == r2) goto L13
            r1.f29964a = r2
            E.a r2 = androidx.cardview.widget.CardView.f29963g
            androidx.cardview.widget.CardView$a r1 = r1.f29968e
            android.graphics.drawable.Drawable r0 = r1.f29969a
            E.c r0 = (E.c) r0
            float r0 = r0.f3000e
            r2.j(r1, r0)
        L13:
            return
    }
}
