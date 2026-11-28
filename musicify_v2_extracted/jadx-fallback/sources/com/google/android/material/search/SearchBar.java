package com.google.android.material.search;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class SearchBar extends androidx.appcompat.widget.Toolbar {

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public static final /* synthetic */ int f54928O0 = 0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final boolean f54929A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final boolean f54930B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public final p520zf.b f54931C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public final android.graphics.drawable.Drawable f54932D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public final boolean f54933E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public final boolean f54934F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public android.view.View f54935G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public final java.lang.Integer f54936H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public android.graphics.drawable.Drawable f54937I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public int f54938J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public boolean f54939K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public final Bf.g f54940L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public final android.view.accessibility.AccessibilityManager f54941M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public final J4.C1420k0 f54942N0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final android.widget.TextView f54943z0;

    /* JADX INFO: compiled from: MusicApp */
    public static class ScrollingViewBehavior extends com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f54944g;

        public ScrollingViewBehavior() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.f54944g = r0
                return
        }

        public ScrollingViewBehavior(android.content.Context r1, android.util.AttributeSet r2) {
                r0 = this;
                r0.<init>(r1, r2)
                r1 = 0
                r0.f54944g = r1
                return
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean i(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2, android.view.View r3) {
                r0 = this;
                super.i(r1, r2, r3)
                boolean r1 = r0.f54944g
                r2 = 0
                if (r1 != 0) goto L18
                boolean r1 = r3 instanceof com.google.android.material.appbar.AppBarLayout
                if (r1 == 0) goto L18
                r1 = 1
                r0.f54944g = r1
                com.google.android.material.appbar.AppBarLayout r3 = (com.google.android.material.appbar.AppBarLayout) r3
                r3.setBackgroundColor(r2)
                r0 = 0
                r3.setTargetElevation(r0)
            L18:
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends G2.a {
        public static final android.os.Parcelable.Creator<com.google.android.material.search.SearchBar.a> CREATOR = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String f54945c;

        /* JADX INFO: renamed from: com.google.android.material.search.SearchBar$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0637a implements android.os.Parcelable.ClassLoaderCreator<com.google.android.material.search.SearchBar.a> {
            @Override // android.os.Parcelable.Creator
            public final java.lang.Object createFromParcel(android.os.Parcel r2) {
                    r1 = this;
                    com.google.android.material.search.SearchBar$a r1 = new com.google.android.material.search.SearchBar$a
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final com.google.android.material.search.SearchBar.a createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                    r0 = this;
                    com.google.android.material.search.SearchBar$a r0 = new com.google.android.material.search.SearchBar$a
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final java.lang.Object[] newArray(int r1) {
                    r0 = this;
                    com.google.android.material.search.SearchBar$a[] r0 = new com.google.android.material.search.SearchBar.a[r1]
                    return r0
            }
        }

        static {
                com.google.android.material.search.SearchBar$a$a r0 = new com.google.android.material.search.SearchBar$a$a
                r0.<init>()
                com.google.android.material.search.SearchBar.a.CREATOR = r0
                return
        }

        public a(android.os.Parcel r1, java.lang.ClassLoader r2) {
                r0 = this;
                r0.<init>(r1, r2)
                java.lang.String r1 = r1.readString()
                r0.f54945c = r1
                return
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                super.writeToParcel(r1, r2)
                java.lang.String r0 = r0.f54945c
                r1.writeString(r0)
                return
        }
    }

    public SearchBar(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public SearchBar(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969536(0x7f0403c0, float:1.7547757E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public SearchBar(android.content.Context r17, android.util.AttributeSet r18, int r19) {
            r16 = this;
            r0 = r16
            r2 = r18
            r4 = r19
            r7 = 2132084065(0x7f150561, float:1.980829E38)
            r1 = r17
            android.content.Context r1 = If.a.a(r1, r2, r4, r7)
            r0.<init>(r1, r2, r4)
            r8 = -1
            r0.f54938J0 = r8
            J4.k0 r1 = new J4.k0
            r9 = 5
            r1.<init>(r0, r9)
            r0.f54942N0 = r1
            android.content.Context r1 = r0.getContext()
            if (r2 != 0) goto L24
            goto L36
        L24:
            java.lang.String r3 = "title"
            java.lang.String r5 = "http://schemas.android.com/apk/res-auto"
            java.lang.String r3 = r2.getAttributeValue(r5, r3)
            if (r3 != 0) goto L199
            java.lang.String r3 = "subtitle"
            java.lang.String r3 = r2.getAttributeValue(r5, r3)
            if (r3 != 0) goto L191
        L36:
            int r3 = r0.getDefaultNavigationIconResource()
            android.graphics.drawable.Drawable r10 = Bj.a.f(r1, r3)
            r0.f54932D0 = r10
            zf.b r3 = new zf.b
            r3.<init>()
            java.util.LinkedHashSet r5 = new java.util.LinkedHashSet
            r5.<init>()
            java.util.LinkedHashSet r5 = new java.util.LinkedHashSet
            r5.<init>()
            java.util.LinkedHashSet r5 = new java.util.LinkedHashSet
            r5.<init>()
            r0.f54931C0 = r3
            int[] r3 = We.a.f25020P
            r11 = 0
            int[] r6 = new int[r11]
            r5 = 2132084065(0x7f150561, float:1.980829E38)
            android.content.res.TypedArray r3 = p365rf.x.d(r1, r2, r3, r4, r5, r6)
            Bf.j$a r2 = Bf.j.c(r1, r2, r4, r7)
            Bf.j r2 = r2.a()
            r4 = 3
            int r4 = r3.getColor(r4, r11)
            r5 = 6
            r6 = 0
            float r5 = r3.getDimension(r5, r6)
            r7 = 4
            r12 = 1
            boolean r7 = r3.getBoolean(r7, r12)
            r0.f54930B0 = r7
            boolean r7 = r3.getBoolean(r9, r12)
            r0.f54939K0 = r7
            r7 = 8
            boolean r7 = r3.getBoolean(r7, r11)
            r9 = 7
            boolean r9 = r3.getBoolean(r9, r11)
            r0.f54934F0 = r9
            r9 = 12
            boolean r9 = r3.getBoolean(r9, r12)
            r0.f54933E0 = r9
            r9 = 9
            boolean r13 = r3.hasValue(r9)
            if (r13 == 0) goto Laa
            int r9 = r3.getColor(r9, r8)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r0.f54936H0 = r9
        Laa:
            int r9 = r3.getResourceId(r11, r8)
            java.lang.String r13 = r3.getString(r12)
            r14 = 2
            java.lang.String r14 = r3.getString(r14)
            r15 = 11
            r17 = r6
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r6 = r3.getDimension(r15, r6)
            r15 = 10
            int r11 = r3.getColor(r15, r11)
            r3.recycle()
            if (r7 != 0) goto Ldd
            android.graphics.drawable.Drawable r3 = r0.getNavigationIcon()
            if (r3 != 0) goto Ld3
            goto Ld7
        Ld3:
            android.graphics.drawable.Drawable r10 = r0.getNavigationIcon()
        Ld7:
            r0.setNavigationIcon(r10)
            r0.setNavigationIconDecorative(r12)
        Ldd:
            r0.setClickable(r12)
            r0.setFocusable(r12)
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r1)
            r3 = 2131559541(0x7f0d0475, float:1.8744429E38)
            r1.inflate(r3, r0)
            r0.f54929A0 = r12
            r1 = 2131363955(0x7f0a0873, float:1.8347733E38)
            android.view.View r1 = r0.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r0.f54943z0 = r1
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            x2.E.d.k(r0, r5)
            if (r9 == r8) goto L104
            r1.setTextAppearance(r9)
        L104:
            r0.setText(r13)
            r0.setHint(r14)
            android.graphics.drawable.Drawable r3 = r0.getNavigationIcon()
            if (r3 != 0) goto L124
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            android.content.res.Resources r3 = r0.getResources()
            r7 = 2131166079(0x7f07037f, float:1.7946393E38)
            int r3 = r3.getDimensionPixelSize(r7)
            r1.setMarginStart(r3)
        L124:
            Bf.g r1 = new Bf.g
            r1.<init>(r2)
            r0.f54940L0 = r1
            android.content.Context r2 = r0.getContext()
            r1.k(r2)
            Bf.g r1 = r0.f54940L0
            r1.l(r5)
            int r1 = (r6 > r17 ? 1 : (r6 == r17 ? 0 : -1))
            if (r1 < 0) goto L14b
            Bf.g r1 = r0.f54940L0
            Bf.g$b r2 = r1.f1316a
            r2.f1338j = r6
            r1.invalidateSelf()
            android.content.res.ColorStateList r2 = android.content.res.ColorStateList.valueOf(r11)
            r1.r(r2)
        L14b:
            r1 = 2130968914(0x7f040152, float:1.7546495E38)
            int r1 = F2.a.g(r0, r1)
            Bf.g r2 = r0.f54940L0
            android.content.res.ColorStateList r3 = android.content.res.ColorStateList.valueOf(r4)
            r2.m(r3)
            android.graphics.drawable.RippleDrawable r2 = new android.graphics.drawable.RippleDrawable
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
            Bf.g r3 = r0.f54940L0
            r2.<init>(r1, r3, r3)
            r0.setBackground(r2)
            android.content.Context r1 = r0.getContext()
            java.lang.String r2 = "accessibility"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.view.accessibility.AccessibilityManager r1 = (android.view.accessibility.AccessibilityManager) r1
            r0.f54941M0 = r1
            if (r1 == 0) goto L190
            boolean r2 = r1.isEnabled()
            if (r2 == 0) goto L188
            boolean r1 = r1.isTouchExplorationEnabled()
            if (r1 == 0) goto L188
            r0.setFocusableInTouchMode(r12)
        L188:
            zf.a r1 = new zf.a
            r1.<init>(r0)
            r0.addOnAttachStateChangeListener(r1)
        L190:
            return
        L191:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "SearchBar does not support subtitle. Use hint or text instead."
            r0.<init>(r1)
            throw r0
        L199:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "SearchBar does not support title. Use hint or text instead."
            r0.<init>(r1)
            throw r0
    }

    private void setNavigationIconDecorative(boolean r3) {
            r2 = this;
            android.widget.ImageButton r0 = p365rf.y.b(r2)
            if (r0 != 0) goto L7
            return
        L7:
            r1 = r3 ^ 1
            r0.setClickable(r1)
            r1 = r3 ^ 1
            r0.setFocusable(r1)
            android.graphics.drawable.Drawable r1 = r0.getBackground()
            if (r1 == 0) goto L19
            r2.f54937I0 = r1
        L19:
            if (r3 == 0) goto L1d
            r3 = 0
            goto L1f
        L1d:
            android.graphics.drawable.Drawable r3 = r2.f54937I0
        L1f:
            r0.setBackgroundDrawable(r3)
            r2.x()
            return
    }

    @Override // android.view.ViewGroup
    public final void addView(android.view.View r2, int r3, android.view.ViewGroup.LayoutParams r4) {
            r1 = this;
            boolean r0 = r1.f54929A0
            if (r0 == 0) goto L12
            android.view.View r0 = r1.f54935G0
            if (r0 != 0) goto L12
            boolean r0 = r2 instanceof androidx.appcompat.widget.ActionMenuView
            if (r0 != 0) goto L12
            r1.f54935G0 = r2
            r0 = 0
            r2.setAlpha(r0)
        L12:
            super.addView(r2, r3, r4)
            return
    }

    public android.view.View getCenterView() {
            r0 = this;
            android.view.View r0 = r0.f54935G0
            return r0
    }

    public float getCompatElevation() {
            r1 = this;
            Bf.g r0 = r1.f54940L0
            if (r0 == 0) goto L9
            Bf.g$b r1 = r0.f1316a
            float r1 = r1.f1340m
            return r1
        L9:
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            float r1 = x2.E.d.d(r1)
            return r1
    }

    public float getCornerSize() {
            r0 = this;
            Bf.g r0 = r0.f54940L0
            float r0 = r0.i()
            return r0
    }

    public int getDefaultMarginVerticalResource() {
            r0 = this;
            r0 = 2131166076(0x7f07037c, float:1.7946387E38)
            return r0
    }

    public int getDefaultNavigationIconResource() {
            r0 = this;
            r0 = 2131232309(0x7f080635, float:1.8080724E38)
            return r0
    }

    public java.lang.CharSequence getHint() {
            r0 = this;
            android.widget.TextView r0 = r0.f54943z0
            java.lang.CharSequence r0 = r0.getHint()
            return r0
    }

    public int getMenuResId() {
            r0 = this;
            int r0 = r0.f54938J0
            return r0
    }

    public int getStrokeColor() {
            r0 = this;
            Bf.g r0 = r0.f54940L0
            Bf.g$b r0 = r0.f1316a
            android.content.res.ColorStateList r0 = r0.f1332d
            int r0 = r0.getDefaultColor()
            return r0
    }

    public float getStrokeWidth() {
            r0 = this;
            Bf.g r0 = r0.f54940L0
            Bf.g$b r0 = r0.f1316a
            float r0 = r0.f1338j
            return r0
    }

    public java.lang.CharSequence getText() {
            r0 = this;
            android.widget.TextView r0 = r0.f54943z0
            java.lang.CharSequence r0 = r0.getText()
            return r0
    }

    public android.widget.TextView getTextView() {
            r0 = this;
            android.widget.TextView r0 = r0.f54943z0
            return r0
    }

    @Override // androidx.appcompat.widget.Toolbar
    public final void m(int r4) {
            r3 = this;
            android.view.Menu r0 = r3.getMenu()
            boolean r1 = r0 instanceof androidx.appcompat.view.menu.f
            if (r1 == 0) goto Le
            r2 = r0
            androidx.appcompat.view.menu.f r2 = (androidx.appcompat.view.menu.f) r2
            r2.y()
        Le:
            super.m(r4)
            r3.f54938J0 = r4
            if (r1 == 0) goto L1a
            androidx.appcompat.view.menu.f r0 = (androidx.appcompat.view.menu.f) r0
            r0.x()
        L1a:
            return
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r4 = this;
            super.onAttachedToWindow()
            Bf.g r0 = r4.f54940L0
            N5.b0.k(r4, r0)
            boolean r0 = r4.f54930B0
            if (r0 == 0) goto L4b
            android.view.ViewGroup$LayoutParams r0 = r4.getLayoutParams()
            boolean r0 = r0 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L4b
            android.content.res.Resources r0 = r4.getResources()
            r1 = 2131166075(0x7f07037b, float:1.7946385E38)
            int r1 = r0.getDimensionPixelSize(r1)
            int r2 = r4.getDefaultMarginVerticalResource()
            int r0 = r0.getDimensionPixelSize(r2)
            android.view.ViewGroup$LayoutParams r2 = r4.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            int r3 = r2.leftMargin
            if (r3 != 0) goto L32
            r3 = r1
        L32:
            r2.leftMargin = r3
            int r3 = r2.topMargin
            if (r3 != 0) goto L39
            r3 = r0
        L39:
            r2.topMargin = r3
            int r3 = r2.rightMargin
            if (r3 != 0) goto L40
            goto L41
        L40:
            r1 = r3
        L41:
            r2.rightMargin = r1
            int r1 = r2.bottomMargin
            if (r1 != 0) goto L48
            goto L49
        L48:
            r0 = r1
        L49:
            r2.bottomMargin = r0
        L4b:
            r4.y()
            return
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r4) {
            r3 = this;
            super.onInitializeAccessibilityNodeInfo(r4)
            java.lang.Class<android.widget.EditText> r0 = android.widget.EditText.class
            java.lang.String r0 = r0.getCanonicalName()
            r4.setClassName(r0)
            boolean r0 = r3.isEnabled()
            r4.setEditable(r0)
            java.lang.CharSequence r0 = r3.getText()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            java.lang.CharSequence r2 = r3.getHint()
            r4.setHintText(r2)
            r4.setShowingHintText(r1)
            if (r1 == 0) goto L2b
            java.lang.CharSequence r0 = r3.getHint()
        L2b:
            r4.setText(r0)
            return
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
            r2 = this;
            super.onLayout(r3, r4, r5, r6, r7)
            android.view.View r3 = r2.f54935G0
            if (r3 != 0) goto L8
            goto L42
        L8:
            int r3 = r3.getMeasuredWidth()
            int r4 = r2.getMeasuredWidth()
            int r4 = r4 / 2
            int r5 = r3 / 2
            int r4 = r4 - r5
            int r3 = r3 + r4
            android.view.View r5 = r2.f54935G0
            int r5 = r5.getMeasuredHeight()
            int r6 = r2.getMeasuredHeight()
            int r6 = r6 / 2
            int r7 = r5 / 2
            int r6 = r6 - r7
            int r5 = r5 + r6
            android.view.View r7 = r2.f54935G0
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            int r0 = r2.getLayoutDirection()
            r1 = 1
            if (r0 != r1) goto L3f
            int r0 = r2.getMeasuredWidth()
            int r0 = r0 - r3
            int r3 = r2.getMeasuredWidth()
            int r3 = r3 - r4
            r7.layout(r0, r6, r3, r5)
            goto L42
        L3f:
            r7.layout(r4, r6, r3, r5)
        L42:
            r2.x()
            return
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onMeasure(int r1, int r2) {
            r0 = this;
            super.onMeasure(r1, r2)
            android.view.View r0 = r0.f54935G0
            if (r0 == 0) goto La
            r0.measure(r1, r2)
        La:
            return
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(android.os.Parcelable r2) {
            r1 = this;
            boolean r0 = r2 instanceof com.google.android.material.search.SearchBar.a
            if (r0 != 0) goto L8
            super.onRestoreInstanceState(r2)
            return
        L8:
            com.google.android.material.search.SearchBar$a r2 = (com.google.android.material.search.SearchBar.a) r2
            android.os.Parcelable r0 = r2.f4542a
            super.onRestoreInstanceState(r0)
            java.lang.String r2 = r2.f54945c
            r1.setText(r2)
            return
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final android.os.Parcelable onSaveInstanceState() {
            r2 = this;
            com.google.android.material.search.SearchBar$a r0 = new com.google.android.material.search.SearchBar$a
            android.os.Parcelable r1 = super.onSaveInstanceState()
            r0.<init>(r1)
            java.lang.CharSequence r2 = r2.getText()
            if (r2 != 0) goto L11
            r2 = 0
            goto L15
        L11:
            java.lang.String r2 = r2.toString()
        L15:
            r0.f54945c = r2
            return r0
    }

    public void setCenterView(android.view.View r2) {
            r1 = this;
            android.view.View r0 = r1.f54935G0
            if (r0 == 0) goto La
            r1.removeView(r0)
            r0 = 0
            r1.f54935G0 = r0
        La:
            if (r2 == 0) goto Lf
            r1.addView(r2)
        Lf:
            return
    }

    public void setDefaultScrollFlagsEnabled(boolean r1) {
            r0 = this;
            r0.f54939K0 = r1
            r0.y()
            return
    }

    @Override // android.view.View
    public void setElevation(float r1) {
            r0 = this;
            super.setElevation(r1)
            Bf.g r0 = r0.f54940L0
            if (r0 == 0) goto La
            r0.l(r1)
        La:
            return
    }

    public void setHint(int r1) {
            r0 = this;
            android.widget.TextView r0 = r0.f54943z0
            r0.setHint(r1)
            return
    }

    public void setHint(java.lang.CharSequence r1) {
            r0 = this;
            android.widget.TextView r0 = r0.f54943z0
            r0.setHint(r1)
            return
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(android.graphics.drawable.Drawable r2) {
            r1 = this;
            boolean r0 = r1.f54933E0
            if (r0 == 0) goto L26
            if (r2 != 0) goto L7
            goto L26
        L7:
            java.lang.Integer r0 = r1.f54936H0
            if (r0 == 0) goto L10
            int r0 = r0.intValue()
            goto L1f
        L10:
            android.graphics.drawable.Drawable r0 = r1.f54932D0
            if (r2 != r0) goto L18
            r0 = 2130968934(0x7f040166, float:1.7546536E38)
            goto L1b
        L18:
            r0 = 2130968932(0x7f040164, float:1.7546532E38)
        L1b:
            int r0 = F2.a.g(r1, r0)
        L1f:
            android.graphics.drawable.Drawable r2 = r2.mutate()
            r2.setTint(r0)
        L26:
            super.setNavigationIcon(r2)
            return
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(android.view.View.OnClickListener r2) {
            r1 = this;
            boolean r0 = r1.f54934F0
            if (r0 == 0) goto L5
            return
        L5:
            super.setNavigationOnClickListener(r2)
            if (r2 != 0) goto Lc
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            r1.setNavigationIconDecorative(r2)
            return
    }

    public void setOnLoadAnimationFadeInEnabled(boolean r1) {
            r0 = this;
            zf.b r0 = r0.f54931C0
            r0.getClass()
            return
    }

    public void setStrokeColor(int r2) {
            r1 = this;
            int r0 = r1.getStrokeColor()
            if (r0 == r2) goto Lf
            Bf.g r1 = r1.f54940L0
            android.content.res.ColorStateList r2 = android.content.res.ColorStateList.valueOf(r2)
            r1.r(r2)
        Lf:
            return
    }

    public void setStrokeWidth(float r2) {
            r1 = this;
            float r0 = r1.getStrokeWidth()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L11
            Bf.g r1 = r1.f54940L0
            Bf.g$b r0 = r1.f1316a
            r0.f1338j = r2
            r1.invalidateSelf()
        L11:
            return
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(java.lang.CharSequence r1) {
            r0 = this;
            return
    }

    public void setText(int r1) {
            r0 = this;
            android.widget.TextView r0 = r0.f54943z0
            r0.setText(r1)
            return
    }

    public void setText(java.lang.CharSequence r1) {
            r0 = this;
            android.widget.TextView r0 = r0.f54943z0
            r0.setText(r1)
            return
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(java.lang.CharSequence r1) {
            r0 = this;
            return
    }

    public final void x() {
            r4 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 >= r1) goto L7
            return
        L7:
            int r0 = r4.getLayoutDirection()
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L10
            goto L11
        L10:
            r1 = r2
        L11:
            android.widget.ImageButton r0 = p365rf.y.b(r4)
            if (r0 == 0) goto L2e
            boolean r3 = r0.isClickable()
            if (r3 == 0) goto L2e
            if (r1 == 0) goto L29
            int r3 = r4.getWidth()
            int r0 = r0.getLeft()
            int r3 = r3 - r0
            goto L2f
        L29:
            int r3 = r0.getRight()
            goto L2f
        L2e:
            r3 = r2
        L2f:
            androidx.appcompat.widget.ActionMenuView r0 = p365rf.y.a(r4)
            if (r0 == 0) goto L46
            if (r1 == 0) goto L3d
            int r0 = r0.getRight()
            r2 = r0
            goto L46
        L3d:
            int r2 = r4.getWidth()
            int r0 = r0.getLeft()
            int r2 = r2 - r0
        L46:
            if (r1 == 0) goto L4a
            r0 = r2
            goto L4b
        L4a:
            r0 = r3
        L4b:
            int r0 = -r0
            float r0 = (float) r0
            if (r1 == 0) goto L50
            goto L51
        L50:
            r3 = r2
        L51:
            int r1 = -r3
            float r1 = (float) r1
            p233l0.C5269a0.a(r4, r0, r1)
            return
    }

    public final void y() {
            r2 = this;
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            boolean r0 = r0 instanceof com.google.android.material.appbar.AppBarLayout.e
            if (r0 == 0) goto L22
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            com.google.android.material.appbar.AppBarLayout$e r0 = (com.google.android.material.appbar.AppBarLayout.e) r0
            boolean r2 = r2.f54939K0
            r1 = 53
            if (r2 == 0) goto L1b
            int r2 = r0.f54257a
            if (r2 != 0) goto L22
            r0.f54257a = r1
            return
        L1b:
            int r2 = r0.f54257a
            if (r2 != r1) goto L22
            r2 = 0
            r0.f54257a = r2
        L22:
            return
    }
}
