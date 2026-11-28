package com.google.android.material.button;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MaterialButton extends p330q.C5726e implements android.widget.Checkable, Bf.n {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final int[] f54453T = null;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final int[] f54454U = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f54455H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f54456L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f54457M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f54458Q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p105ef.a f54459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.LinkedHashSet<com.google.android.material.button.MaterialButton.a> f54460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.material.button.MaterialButton.b f54461f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.graphics.PorterDuff.Mode f54462g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.content.res.ColorStateList f54463h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.graphics.drawable.Drawable f54464j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.String f54465k;
    public int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f54466x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f54467y;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends G2.a {
        public static final android.os.Parcelable.Creator<com.google.android.material.button.MaterialButton.c> CREATOR = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f54468c;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.ClassLoaderCreator<com.google.android.material.button.MaterialButton.c> {
            @Override // android.os.Parcelable.Creator
            public final java.lang.Object createFromParcel(android.os.Parcel r2) {
                    r1 = this;
                    com.google.android.material.button.MaterialButton$c r1 = new com.google.android.material.button.MaterialButton$c
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final com.google.android.material.button.MaterialButton.c createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                    r0 = this;
                    com.google.android.material.button.MaterialButton$c r0 = new com.google.android.material.button.MaterialButton$c
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final java.lang.Object[] newArray(int r1) {
                    r0 = this;
                    com.google.android.material.button.MaterialButton$c[] r0 = new com.google.android.material.button.MaterialButton.c[r1]
                    return r0
            }
        }

        static {
                com.google.android.material.button.MaterialButton$c$a r0 = new com.google.android.material.button.MaterialButton$c$a
                r0.<init>()
                com.google.android.material.button.MaterialButton.c.CREATOR = r0
                return
        }

        public c(android.os.Parcel r1, java.lang.ClassLoader r2) {
                r0 = this;
                r0.<init>(r1, r2)
                if (r2 != 0) goto La
                java.lang.Class<com.google.android.material.button.MaterialButton$c> r2 = com.google.android.material.button.MaterialButton.c.class
                r2.getClassLoader()
            La:
                int r1 = r1.readInt()
                r2 = 1
                if (r1 != r2) goto L12
                goto L13
            L12:
                r2 = 0
            L13:
                r0.f54468c = r2
                return
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                super.writeToParcel(r1, r2)
                boolean r0 = r0.f54468c
                r1.writeInt(r0)
                return
        }
    }

    static {
            r0 = 16842911(0x101009f, float:2.3694004E-38)
            int[] r0 = new int[]{r0}
            com.google.android.material.button.MaterialButton.f54453T = r0
            r0 = 16842912(0x10100a0, float:2.3694006E-38)
            int[] r0 = new int[]{r0}
            com.google.android.material.button.MaterialButton.f54454U = r0
            return
    }

    public MaterialButton(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public MaterialButton(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969506(0x7f0403a2, float:1.7547696E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public MaterialButton(android.content.Context r8, android.util.AttributeSet r9, int r10) {
            r7 = this;
            r0 = 2132084121(0x7f150599, float:1.9808404E38)
            android.content.Context r8 = If.a.a(r8, r9, r10, r0)
            r7.<init>(r8, r9, r10)
            java.util.LinkedHashSet r8 = new java.util.LinkedHashSet
            r8.<init>()
            r7.f54460e = r8
            r8 = 0
            r7.f54456L = r8
            r7.f54457M = r8
            android.content.Context r1 = r7.getContext()
            int[] r3 = We.a.f25054y
            r5 = 2132084121(0x7f150599, float:1.9808404E38)
            int[] r6 = new int[r8]
            r2 = r9
            r4 = r10
            android.content.res.TypedArray r9 = p365rf.x.d(r1, r2, r3, r4, r5, r6)
            r10 = 12
            int r10 = r9.getDimensionPixelSize(r10, r8)
            r7.f54455H = r10
            r10 = 15
            r3 = -1
            int r10 = r9.getInt(r10, r3)
            android.graphics.PorterDuff$Mode r5 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r10 = p365rf.A.e(r10, r5)
            r7.f54462g = r10
            android.content.Context r10 = r7.getContext()
            r6 = 14
            android.content.res.ColorStateList r10 = p480xf.c.a(r10, r9, r6)
            r7.f54463h = r10
            android.content.Context r10 = r7.getContext()
            r6 = 10
            android.graphics.drawable.Drawable r10 = p480xf.c.d(r10, r9, r6)
            r7.f54464j = r10
            r10 = 11
            r6 = 1
            int r10 = r9.getInteger(r10, r6)
            r7.f54458Q = r10
            r10 = 13
            int r10 = r9.getDimensionPixelSize(r10, r8)
            r7.l = r10
            Bf.j$a r10 = Bf.j.c(r1, r2, r4, r0)
            Bf.j r10 = r10.a()
            ef.a r0 = new ef.a
            r0.<init>(r7, r10)
            r7.f54459d = r0
            int r10 = r9.getDimensionPixelOffset(r6, r8)
            r0.f57314c = r10
            r10 = 2
            int r10 = r9.getDimensionPixelOffset(r10, r8)
            r0.f57315d = r10
            r10 = 3
            int r10 = r9.getDimensionPixelOffset(r10, r8)
            r0.f57316e = r10
            r10 = 4
            int r10 = r9.getDimensionPixelOffset(r10, r8)
            r0.f57317f = r10
            r10 = 8
            boolean r1 = r9.hasValue(r10)
            if (r1 == 0) goto Lb2
            int r10 = r9.getDimensionPixelSize(r10, r3)
            r0.f57318g = r10
            Bf.j r1 = r0.f57313b
            float r10 = (float) r10
            Bf.j$a r1 = r1.g()
            r1.c(r10)
            Bf.j r10 = r1.a()
            r0.c(r10)
            r0.f57326p = r6
        Lb2:
            r10 = 20
            int r10 = r9.getDimensionPixelSize(r10, r8)
            r0.f57319h = r10
            r10 = 7
            int r10 = r9.getInt(r10, r3)
            android.graphics.PorterDuff$Mode r10 = p365rf.A.e(r10, r5)
            r0.f57320i = r10
            android.content.Context r10 = r7.getContext()
            r1 = 6
            android.content.res.ColorStateList r10 = p480xf.c.a(r10, r9, r1)
            r0.f57321j = r10
            android.content.Context r10 = r7.getContext()
            r1 = 19
            android.content.res.ColorStateList r10 = p480xf.c.a(r10, r9, r1)
            r0.f57322k = r10
            android.content.Context r10 = r7.getContext()
            r1 = 16
            android.content.res.ColorStateList r10 = p480xf.c.a(r10, r9, r1)
            r0.l = r10
            r10 = 5
            boolean r10 = r9.getBoolean(r10, r8)
            r0.f57327q = r10
            r10 = 9
            int r10 = r9.getDimensionPixelSize(r10, r8)
            r0.f57330t = r10
            r10 = 21
            boolean r10 = r9.getBoolean(r10, r6)
            r0.f57328r = r10
            java.util.WeakHashMap<android.view.View, x2.Q> r10 = p468x2.E.f82782a
            int r10 = r7.getPaddingStart()
            int r1 = r7.getPaddingTop()
            int r2 = r7.getPaddingEnd()
            int r3 = r7.getPaddingBottom()
            boolean r4 = r9.hasValue(r8)
            if (r4 == 0) goto L124
            r0.f57325o = r6
            android.content.res.ColorStateList r4 = r0.f57321j
            r7.setSupportBackgroundTintList(r4)
            android.graphics.PorterDuff$Mode r4 = r0.f57320i
            r7.setSupportBackgroundTintMode(r4)
            goto L127
        L124:
            r0.e()
        L127:
            int r4 = r0.f57314c
            int r10 = r10 + r4
            int r4 = r0.f57316e
            int r1 = r1 + r4
            int r4 = r0.f57315d
            int r2 = r2 + r4
            int r0 = r0.f57317f
            int r3 = r3 + r0
            r7.setPaddingRelative(r10, r1, r2, r3)
            r9.recycle()
            int r9 = r7.f54455H
            r7.setCompoundDrawablePadding(r9)
            android.graphics.drawable.Drawable r9 = r7.f54464j
            if (r9 == 0) goto L143
            r8 = r6
        L143:
            r7.c(r8)
            return
    }

    private android.text.Layout.Alignment getActualTextAlignment() {
            r2 = this;
            int r0 = r2.getTextAlignment()
            r1 = 1
            if (r0 == r1) goto L19
            r2 = 6
            if (r0 == r2) goto L16
            r2 = 3
            if (r0 == r2) goto L16
            r2 = 4
            if (r0 == r2) goto L13
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_NORMAL
            return r2
        L13:
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_CENTER
            return r2
        L16:
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            return r2
        L19:
            android.text.Layout$Alignment r2 = r2.getGravityTextAlignment()
            return r2
    }

    private android.text.Layout.Alignment getGravityTextAlignment() {
            r1 = this;
            int r1 = r1.getGravity()
            r0 = 8388615(0x800007, float:1.1754953E-38)
            r1 = r1 & r0
            r0 = 1
            if (r1 == r0) goto L19
            r0 = 5
            if (r1 == r0) goto L16
            r0 = 8388613(0x800005, float:1.175495E-38)
            if (r1 == r0) goto L16
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_NORMAL
            return r1
        L16:
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            return r1
        L19:
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_CENTER
            return r1
    }

    private int getTextHeight() {
            r5 = this;
            int r0 = r5.getLineCount()
            r1 = 1
            if (r0 <= r1) goto L10
            android.text.Layout r5 = r5.getLayout()
            int r5 = r5.getHeight()
            return r5
        L10:
            android.text.TextPaint r0 = r5.getPaint()
            java.lang.CharSequence r1 = r5.getText()
            java.lang.String r1 = r1.toString()
            android.text.method.TransformationMethod r2 = r5.getTransformationMethod()
            if (r2 == 0) goto L2e
            android.text.method.TransformationMethod r2 = r5.getTransformationMethod()
            java.lang.CharSequence r1 = r2.getTransformation(r1, r5)
            java.lang.String r1 = r1.toString()
        L2e:
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            int r3 = r1.length()
            r4 = 0
            r0.getTextBounds(r1, r4, r3, r2)
            int r0 = r2.height()
            android.text.Layout r5 = r5.getLayout()
            int r5 = r5.getHeight()
            int r5 = java.lang.Math.min(r0, r5)
            return r5
    }

    private int getTextLayoutWidth() {
            r4 = this;
            int r0 = r4.getLineCount()
            r1 = 0
            r2 = 0
        L6:
            if (r2 >= r0) goto L17
            android.text.Layout r3 = r4.getLayout()
            float r3 = r3.getLineWidth(r2)
            float r1 = java.lang.Math.max(r1, r3)
            int r2 = r2 + 1
            goto L6
        L17:
            double r0 = (double) r1
            double r0 = java.lang.Math.ceil(r0)
            int r4 = (int) r0
            return r4
    }

    public final boolean a() {
            r0 = this;
            ef.a r0 = r0.f54459d
            if (r0 == 0) goto La
            boolean r0 = r0.f57325o
            if (r0 != 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    public final void b() {
            r3 = this;
            int r0 = r3.f54458Q
            r1 = 1
            if (r0 == r1) goto La
            r2 = 2
            if (r0 != r2) goto L9
            goto La
        L9:
            r1 = 0
        La:
            r2 = 0
            if (r1 == 0) goto L13
            android.graphics.drawable.Drawable r0 = r3.f54464j
            r3.setCompoundDrawablesRelative(r0, r2, r2, r2)
            return
        L13:
            r1 = 3
            if (r0 == r1) goto L2a
            r1 = 4
            if (r0 != r1) goto L1a
            goto L2a
        L1a:
            r1 = 16
            if (r0 == r1) goto L24
            r1 = 32
            if (r0 != r1) goto L23
            goto L24
        L23:
            return
        L24:
            android.graphics.drawable.Drawable r0 = r3.f54464j
            r3.setCompoundDrawablesRelative(r2, r0, r2, r2)
            return
        L2a:
            android.graphics.drawable.Drawable r0 = r3.f54464j
            r3.setCompoundDrawablesRelative(r2, r2, r0, r2)
            return
    }

    public final void c(boolean r7) {
            r6 = this;
            android.graphics.drawable.Drawable r0 = r6.f54464j
            r1 = 1
            if (r0 == 0) goto L3f
            android.graphics.drawable.Drawable r0 = r0.mutate()
            r6.f54464j = r0
            android.content.res.ColorStateList r2 = r6.f54463h
            r0.setTintList(r2)
            android.graphics.PorterDuff$Mode r0 = r6.f54462g
            if (r0 == 0) goto L19
            android.graphics.drawable.Drawable r2 = r6.f54464j
            r2.setTintMode(r0)
        L19:
            int r0 = r6.l
            if (r0 == 0) goto L1e
            goto L24
        L1e:
            android.graphics.drawable.Drawable r0 = r6.f54464j
            int r0 = r0.getIntrinsicWidth()
        L24:
            int r2 = r6.l
            if (r2 == 0) goto L29
            goto L2f
        L29:
            android.graphics.drawable.Drawable r2 = r6.f54464j
            int r2 = r2.getIntrinsicHeight()
        L2f:
            android.graphics.drawable.Drawable r3 = r6.f54464j
            int r4 = r6.f54466x
            int r5 = r6.f54467y
            int r0 = r0 + r4
            int r2 = r2 + r5
            r3.setBounds(r4, r5, r0, r2)
            android.graphics.drawable.Drawable r0 = r6.f54464j
            r0.setVisible(r1, r7)
        L3f:
            if (r7 == 0) goto L45
            r6.b()
            return
        L45:
            android.graphics.drawable.Drawable[] r7 = r6.getCompoundDrawablesRelative()
            r0 = 0
            r0 = r7[r0]
            r2 = r7[r1]
            r3 = 2
            r7 = r7[r3]
            int r4 = r6.f54458Q
            if (r4 == r1) goto L57
            if (r4 != r3) goto L5b
        L57:
            android.graphics.drawable.Drawable r1 = r6.f54464j
            if (r0 != r1) goto L75
        L5b:
            r0 = 3
            if (r4 == r0) goto L61
            r0 = 4
            if (r4 != r0) goto L65
        L61:
            android.graphics.drawable.Drawable r0 = r6.f54464j
            if (r7 != r0) goto L75
        L65:
            r7 = 16
            if (r4 == r7) goto L6f
            r7 = 32
            if (r4 != r7) goto L6e
            goto L6f
        L6e:
            return
        L6f:
            android.graphics.drawable.Drawable r7 = r6.f54464j
            if (r2 == r7) goto L74
            goto L75
        L74:
            return
        L75:
            r6.b()
            return
    }

    public final void d(int r8, int r9) {
            r7 = this;
            r0 = 2
            android.graphics.drawable.Drawable r1 = r7.f54464j
            if (r1 == 0) goto Lc0
            android.text.Layout r1 = r7.getLayout()
            if (r1 != 0) goto Ld
            goto Lc0
        Ld:
            int r1 = r7.f54458Q
            r2 = 0
            r3 = 1
            if (r1 == r3) goto L18
            if (r1 != r0) goto L16
            goto L18
        L16:
            r4 = r2
            goto L19
        L18:
            r4 = r3
        L19:
            r5 = 4
            r6 = 3
            if (r4 != 0) goto L62
            if (r1 == r6) goto L62
            if (r1 != r5) goto L22
            goto L62
        L22:
            r8 = 16
            if (r1 == r8) goto L2c
            r3 = 32
            if (r1 != r3) goto L2b
            goto L2c
        L2b:
            return
        L2c:
            r7.f54466x = r2
            if (r1 != r8) goto L36
            r7.f54467y = r2
            r7.c(r2)
            return
        L36:
            int r8 = r7.l
            if (r8 != 0) goto L40
            android.graphics.drawable.Drawable r8 = r7.f54464j
            int r8 = r8.getIntrinsicHeight()
        L40:
            int r1 = r7.getTextHeight()
            int r9 = r9 - r1
            int r1 = r7.getPaddingTop()
            int r9 = r9 - r1
            int r9 = r9 - r8
            int r8 = r7.f54455H
            int r9 = r9 - r8
            int r8 = r7.getPaddingBottom()
            int r9 = r9 - r8
            int r9 = r9 / r0
            int r8 = java.lang.Math.max(r2, r9)
            int r9 = r7.f54467y
            if (r9 == r8) goto Lc0
            r7.f54467y = r8
            r7.c(r2)
            return
        L62:
            r7.f54467y = r2
            android.text.Layout$Alignment r9 = r7.getActualTextAlignment()
            int r1 = r7.f54458Q
            if (r1 == r3) goto Lbb
            if (r1 == r6) goto Lbb
            if (r1 != r0) goto L74
            android.text.Layout$Alignment r4 = android.text.Layout.Alignment.ALIGN_NORMAL
            if (r9 == r4) goto Lbb
        L74:
            if (r1 != r5) goto L7b
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            if (r9 != r1) goto L7b
            goto Lbb
        L7b:
            int r1 = r7.l
            if (r1 != 0) goto L85
            android.graphics.drawable.Drawable r1 = r7.f54464j
            int r1 = r1.getIntrinsicWidth()
        L85:
            int r4 = r7.getTextLayoutWidth()
            int r8 = r8 - r4
            java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
            int r4 = r7.getPaddingEnd()
            int r8 = r8 - r4
            int r8 = r8 - r1
            int r1 = r7.f54455H
            int r8 = r8 - r1
            int r1 = r7.getPaddingStart()
            int r8 = r8 - r1
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_CENTER
            if (r9 != r1) goto L9f
            int r8 = r8 / r0
        L9f:
            int r9 = r7.getLayoutDirection()
            if (r9 != r3) goto La7
            r9 = r3
            goto La8
        La7:
            r9 = r2
        La8:
            int r0 = r7.f54458Q
            if (r0 != r5) goto Lad
            goto Lae
        Lad:
            r3 = r2
        Lae:
            if (r9 == r3) goto Lb1
            int r8 = -r8
        Lb1:
            int r9 = r7.f54466x
            if (r9 == r8) goto Lc0
            r7.f54466x = r8
            r7.c(r2)
            return
        Lbb:
            r7.f54466x = r2
            r7.c(r2)
        Lc0:
            return
    }

    public java.lang.String getA11yClassName() {
            r1 = this;
            java.lang.String r0 = r1.f54465k
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lb
            java.lang.String r1 = r1.f54465k
            return r1
        Lb:
            ef.a r1 = r1.f54459d
            if (r1 == 0) goto L16
            boolean r1 = r1.f57327q
            if (r1 == 0) goto L16
            java.lang.Class<android.widget.CompoundButton> r1 = android.widget.CompoundButton.class
            goto L18
        L16:
            java.lang.Class<android.widget.Button> r1 = android.widget.Button.class
        L18:
            java.lang.String r1 = r1.getName()
            return r1
    }

    @Override // android.view.View
    public android.content.res.ColorStateList getBackgroundTintList() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.getSupportBackgroundTintList()
            return r0
    }

    @Override // android.view.View
    public android.graphics.PorterDuff.Mode getBackgroundTintMode() {
            r0 = this;
            android.graphics.PorterDuff$Mode r0 = r0.getSupportBackgroundTintMode()
            return r0
    }

    public int getCornerRadius() {
            r1 = this;
            boolean r0 = r1.a()
            if (r0 == 0) goto Lb
            ef.a r1 = r1.f54459d
            int r1 = r1.f57318g
            return r1
        Lb:
            r1 = 0
            return r1
    }

    public android.graphics.drawable.Drawable getIcon() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f54464j
            return r0
    }

    public int getIconGravity() {
            r0 = this;
            int r0 = r0.f54458Q
            return r0
    }

    public int getIconPadding() {
            r0 = this;
            int r0 = r0.f54455H
            return r0
    }

    public int getIconSize() {
            r0 = this;
            int r0 = r0.l
            return r0
    }

    public android.content.res.ColorStateList getIconTint() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f54463h
            return r0
    }

    public android.graphics.PorterDuff.Mode getIconTintMode() {
            r0 = this;
            android.graphics.PorterDuff$Mode r0 = r0.f54462g
            return r0
    }

    public int getInsetBottom() {
            r0 = this;
            ef.a r0 = r0.f54459d
            int r0 = r0.f57317f
            return r0
    }

    public int getInsetTop() {
            r0 = this;
            ef.a r0 = r0.f54459d
            int r0 = r0.f57316e
            return r0
    }

    public android.content.res.ColorStateList getRippleColor() {
            r1 = this;
            boolean r0 = r1.a()
            if (r0 == 0) goto Lb
            ef.a r1 = r1.f54459d
            android.content.res.ColorStateList r1 = r1.l
            return r1
        Lb:
            r1 = 0
            return r1
    }

    @Override // Bf.n
    public Bf.j getShapeAppearanceModel() {
            r1 = this;
            boolean r0 = r1.a()
            if (r0 == 0) goto Lb
            ef.a r1 = r1.f54459d
            Bf.j r1 = r1.f57313b
            return r1
        Lb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background."
            r1.<init>(r0)
            throw r1
    }

    public android.content.res.ColorStateList getStrokeColor() {
            r1 = this;
            boolean r0 = r1.a()
            if (r0 == 0) goto Lb
            ef.a r1 = r1.f54459d
            android.content.res.ColorStateList r1 = r1.f57322k
            return r1
        Lb:
            r1 = 0
            return r1
    }

    public int getStrokeWidth() {
            r1 = this;
            boolean r0 = r1.a()
            if (r0 == 0) goto Lb
            ef.a r1 = r1.f54459d
            int r1 = r1.f57319h
            return r1
        Lb:
            r1 = 0
            return r1
    }

    @Override // p330q.C5726e
    public android.content.res.ColorStateList getSupportBackgroundTintList() {
            r1 = this;
            boolean r0 = r1.a()
            if (r0 == 0) goto Lb
            ef.a r1 = r1.f54459d
            android.content.res.ColorStateList r1 = r1.f57321j
            return r1
        Lb:
            android.content.res.ColorStateList r1 = super.getSupportBackgroundTintList()
            return r1
    }

    @Override // p330q.C5726e
    public android.graphics.PorterDuff.Mode getSupportBackgroundTintMode() {
            r1 = this;
            boolean r0 = r1.a()
            if (r0 == 0) goto Lb
            ef.a r1 = r1.f54459d
            android.graphics.PorterDuff$Mode r1 = r1.f57320i
            return r1
        Lb:
            android.graphics.PorterDuff$Mode r1 = super.getSupportBackgroundTintMode()
            return r1
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
            r0 = this;
            boolean r0 = r0.f54456L
            return r0
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
            r2 = this;
            super.onAttachedToWindow()
            boolean r0 = r2.a()
            if (r0 == 0) goto L13
            r0 = 0
            ef.a r1 = r2.f54459d
            Bf.g r0 = r1.b(r0)
            N5.b0.k(r2, r0)
        L13:
            return
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int r2) {
            r1 = this;
            int r2 = r2 + 2
            int[] r2 = super.onCreateDrawableState(r2)
            ef.a r0 = r1.f54459d
            if (r0 == 0) goto L13
            boolean r0 = r0.f57327q
            if (r0 == 0) goto L13
            int[] r0 = com.google.android.material.button.MaterialButton.f54453T
            android.view.View.mergeDrawableStates(r2, r0)
        L13:
            boolean r1 = r1.f54456L
            if (r1 == 0) goto L1c
            int[] r1 = com.google.android.material.button.MaterialButton.f54454U
            android.view.View.mergeDrawableStates(r2, r1)
        L1c:
            return r2
    }

    @Override // p330q.C5726e, android.view.View
    public final void onInitializeAccessibilityEvent(android.view.accessibility.AccessibilityEvent r2) {
            r1 = this;
            super.onInitializeAccessibilityEvent(r2)
            java.lang.String r0 = r1.getA11yClassName()
            r2.setClassName(r0)
            boolean r1 = r1.f54456L
            r2.setChecked(r1)
            return
    }

    @Override // p330q.C5726e, android.view.View
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r2) {
            r1 = this;
            super.onInitializeAccessibilityNodeInfo(r2)
            java.lang.String r0 = r1.getA11yClassName()
            r2.setClassName(r0)
            ef.a r0 = r1.f54459d
            if (r0 == 0) goto L14
            boolean r0 = r0.f57327q
            if (r0 == 0) goto L14
            r0 = 1
            goto L15
        L14:
            r0 = 0
        L15:
            r2.setCheckable(r0)
            boolean r0 = r1.f54456L
            r2.setChecked(r0)
            boolean r1 = r1.isClickable()
            r2.setClickable(r1)
            return
    }

    @Override // p330q.C5726e, android.widget.TextView, android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            super.onLayout(r1, r2, r3, r4, r5)
            int r1 = r0.getMeasuredWidth()
            int r2 = r0.getMeasuredHeight()
            r0.d(r1, r2)
            return
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(android.os.Parcelable r2) {
            r1 = this;
            boolean r0 = r2 instanceof com.google.android.material.button.MaterialButton.c
            if (r0 != 0) goto L8
            super.onRestoreInstanceState(r2)
            return
        L8:
            com.google.android.material.button.MaterialButton$c r2 = (com.google.android.material.button.MaterialButton.c) r2
            android.os.Parcelable r0 = r2.f4542a
            super.onRestoreInstanceState(r0)
            boolean r2 = r2.f54468c
            r1.setChecked(r2)
            return
    }

    @Override // android.widget.TextView, android.view.View
    public final android.os.Parcelable onSaveInstanceState() {
            r2 = this;
            android.os.Parcelable r0 = super.onSaveInstanceState()
            com.google.android.material.button.MaterialButton$c r1 = new com.google.android.material.button.MaterialButton$c
            r1.<init>(r0)
            boolean r2 = r2.f54456L
            r1.f54468c = r2
            return r1
    }

    @Override // p330q.C5726e, android.widget.TextView
    public final void onTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
            r0 = this;
            super.onTextChanged(r1, r2, r3, r4)
            int r1 = r0.getMeasuredWidth()
            int r2 = r0.getMeasuredHeight()
            r0.d(r1, r2)
            return
    }

    @Override // android.view.View
    public final boolean performClick() {
            r1 = this;
            ef.a r0 = r1.f54459d
            boolean r0 = r0.f57328r
            if (r0 == 0) goto L9
            r1.toggle()
        L9:
            boolean r1 = super.performClick()
            return r1
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
            r2 = this;
            super.refreshDrawableState()
            android.graphics.drawable.Drawable r0 = r2.f54464j
            if (r0 == 0) goto L16
            int[] r0 = r2.getDrawableState()
            android.graphics.drawable.Drawable r1 = r2.f54464j
            boolean r0 = r1.setState(r0)
            if (r0 == 0) goto L16
            r2.invalidate()
        L16:
            return
    }

    public void setA11yClassName(java.lang.String r1) {
            r0 = this;
            r0.f54465k = r1
            return
    }

    @Override // android.view.View
    public void setBackground(android.graphics.drawable.Drawable r1) {
            r0 = this;
            r0.setBackgroundDrawable(r1)
            return
    }

    @Override // android.view.View
    public void setBackgroundColor(int r3) {
            r2 = this;
            boolean r0 = r2.a()
            if (r0 == 0) goto L17
            ef.a r2 = r2.f54459d
            r0 = 0
            Bf.g r1 = r2.b(r0)
            if (r1 == 0) goto L16
            Bf.g r2 = r2.b(r0)
            r2.setTint(r3)
        L16:
            return
        L17:
            super.setBackgroundColor(r3)
            return
    }

    @Override // p330q.C5726e, android.view.View
    public void setBackgroundDrawable(android.graphics.drawable.Drawable r4) {
            r3 = this;
            boolean r0 = r3.a()
            if (r0 == 0) goto L2d
            android.graphics.drawable.Drawable r0 = r3.getBackground()
            if (r4 == r0) goto L21
            r0 = 1
            ef.a r1 = r3.f54459d
            r1.f57325o = r0
            android.content.res.ColorStateList r0 = r1.f57321j
            com.google.android.material.button.MaterialButton r2 = r1.f57312a
            r2.setSupportBackgroundTintList(r0)
            android.graphics.PorterDuff$Mode r0 = r1.f57320i
            r2.setSupportBackgroundTintMode(r0)
            super.setBackgroundDrawable(r4)
            return
        L21:
            android.graphics.drawable.Drawable r3 = r3.getBackground()
            int[] r4 = r4.getState()
            r3.setState(r4)
            return
        L2d:
            super.setBackgroundDrawable(r4)
            return
    }

    @Override // p330q.C5726e, android.view.View
    public void setBackgroundResource(int r2) {
            r1 = this;
            if (r2 == 0) goto Lb
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = Bj.a.f(r0, r2)
            goto Lc
        Lb:
            r2 = 0
        Lc:
            r1.setBackgroundDrawable(r2)
            return
    }

    @Override // android.view.View
    public void setBackgroundTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            r0.setSupportBackgroundTintList(r1)
            return
    }

    @Override // android.view.View
    public void setBackgroundTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            r0.setSupportBackgroundTintMode(r1)
            return
    }

    public void setCheckable(boolean r2) {
            r1 = this;
            boolean r0 = r1.a()
            if (r0 == 0) goto La
            ef.a r1 = r1.f54459d
            r1.f57327q = r2
        La:
            return
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean r3) {
            r2 = this;
            ef.a r0 = r2.f54459d
            if (r0 == 0) goto L54
            boolean r0 = r0.f57327q
            if (r0 == 0) goto L54
            boolean r0 = r2.isEnabled()
            if (r0 == 0) goto L54
            boolean r0 = r2.f54456L
            if (r0 == r3) goto L54
            r2.f54456L = r3
            r2.refreshDrawableState()
            android.view.ViewParent r3 = r2.getParent()
            boolean r3 = r3 instanceof com.google.android.material.button.MaterialButtonToggleGroup
            if (r3 == 0) goto L33
            android.view.ViewParent r3 = r2.getParent()
            com.google.android.material.button.MaterialButtonToggleGroup r3 = (com.google.android.material.button.MaterialButtonToggleGroup) r3
            boolean r0 = r2.f54456L
            boolean r1 = r3.f54474f
            if (r1 == 0) goto L2c
            goto L33
        L2c:
            int r1 = r2.getId()
            r3.b(r1, r0)
        L33:
            boolean r3 = r2.f54457M
            if (r3 == 0) goto L38
            goto L54
        L38:
            r3 = 1
            r2.f54457M = r3
            java.util.LinkedHashSet<com.google.android.material.button.MaterialButton$a> r3 = r2.f54460e
            java.util.Iterator r3 = r3.iterator()
        L41:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L51
            java.lang.Object r0 = r3.next()
            com.google.android.material.button.MaterialButton$a r0 = (com.google.android.material.button.MaterialButton.a) r0
            r0.a()
            goto L41
        L51:
            r3 = 0
            r2.f54457M = r3
        L54:
            return
    }

    public void setCornerRadius(int r2) {
            r1 = this;
            boolean r0 = r1.a()
            if (r0 == 0) goto L26
            ef.a r1 = r1.f54459d
            boolean r0 = r1.f57326p
            if (r0 == 0) goto L10
            int r0 = r1.f57318g
            if (r0 == r2) goto L26
        L10:
            r1.f57318g = r2
            r0 = 1
            r1.f57326p = r0
            Bf.j r0 = r1.f57313b
            float r2 = (float) r2
            Bf.j$a r0 = r0.g()
            r0.c(r2)
            Bf.j r2 = r0.a()
            r1.c(r2)
        L26:
            return
    }

    public void setCornerRadiusResource(int r2) {
            r1 = this;
            boolean r0 = r1.a()
            if (r0 == 0) goto L11
            android.content.res.Resources r0 = r1.getResources()
            int r2 = r0.getDimensionPixelSize(r2)
            r1.setCornerRadius(r2)
        L11:
            return
    }

    @Override // android.view.View
    public void setElevation(float r2) {
            r1 = this;
            super.setElevation(r2)
            boolean r0 = r1.a()
            if (r0 == 0) goto L13
            r0 = 0
            ef.a r1 = r1.f54459d
            Bf.g r1 = r1.b(r0)
            r1.l(r2)
        L13:
            return
    }

    public void setIcon(android.graphics.drawable.Drawable r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f54464j
            if (r0 == r2) goto L15
            r1.f54464j = r2
            r2 = 1
            r1.c(r2)
            int r2 = r1.getMeasuredWidth()
            int r0 = r1.getMeasuredHeight()
            r1.d(r2, r0)
        L15:
            return
    }

    public void setIconGravity(int r2) {
            r1 = this;
            int r0 = r1.f54458Q
            if (r0 == r2) goto L11
            r1.f54458Q = r2
            int r2 = r1.getMeasuredWidth()
            int r0 = r1.getMeasuredHeight()
            r1.d(r2, r0)
        L11:
            return
    }

    public void setIconPadding(int r2) {
            r1 = this;
            int r0 = r1.f54455H
            if (r0 == r2) goto L9
            r1.f54455H = r2
            r1.setCompoundDrawablePadding(r2)
        L9:
            return
    }

    public void setIconResource(int r2) {
            r1 = this;
            if (r2 == 0) goto Lb
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = Bj.a.f(r0, r2)
            goto Lc
        Lb:
            r2 = 0
        Lc:
            r1.setIcon(r2)
            return
    }

    public void setIconSize(int r2) {
            r1 = this;
            if (r2 < 0) goto Ld
            int r0 = r1.l
            if (r0 == r2) goto Lc
            r1.l = r2
            r2 = 1
            r1.c(r2)
        Lc:
            return
        Ld:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "iconSize cannot be less than 0"
            r1.<init>(r2)
            throw r1
    }

    public void setIconTint(android.content.res.ColorStateList r2) {
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f54463h
            if (r0 == r2) goto La
            r1.f54463h = r2
            r2 = 0
            r1.c(r2)
        La:
            return
    }

    public void setIconTintMode(android.graphics.PorterDuff.Mode r2) {
            r1 = this;
            android.graphics.PorterDuff$Mode r0 = r1.f54462g
            if (r0 == r2) goto La
            r1.f54462g = r2
            r2 = 0
            r1.c(r2)
        La:
            return
    }

    public void setIconTintResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            android.content.res.ColorStateList r2 = p235l2.a.b(r0, r2)
            r1.setIconTint(r2)
            return
    }

    public void setInsetBottom(int r2) {
            r1 = this;
            ef.a r1 = r1.f54459d
            int r0 = r1.f57316e
            r1.d(r0, r2)
            return
    }

    public void setInsetTop(int r2) {
            r1 = this;
            ef.a r1 = r1.f54459d
            int r0 = r1.f57317f
            r1.d(r2, r0)
            return
    }

    public void setInternalBackground(android.graphics.drawable.Drawable r1) {
            r0 = this;
            super.setBackgroundDrawable(r1)
            return
    }

    public void setOnPressedChangeListenerInternal(com.google.android.material.button.MaterialButton.b r1) {
            r0 = this;
            r0.f54461f = r1
            return
    }

    @Override // android.view.View
    public void setPressed(boolean r2) {
            r1 = this;
            com.google.android.material.button.MaterialButton$b r0 = r1.f54461f
            if (r0 == 0) goto Lb
            com.google.android.material.button.MaterialButtonToggleGroup$e r0 = (com.google.android.material.button.MaterialButtonToggleGroup.e) r0
            com.google.android.material.button.MaterialButtonToggleGroup r0 = r0.f54486a
            r0.invalidate()
        Lb:
            super.setPressed(r2)
            return
    }

    public void setRippleColor(android.content.res.ColorStateList r2) {
            r1 = this;
            boolean r0 = r1.a()
            if (r0 == 0) goto L25
            ef.a r1 = r1.f54459d
            android.content.res.ColorStateList r0 = r1.l
            if (r0 == r2) goto L25
            r1.l = r2
            com.google.android.material.button.MaterialButton r1 = r1.f57312a
            android.graphics.drawable.Drawable r0 = r1.getBackground()
            boolean r0 = r0 instanceof android.graphics.drawable.RippleDrawable
            if (r0 == 0) goto L25
            android.graphics.drawable.Drawable r1 = r1.getBackground()
            android.graphics.drawable.RippleDrawable r1 = (android.graphics.drawable.RippleDrawable) r1
            android.content.res.ColorStateList r2 = p500yf.a.c(r2)
            r1.setColor(r2)
        L25:
            return
    }

    public void setRippleColorResource(int r2) {
            r1 = this;
            boolean r0 = r1.a()
            if (r0 == 0) goto L11
            android.content.Context r0 = r1.getContext()
            android.content.res.ColorStateList r2 = p235l2.a.b(r0, r2)
            r1.setRippleColor(r2)
        L11:
            return
    }

    @Override // Bf.n
    public void setShapeAppearanceModel(Bf.j r2) {
            r1 = this;
            boolean r0 = r1.a()
            if (r0 == 0) goto Lc
            ef.a r1 = r1.f54459d
            r1.c(r2)
            return
        Lc:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background."
            r1.<init>(r2)
            throw r1
    }

    public void setShouldDrawSurfaceColorStroke(boolean r2) {
            r1 = this;
            boolean r0 = r1.a()
            if (r0 == 0) goto Ld
            ef.a r1 = r1.f54459d
            r1.f57324n = r2
            r1.f()
        Ld:
            return
    }

    public void setStrokeColor(android.content.res.ColorStateList r2) {
            r1 = this;
            boolean r0 = r1.a()
            if (r0 == 0) goto L11
            ef.a r1 = r1.f54459d
            android.content.res.ColorStateList r0 = r1.f57322k
            if (r0 == r2) goto L11
            r1.f57322k = r2
            r1.f()
        L11:
            return
    }

    public void setStrokeColorResource(int r2) {
            r1 = this;
            boolean r0 = r1.a()
            if (r0 == 0) goto L11
            android.content.Context r0 = r1.getContext()
            android.content.res.ColorStateList r2 = p235l2.a.b(r0, r2)
            r1.setStrokeColor(r2)
        L11:
            return
    }

    public void setStrokeWidth(int r2) {
            r1 = this;
            boolean r0 = r1.a()
            if (r0 == 0) goto L11
            ef.a r1 = r1.f54459d
            int r0 = r1.f57319h
            if (r0 == r2) goto L11
            r1.f57319h = r2
            r1.f()
        L11:
            return
    }

    public void setStrokeWidthResource(int r2) {
            r1 = this;
            boolean r0 = r1.a()
            if (r0 == 0) goto L11
            android.content.res.Resources r0 = r1.getResources()
            int r2 = r0.getDimensionPixelSize(r2)
            r1.setStrokeWidth(r2)
        L11:
            return
    }

    @Override // p330q.C5726e
    public void setSupportBackgroundTintList(android.content.res.ColorStateList r2) {
            r1 = this;
            boolean r0 = r1.a()
            if (r0 == 0) goto L1f
            ef.a r1 = r1.f54459d
            android.content.res.ColorStateList r0 = r1.f57321j
            if (r0 == r2) goto L1e
            r1.f57321j = r2
            r2 = 0
            Bf.g r0 = r1.b(r2)
            if (r0 == 0) goto L1e
            Bf.g r2 = r1.b(r2)
            android.content.res.ColorStateList r1 = r1.f57321j
            r2.setTintList(r1)
        L1e:
            return
        L1f:
            super.setSupportBackgroundTintList(r2)
            return
    }

    @Override // p330q.C5726e
    public void setSupportBackgroundTintMode(android.graphics.PorterDuff.Mode r2) {
            r1 = this;
            boolean r0 = r1.a()
            if (r0 == 0) goto L23
            ef.a r1 = r1.f54459d
            android.graphics.PorterDuff$Mode r0 = r1.f57320i
            if (r0 == r2) goto L22
            r1.f57320i = r2
            r2 = 0
            Bf.g r0 = r1.b(r2)
            if (r0 == 0) goto L22
            android.graphics.PorterDuff$Mode r0 = r1.f57320i
            if (r0 == 0) goto L22
            Bf.g r2 = r1.b(r2)
            android.graphics.PorterDuff$Mode r1 = r1.f57320i
            r2.setTintMode(r1)
        L22:
            return
        L23:
            super.setSupportBackgroundTintMode(r2)
            return
    }

    @Override // android.view.View
    public void setTextAlignment(int r2) {
            r1 = this;
            super.setTextAlignment(r2)
            int r2 = r1.getMeasuredWidth()
            int r0 = r1.getMeasuredHeight()
            r1.d(r2, r0)
            return
    }

    public void setToggleCheckedStateOnClick(boolean r1) {
            r0 = this;
            ef.a r0 = r0.f54459d
            r0.f57328r = r1
            return
    }

    @Override // android.widget.Checkable
    public final void toggle() {
            r1 = this;
            boolean r0 = r1.f54456L
            r0 = r0 ^ 1
            r1.setChecked(r0)
            return
    }
}
