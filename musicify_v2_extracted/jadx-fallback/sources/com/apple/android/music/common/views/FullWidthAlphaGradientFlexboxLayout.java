package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000e\u001a\f\u0012\b\u0012\u00060\rR\u00020\u00000\f¢\u0006\u0004\b\u000e\u0010\u000fR.\u0010\u0018\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;", "Lcom/google/android/flexbox/FlexboxLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;", "getAllMasks", "()Ljava/util/List;", "Landroid/graphics/Paint;", "value", "V", "Landroid/graphics/Paint;", "getCanvasLayerPaint", "()Landroid/graphics/Paint;", "setCanvasLayerPaint", "(Landroid/graphics/Paint;)V", "canvasLayerPaint", "a", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FullWidthAlphaGradientFlexboxLayout extends com.google.android.flexbox.FlexboxLayout {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final int[] f42325W = null;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a> f42326T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a> f42327U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public android.graphics.Paint f42328V;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f42329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f42330b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f42331c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f42332d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final android.graphics.Rect f42333e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final android.graphics.Paint f42334f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int[] f42335g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float[] f42336h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f42337i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f42338j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout f42339k;

        public a(com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r1, int r2, int r3, int r4, int r5) {
                r0 = this;
                r0.<init>()
                r0.f42339k = r1
                r0.f42329a = r2
                r0.f42330b = r3
                r0.f42331c = r4
                r0.f42332d = r5
                android.graphics.Rect r1 = new android.graphics.Rect
                r1.<init>()
                r0.f42333e = r1
                android.graphics.Paint r1 = new android.graphics.Paint
                r2 = 1
                r1.<init>(r2)
                android.graphics.PorterDuffXfermode r3 = new android.graphics.PorterDuffXfermode
                android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.DST_IN
                r3.<init>(r4)
                r1.setXfermode(r3)
                r0.f42334f = r1
                int[] r1 = com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.f42325W
                r0.f42335g = r1
                r0.f42338j = r2
                return
        }

        public final void a(boolean r1) {
                r0 = this;
                if (r1 == 0) goto L5
                r1 = 1065353216(0x3f800000, float:1.0)
                goto L6
            L5:
                r1 = 0
            L6:
                r0.f42337i = r1
                return
        }

        public final void b(int[] r3, float[] r4, java.lang.Float r5) {
                r2 = this;
                java.lang.String r0 = "colors"
                kotlin.jvm.internal.l.g(r3, r0)
                int r0 = r3.length
                r1 = 2
                if (r0 < r1) goto L2d
                if (r4 == 0) goto L18
                int r0 = r3.length
                int r1 = r4.length
                if (r0 != r1) goto L10
                goto L18
            L10:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "color and position arrays must be of equal length"
                r2.<init>(r3)
                throw r2
            L18:
                r2.f42335g = r3
                r2.f42336h = r4
                if (r5 == 0) goto L24
                float r3 = r5.floatValue()
                r2.f42337i = r3
            L24:
                r3 = 1
                r2.f42338j = r3
                com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r2 = r2.f42339k
                r2.invalidate()
                return
            L2d:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "needs >= 2 number of colors"
                r2.<init>(r3)
                throw r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b[] $VALUES = null;
        public static final com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b BOTTOM = null;
        public static final com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b TOP = null;

        static {
                com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$b r0 = new com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$b
                java.lang.String r1 = "TOP"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b.TOP = r0
                com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$b r1 = new com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$b
                java.lang.String r2 = "BOTTOM"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b.BOTTOM = r1
                com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$b[] r0 = new com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b[]{r0, r1}
                com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b.$ENTRIES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$b> r0 = com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$b r1 = (com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b) r1
                return r1
        }

        public static com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b[] values() {
                com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$b[] r0 = com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$b[] r0 = (com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b[]) r0
                return r0
        }
    }

    static {
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            int[] r0 = new int[]{r0, r0}
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.f42325W = r0
            return
    }

    public FullWidthAlphaGradientFlexboxLayout(android.content.Context r2) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            r1.f42326T = r2
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            r1.f42327U = r2
            return
    }

    public FullWidthAlphaGradientFlexboxLayout(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2, r3)
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            r1.f42326T = r2
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            r1.f42327U = r2
            return
    }

    public FullWidthAlphaGradientFlexboxLayout(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2, r3, r4)
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            r1.f42326T = r2
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            r1.f42327U = r2
            return
    }

    public static com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a A(com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r3) {
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$b r0 = com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b.TOP
            r3.getClass()
            java.lang.String r1 = "position"
            kotlin.jvm.internal.l.g(r0, r1)
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r1 = r3.f42326T
            int r2 = r1.size()
            if (r2 == 0) goto L1f
            int r3 = r1.size()
            int r3 = r3 + (-1)
            java.lang.Object r3 = r1.valueAt(r3)
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a r3 = (com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a) r3
            return r3
        L1f:
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$b r1 = com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b.BOTTOM
            if (r0 != r1) goto L38
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r3 = r3.f42327U
            int r0 = r3.size()
            if (r0 == 0) goto L38
            int r0 = r3.size()
            int r0 = r0 + (-1)
            java.lang.Object r3 = r3.valueAt(r0)
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a r3 = (com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a) r3
            return r3
        L38:
            r3 = 0
            return r3
    }

    public final java.lang.Integer B(int r5, com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b r6) {
            r4 = this;
            java.lang.String r0 = "position"
            kotlin.jvm.internal.l.g(r6, r0)
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$b r0 = com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b.TOP
            if (r6 != r0) goto Lc
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r4 = r4.f42326T
            goto Le
        Lc:
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r4 = r4.f42327U
        Le:
            int r6 = r4.size()
            r0 = 0
        L13:
            if (r0 >= r6) goto L2f
            int r1 = r4.keyAt(r0)
            java.lang.Object r2 = r4.valueAt(r0)
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a r2 = (com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a) r2
            int r3 = r2.f42331c
            int r2 = r2.f42332d
            if (r5 > r2) goto L2c
            if (r3 > r5) goto L2c
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            return r4
        L2c:
            int r0 = r0 + 1
            goto L13
        L2f:
            r4 = 0
            return r4
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(android.graphics.Canvas r21) {
            r20 = this;
            r0 = r20
            r1 = r21
            java.lang.String r2 = "canvas"
            kotlin.jvm.internal.l.g(r1, r2)
            int r2 = r0.getWidth()
            int r3 = r0.getHeight()
            int r4 = r0.getVisibility()
            r5 = 8
            if (r4 == r5) goto Ld9
            if (r2 == 0) goto Ld9
            if (r3 == 0) goto Ld9
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r2 = r0.f42326T
            int r3 = r2.size()
            if (r3 != 0) goto L27
            goto Ld9
        L27:
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r3 = r0.f42327U
            android.util.SparseArray[] r7 = new android.util.SparseArray[]{r2, r3}
            r8 = 0
            r2 = r8
        L2f:
            r9 = 2
            if (r2 >= r9) goto L93
            r3 = r7[r2]
            r4 = r8
        L35:
            int r5 = r3.size()
            if (r4 >= r5) goto L90
            int r5 = r4 + 1
            java.lang.Object r4 = r3.valueAt(r4)
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a r4 = (com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a) r4
            boolean r6 = r4.f42338j
            if (r6 == 0) goto L8e
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r6 = r4.f42339k
            int r9 = r6.getWidth()
            int r10 = r4.f42329a
            if (r10 <= 0) goto L57
            int r11 = r6.getPaddingTop()
            int r11 = r11 + r10
            goto L58
        L57:
            r11 = r8
        L58:
            int r10 = r4.f42330b
            int r12 = r6.getPaddingTop()
            int r12 = r12 + r10
            int r10 = r6.getHeight()
            int r13 = r6.getPaddingBottom()
            int r10 = r10 - r13
            if (r12 != r10) goto L6e
            int r12 = r6.getHeight()
        L6e:
            android.graphics.Rect r6 = r4.f42333e
            r6.set(r8, r11, r9, r12)
            android.graphics.Paint r6 = r4.f42334f
            android.graphics.LinearGradient r12 = new android.graphics.LinearGradient
            float r13 = (float) r8
            float r14 = (float) r11
            float r15 = (float) r9
            int[] r9 = r4.f42335g
            float[] r10 = r4.f42336h
            android.graphics.Shader$TileMode r19 = android.graphics.Shader.TileMode.CLAMP
            r16 = r14
            r17 = r9
            r18 = r10
            r12.<init>(r13, r14, r15, r16, r17, r18, r19)
            r6.setShader(r12)
            r4.f42338j = r8
        L8e:
            r4 = r5
            goto L35
        L90:
            int r2 = r2 + 1
            goto L2f
        L93:
            int r2 = r0.getWidth()
            float r4 = (float) r2
            int r2 = r0.getHeight()
            float r5 = (float) r2
            android.graphics.Paint r6 = r0.f42328V
            r2 = 0
            r3 = 0
            int r2 = r1.saveLayer(r2, r3, r4, r5, r6)
            super.dispatchDraw(r21)
            r0 = r8
        La9:
            if (r0 >= r9) goto Ld5
            r3 = r7[r0]
            r4 = r8
        Lae:
            int r5 = r3.size()
            if (r4 >= r5) goto Ld2
            int r5 = r4 + 1
            java.lang.Object r4 = r3.valueAt(r4)
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a r4 = (com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a) r4
            android.graphics.Rect r6 = r4.f42333e
            int r10 = r6.left
            int r11 = r6.right
            if (r10 >= r11) goto Ld0
            int r10 = r6.top
            int r11 = r6.bottom
            if (r10 < r11) goto Lcb
            goto Ld0
        Lcb:
            android.graphics.Paint r4 = r4.f42334f
            r1.drawRect(r6, r4)
        Ld0:
            r4 = r5
            goto Lae
        Ld2:
            int r0 = r0 + 1
            goto La9
        Ld5:
            r1.restoreToCount(r2)
            return
        Ld9:
            super.dispatchDraw(r21)
            return
    }

    public final java.util.List<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a> getAllMasks() {
            r6 = this;
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r0 = r6.f42326T
            int r1 = r0.size()
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r6 = r6.f42327U
            if (r1 != 0) goto L13
            int r1 = r6.size()
            if (r1 != 0) goto L13
            bi.x r6 = p042bi.x.f36258a
            return r6
        L13:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            android.util.SparseArray[] r6 = new android.util.SparseArray[]{r0, r6}
            r0 = 0
            r2 = r0
        L1e:
            r3 = 2
            if (r2 >= r3) goto L3f
            r3 = r6[r2]
            r4 = r0
        L24:
            int r5 = r3.size()
            if (r4 >= r5) goto L2c
            r5 = 1
            goto L2d
        L2c:
            r5 = r0
        L2d:
            if (r5 == 0) goto L3c
            int r5 = r4 + 1
            java.lang.Object r4 = r3.valueAt(r4)
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a r4 = (com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a) r4
            r1.add(r4)
            r4 = r5
            goto L24
        L3c:
            int r2 = r2 + 1
            goto L1e
        L3f:
            return r1
    }

    public final android.graphics.Paint getCanvasLayerPaint() {
            r0 = this;
            android.graphics.Paint r0 = r0.f42328V
            return r0
    }

    @Override // android.view.View
    public final void onSizeChanged(int r1, int r2, int r3, int r4) {
            r0 = this;
            super.onSizeChanged(r1, r2, r3, r4)
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r1 = r0.f42326T
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r0 = r0.f42327U
            android.util.SparseArray[] r0 = new android.util.SparseArray[]{r1, r0}
            r1 = 0
        Lc:
            r2 = 2
            if (r1 >= r2) goto L29
            r2 = r0[r1]
            w2.e r3 = new w2.e
            r3.<init>(r2)
        L16:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L26
            java.lang.Object r2 = r3.next()
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a r2 = (com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a) r2
            r4 = 1
            r2.f42338j = r4
            goto L16
        L26:
            int r1 = r1 + 1
            goto Lc
        L29:
            return
    }

    public final void setCanvasLayerPaint(android.graphics.Paint r1) {
            r0 = this;
            r0.f42328V = r1
            r0.invalidate()
            return
    }

    @Override // android.view.View
    public final void setPadding(int r6, int r7, int r8, int r9) {
            r5 = this;
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r0 = r5.f42326T
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r1 = r5.f42327U
            android.util.SparseArray[] r0 = new android.util.SparseArray[]{r0, r1}
            r1 = 0
        L9:
            r2 = 2
            if (r1 >= r2) goto L26
            r2 = r0[r1]
            w2.e r3 = new w2.e
            r3.<init>(r2)
        L13:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L23
            java.lang.Object r2 = r3.next()
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a r2 = (com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a) r2
            r4 = 1
            r2.f42338j = r4
            goto L13
        L23:
            int r1 = r1 + 1
            goto L9
        L26:
            super.setPadding(r6, r7, r8, r9)
            return
    }

    public final void v() {
            r1 = this;
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r0 = r1.f42326T
            r0.clear()
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r1 = r1.f42327U
            r1.clear()
            return
    }

    public final void w(java.lang.Integer r15, p308oi.l<? super Ud.c, java.lang.Boolean> r16) {
            r14 = this;
            r6 = r16
            java.util.List r0 = r14.getFlexLines()
            java.lang.String r2 = "getFlexLines(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r7 = r0.iterator()
            r8 = 0
            r2 = r8
        L13:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r7.next()
            r9 = r0
            Ud.c r9 = (Ud.c) r9
            int r0 = r9.f22640o
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$b r3 = com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b.TOP
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r10 = r14.f42326T
            java.lang.Object r0 = r10.get(r0)
            if (r0 == 0) goto L2e
            r13 = r2
            goto L7a
        L2e:
            r11 = 1
            if (r15 == 0) goto L42
            if (r6 == 0) goto L40
            java.lang.Object r0 = r6.invoke(r9)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L40
            goto L42
        L40:
            r12 = r11
            goto L43
        L42:
            r12 = r8
        L43:
            if (r12 == 0) goto L4c
            if (r15 == 0) goto L4c
            int r0 = r15.intValue()
            goto L4e
        L4c:
            int r0 = r9.f22633g
        L4e:
            int r4 = r9.f22640o
            int r3 = r9.f22634h
            int r3 = r3 + r4
            int r5 = r3 + (-1)
            int r3 = r2 + r0
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a r0 = new com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a
            r1 = r14
            r0.<init>(r1, r2, r3, r4, r5)
            r13 = r2
            r2 = r3
            r10.put(r4, r0)
            if (r12 == 0) goto L7a
            int r4 = r9.f22640o
            int r0 = r9.f22634h
            int r0 = r0 + r4
            int r5 = r0 + (-1)
            int r0 = r9.f22633g
            int r3 = r13 + r0
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r10 = r14.f42327U
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a r0 = new com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a
            r1 = r14
            r0.<init>(r1, r2, r3, r4, r5)
            r10.put(r4, r0)
        L7a:
            int r0 = r9.f22633g
            int r2 = r13 + r0
            goto L13
        L7f:
            r14.invalidate()
            return
    }

    public final java.util.List<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a> x(com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b r4) {
            r3 = this;
            java.lang.String r0 = "position"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$b r0 = com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b.TOP
            if (r4 != r0) goto Lc
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r3 = r3.f42326T
            goto Le
        Lc:
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r3 = r3.f42327U
        Le:
            int r4 = r3.size()
            if (r4 != 0) goto L17
            bi.x r3 = p042bi.x.f36258a
            return r3
        L17:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r0 = 0
            r1 = r0
        L1e:
            int r2 = r3.size()
            if (r1 >= r2) goto L26
            r2 = 1
            goto L27
        L26:
            r2 = r0
        L27:
            if (r2 == 0) goto L36
            int r2 = r1 + 1
            java.lang.Object r1 = r3.valueAt(r1)
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a r1 = (com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a) r1
            r4.add(r1)
            r1 = r2
            goto L1e
        L36:
            return r4
    }

    public final com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a[] y(int r5, com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b r6) {
            r4 = this;
            java.lang.String r0 = "position"
            kotlin.jvm.internal.l.g(r6, r0)
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$b r0 = com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b.TOP
            if (r6 != r0) goto Lc
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r4 = r4.f42326T
            goto Le
        Lc:
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r4 = r4.f42327U
        Le:
            int r5 = r4.indexOfKey(r5)
            r6 = 0
            if (r5 < 0) goto L2f
            int r0 = r4.size()
            int r0 = r0 - r5
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a[] r1 = new com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a[r0]
        L1c:
            if (r6 >= r0) goto L2e
            int r2 = r5 + r6
            java.lang.Object r2 = r4.valueAt(r2)
            java.lang.String r3 = "valueAt(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            r1[r6] = r2
            int r6 = r6 + 1
            goto L1c
        L2e:
            return r1
        L2f:
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a[] r4 = new com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a[r6]
            return r4
    }

    public final com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a[] z(java.lang.Integer r4, com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b r5) {
            r3 = this;
            java.lang.String r0 = "position"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$b r0 = com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b.TOP
            if (r5 != r0) goto Lc
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r3 = r3.f42326T
            goto Le
        Lc:
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r3 = r3.f42327U
        Le:
            if (r4 == 0) goto L19
            int r4 = r4.intValue()
            int r4 = r3.indexOfKey(r4)
            goto L1a
        L19:
            r4 = -1
        L1a:
            r5 = 0
            if (r4 < 0) goto L32
            int r4 = r4 + 1
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a[] r0 = new com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a[r4]
        L21:
            if (r5 >= r4) goto L31
            java.lang.Object r1 = r3.valueAt(r5)
            java.lang.String r2 = "valueAt(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0[r5] = r1
            int r5 = r5 + 1
            goto L21
        L31:
            return r0
        L32:
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a[] r3 = new com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a[r5]
            return r3
    }
}
