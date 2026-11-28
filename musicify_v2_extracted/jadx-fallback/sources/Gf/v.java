package Gf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class v extends p330q.C5724c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p330q.K f5481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.view.accessibility.AccessibilityManager f5482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.graphics.Rect f5483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5484h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f5485j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.content.res.ColorStateList f5486k;
    public int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public android.content.res.ColorStateList f5487x;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.widget.AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Gf.v f5488a;

        public a(Gf.v r1) {
                r0 = this;
                r0.<init>()
                r0.f5488a = r1
                return
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(android.widget.AdapterView<?> r9, android.view.View r10, int r11, long r12) {
                r8 = this;
                Gf.v r8 = r8.f5488a
                r9 = 0
                q.K r0 = r8.f5481e
                if (r11 >= 0) goto L18
                q.q r1 = r0.f68718b0
                boolean r1 = r1.isShowing()
                if (r1 != 0) goto L11
                r1 = r9
                goto L20
            L11:
                q.G r1 = r0.f68719c
                java.lang.Object r1 = r1.getSelectedItem()
                goto L20
            L18:
                android.widget.ListAdapter r1 = r8.getAdapter()
                java.lang.Object r1 = r1.getItem(r11)
            L20:
                Gf.v.a(r8, r1)
                android.widget.AdapterView$OnItemClickListener r2 = r8.getOnItemClickListener()
                if (r2 == 0) goto L6d
                if (r10 == 0) goto L32
                if (r11 >= 0) goto L2e
                goto L32
            L2e:
                r4 = r10
                r5 = r11
                r6 = r12
                goto L68
            L32:
                q.q r8 = r0.f68718b0
                boolean r8 = r8.isShowing()
                if (r8 != 0) goto L3c
                r10 = r9
                goto L43
            L3c:
                q.G r8 = r0.f68719c
                android.view.View r8 = r8.getSelectedView()
                r10 = r8
            L43:
                q.q r8 = r0.f68718b0
                boolean r8 = r8.isShowing()
                if (r8 != 0) goto L4e
                r8 = -1
            L4c:
                r11 = r8
                goto L55
            L4e:
                q.G r8 = r0.f68719c
                int r8 = r8.getSelectedItemPosition()
                goto L4c
            L55:
                q.q r8 = r0.f68718b0
                boolean r8 = r8.isShowing()
                if (r8 != 0) goto L61
                r8 = -9223372036854775808
            L5f:
                r12 = r8
                goto L2e
            L61:
                q.G r8 = r0.f68719c
                long r8 = r8.getSelectedItemId()
                goto L5f
            L68:
                q.G r3 = r0.f68719c
                r2.onItemClick(r3, r4, r5, r6)
            L6d:
                r0.dismiss()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b<T> extends android.widget.ArrayAdapter<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.content.res.ColorStateList f5489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public android.content.res.ColorStateList f5490b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Gf.v f5491c;

        public b(Gf.v r1, android.content.Context r2, int r3, java.lang.String[] r4) {
                r0 = this;
                r0.f5491c = r1
                r0.<init>(r2, r3, r4)
                r0.b()
                return
        }

        public final void b() {
                r7 = this;
                Gf.v r0 = r7.f5491c
                android.content.res.ColorStateList r1 = r0.f5487x
                r2 = 0
                if (r1 == 0) goto L9
                r3 = 1
                goto La
            L9:
                r3 = r2
            La:
                r4 = 0
                if (r3 != 0) goto Lf
                r5 = r4
                goto L29
            Lf:
                r3 = 16842919(0x10100a7, float:2.3694026E-38)
                int[] r3 = new int[]{r3}
                int r1 = r1.getColorForState(r3, r2)
                int[] r1 = new int[]{r1, r2}
                int[] r5 = new int[r2]
                int[][] r3 = new int[][]{r3, r5}
                android.content.res.ColorStateList r5 = new android.content.res.ColorStateList
                r5.<init>(r3, r1)
            L29:
                r7.f5490b = r5
                int r1 = r0.l
                if (r1 == 0) goto L6d
                android.content.res.ColorStateList r1 = r0.f5487x
                if (r1 == 0) goto L6d
                r1 = 16843623(0x1010367, float:2.3696E-38)
                r3 = -16842919(0xfffffffffefeff59, float:-1.6947488E38)
                int[] r1 = new int[]{r1, r3}
                r4 = 16842913(0x10100a1, float:2.369401E-38)
                int[] r3 = new int[]{r4, r3}
                android.content.res.ColorStateList r4 = r0.f5487x
                int r4 = r4.getColorForState(r3, r2)
                android.content.res.ColorStateList r5 = r0.f5487x
                int r5 = r5.getColorForState(r1, r2)
                int r6 = r0.l
                int r4 = p272n2.a.g(r4, r6)
                int r6 = r0.l
                int r5 = p272n2.a.g(r5, r6)
                int r0 = r0.l
                int[] r0 = new int[]{r4, r5, r0}
                int[] r2 = new int[r2]
                int[][] r1 = new int[][]{r3, r1, r2}
                android.content.res.ColorStateList r4 = new android.content.res.ColorStateList
                r4.<init>(r1, r0)
            L6d:
                r7.f5489a = r4
                return
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public final android.view.View getView(int r3, android.view.View r4, android.view.ViewGroup r5) {
                r2 = this;
                android.view.View r3 = super.getView(r3, r4, r5)
                boolean r4 = r3 instanceof android.widget.TextView
                if (r4 == 0) goto L43
                r4 = r3
                android.widget.TextView r4 = (android.widget.TextView) r4
                Gf.v r5 = r2.f5491c
                android.text.Editable r0 = r5.getText()
                java.lang.String r0 = r0.toString()
                java.lang.CharSequence r1 = r4.getText()
                boolean r0 = r0.contentEquals(r1)
                r1 = 0
                if (r0 == 0) goto L3e
                int r0 = r5.l
                if (r0 == 0) goto L3e
                android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable
                int r5 = r5.l
                r0.<init>(r5)
                android.content.res.ColorStateList r5 = r2.f5490b
                if (r5 == 0) goto L3d
                android.content.res.ColorStateList r5 = r2.f5489a
                r0.setTintList(r5)
                android.graphics.drawable.RippleDrawable r5 = new android.graphics.drawable.RippleDrawable
                android.content.res.ColorStateList r2 = r2.f5490b
                r5.<init>(r2, r0, r1)
                r1 = r5
                goto L3e
            L3d:
                r1 = r0
            L3e:
                java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
                r4.setBackground(r1)
            L43:
                return r3
        }
    }

    public v(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public v(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130968662(0x7f040056, float:1.7545984E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public v(android.content.Context r8, android.util.AttributeSet r9, int r10) {
            r7 = this;
            r0 = 0
            android.content.Context r8 = If.a.a(r8, r9, r10, r0)
            r7.<init>(r8, r9, r10)
            android.graphics.Rect r8 = new android.graphics.Rect
            r8.<init>()
            r7.f5483g = r8
            android.content.Context r1 = r7.getContext()
            int[] r3 = We.a.f25053x
            r5 = 2132083852(0x7f15048c, float:1.9807858E38)
            int[] r6 = new int[r0]
            r2 = r9
            r4 = r10
            android.content.res.TypedArray r8 = p365rf.x.d(r1, r2, r3, r4, r5, r6)
            boolean r9 = r8.hasValue(r0)
            r10 = 0
            if (r9 == 0) goto L30
            int r9 = r8.getInt(r0, r0)
            if (r9 != 0) goto L30
            r7.setKeyListener(r10)
        L30:
            r9 = 3
            r2 = 2131559517(0x7f0d045d, float:1.874438E38)
            int r9 = r8.getResourceId(r9, r2)
            r7.f5484h = r9
            r9 = 2131166328(0x7f070478, float:1.7946898E38)
            r2 = 1
            int r9 = r8.getDimensionPixelOffset(r2, r9)
            float r9 = (float) r9
            r7.f5485j = r9
            r9 = 2
            boolean r3 = r8.hasValue(r9)
            if (r3 == 0) goto L56
            int r3 = r8.getColor(r9, r0)
            android.content.res.ColorStateList r3 = android.content.res.ColorStateList.valueOf(r3)
            r7.f5486k = r3
        L56:
            r3 = 4
            int r3 = r8.getColor(r3, r0)
            r7.l = r3
            r3 = 5
            android.content.res.ColorStateList r3 = p480xf.c.a(r1, r8, r3)
            r7.f5487x = r3
            java.lang.String r3 = "accessibility"
            java.lang.Object r3 = r1.getSystemService(r3)
            android.view.accessibility.AccessibilityManager r3 = (android.view.accessibility.AccessibilityManager) r3
            r7.f5482f = r3
            q.K r3 = new q.K
            r4 = 2130969471(0x7f04037f, float:1.7547625E38)
            r3.<init>(r1, r10, r4)
            r7.f5481e = r3
            r3.f68716a0 = r2
            q.q r10 = r3.f68718b0
            r10.setFocusable(r2)
            r3.f68705L = r7
            q.q r10 = r3.f68718b0
            r10.setInputMethodMode(r9)
            android.widget.ListAdapter r9 = r7.getAdapter()
            r3.n(r9)
            Gf.v$a r9 = new Gf.v$a
            r9.<init>(r7)
            r3.f68706M = r9
            r9 = 6
            boolean r10 = r8.hasValue(r9)
            if (r10 == 0) goto La2
            int r9 = r8.getResourceId(r9, r0)
            r7.setSimpleItems(r9)
        La2:
            r8.recycle()
            return
    }

    public static void a(Gf.v r1, java.lang.Object r2) {
            java.lang.CharSequence r2 = r1.convertSelectionToString(r2)
            r0 = 0
            r1.setText(r2, r0)
            return
    }

    public final com.google.android.material.textfield.TextInputLayout b() {
            r1 = this;
            android.view.ViewParent r1 = r1.getParent()
        L4:
            if (r1 == 0) goto L12
            boolean r0 = r1 instanceof com.google.android.material.textfield.TextInputLayout
            if (r0 == 0) goto Ld
            com.google.android.material.textfield.TextInputLayout r1 = (com.google.android.material.textfield.TextInputLayout) r1
            return r1
        Ld:
            android.view.ViewParent r1 = r1.getParent()
            goto L4
        L12:
            r1 = 0
            return r1
    }

    public final boolean c() {
            r2 = this;
            android.view.accessibility.AccessibilityManager r2 = r2.f5482f
            if (r2 == 0) goto Lb
            boolean r0 = r2.isTouchExplorationEnabled()
            if (r0 == 0) goto Lb
            goto L3e
        Lb:
            if (r2 == 0) goto L40
            boolean r0 = r2.isEnabled()
            if (r0 != 0) goto L14
            goto L40
        L14:
            r0 = 16
            java.util.List r2 = r2.getEnabledAccessibilityServiceList(r0)
            if (r2 == 0) goto L40
            java.util.Iterator r2 = r2.iterator()
        L20:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L40
            java.lang.Object r0 = r2.next()
            android.accessibilityservice.AccessibilityServiceInfo r0 = (android.accessibilityservice.AccessibilityServiceInfo) r0
            java.lang.String r1 = r0.getSettingsActivityName()
            if (r1 == 0) goto L20
            java.lang.String r0 = r0.getSettingsActivityName()
            java.lang.String r1 = "SwitchAccess"
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L20
        L3e:
            r2 = 1
            return r2
        L40:
            r2 = 0
            return r2
    }

    @Override // android.widget.AutoCompleteTextView
    public final void dismissDropDown() {
            r1 = this;
            boolean r0 = r1.c()
            if (r0 == 0) goto Lc
            q.K r1 = r1.f5481e
            r1.dismiss()
            return
        Lc:
            super.dismissDropDown()
            return
    }

    public android.content.res.ColorStateList getDropDownBackgroundTintList() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f5486k
            return r0
    }

    @Override // android.widget.TextView
    public java.lang.CharSequence getHint() {
            r2 = this;
            com.google.android.material.textfield.TextInputLayout r0 = r2.b()
            if (r0 == 0) goto Lf
            boolean r1 = r0.f55249j0
            if (r1 == 0) goto Lf
            java.lang.CharSequence r2 = r0.getHint()
            return r2
        Lf:
            java.lang.CharSequence r2 = super.getHint()
            return r2
    }

    public float getPopupElevation() {
            r0 = this;
            float r0 = r0.f5485j
            return r0
    }

    public int getSimpleItemSelectedColor() {
            r0 = this;
            int r0 = r0.l
            return r0
    }

    public android.content.res.ColorStateList getSimpleItemSelectedRippleColor() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f5487x
            return r0
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
            r3 = this;
            super.onAttachedToWindow()
            com.google.android.material.textfield.TextInputLayout r0 = r3.b()
            if (r0 == 0) goto L2c
            boolean r0 = r0.f55249j0
            if (r0 == 0) goto L2c
            java.lang.CharSequence r0 = super.getHint()
            if (r0 != 0) goto L2c
            java.lang.String r0 = android.os.Build.MANUFACTURER
            java.lang.String r1 = ""
            if (r0 == 0) goto L20
            java.util.Locale r2 = java.util.Locale.ENGLISH
            java.lang.String r0 = r0.toLowerCase(r2)
            goto L21
        L20:
            r0 = r1
        L21:
            java.lang.String r2 = "meizu"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L2c
            r3.setHint(r1)
        L2c:
            return
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    public final void onDetachedFromWindow() {
            r0 = this;
            super.onDetachedFromWindow()
            q.K r0 = r0.f5481e
            r0.dismiss()
            return
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int r14, int r15) {
            r13 = this;
            super.onMeasure(r14, r15)
            int r15 = android.view.View.MeasureSpec.getMode(r14)
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r15 != r0) goto Lb3
            int r15 = r13.getMeasuredWidth()
            android.widget.ListAdapter r0 = r13.getAdapter()
            com.google.android.material.textfield.TextInputLayout r1 = r13.b()
            r2 = 0
            if (r0 == 0) goto La0
            if (r1 != 0) goto L1e
            goto La0
        L1e:
            int r3 = r13.getMeasuredWidth()
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r2)
            int r4 = r13.getMeasuredHeight()
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r2)
            q.K r5 = r13.f5481e
            q.q r6 = r5.f68718b0
            boolean r6 = r6.isShowing()
            if (r6 != 0) goto L3a
            r6 = -1
            goto L40
        L3a:
            q.G r6 = r5.f68719c
            int r6 = r6.getSelectedItemPosition()
        L40:
            int r6 = java.lang.Math.max(r2, r6)
            int r7 = r0.getCount()
            int r6 = r6 + 15
            int r6 = java.lang.Math.min(r7, r6)
            int r7 = r6 + (-15)
            int r7 = java.lang.Math.max(r2, r7)
            r8 = 0
            r9 = r7
            r10 = r8
            r7 = r2
        L58:
            if (r9 >= r6) goto L83
            int r11 = r0.getItemViewType(r9)
            if (r11 == r2) goto L62
            r10 = r8
            r2 = r11
        L62:
            android.view.View r10 = r0.getView(r9, r10, r1)
            android.view.ViewGroup$LayoutParams r11 = r10.getLayoutParams()
            if (r11 != 0) goto L75
            android.view.ViewGroup$LayoutParams r11 = new android.view.ViewGroup$LayoutParams
            r12 = -2
            r11.<init>(r12, r12)
            r10.setLayoutParams(r11)
        L75:
            r10.measure(r3, r4)
            int r11 = r10.getMeasuredWidth()
            int r7 = java.lang.Math.max(r7, r11)
            int r9 = r9 + 1
            goto L58
        L83:
            q.q r0 = r5.f68718b0
            android.graphics.drawable.Drawable r0 = r0.getBackground()
            if (r0 == 0) goto L96
            android.graphics.Rect r2 = r13.f5483g
            r0.getPadding(r2)
            int r0 = r2.left
            int r2 = r2.right
            int r0 = r0 + r2
            int r7 = r7 + r0
        L96:
            com.google.android.material.internal.CheckableImageButton r0 = r1.getEndIconView()
            int r0 = r0.getMeasuredWidth()
            int r2 = r0 + r7
        La0:
            int r15 = java.lang.Math.max(r15, r2)
            int r14 = android.view.View.MeasureSpec.getSize(r14)
            int r14 = java.lang.Math.min(r15, r14)
            int r15 = r13.getMeasuredHeight()
            r13.setMeasuredDimension(r14, r15)
        Lb3:
            return
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean r2) {
            r1 = this;
            boolean r0 = r1.c()
            if (r0 == 0) goto L7
            return
        L7:
            super.onWindowFocusChanged(r2)
            return
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends android.widget.ListAdapter & android.widget.Filterable> void setAdapter(T r1) {
            r0 = this;
            super.setAdapter(r1)
            q.K r1 = r0.f5481e
            android.widget.ListAdapter r0 = r0.getAdapter()
            r1.n(r0)
            return
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            super.setDropDownBackgroundDrawable(r1)
            q.K r0 = r0.f5481e
            if (r0 == 0) goto La
            r0.p(r1)
        La:
            return
    }

    public void setDropDownBackgroundTint(int r1) {
            r0 = this;
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
            r0.setDropDownBackgroundTintList(r1)
            return
    }

    public void setDropDownBackgroundTintList(android.content.res.ColorStateList r2) {
            r1 = this;
            r1.f5486k = r2
            android.graphics.drawable.Drawable r2 = r1.getDropDownBackground()
            boolean r0 = r2 instanceof Bf.g
            if (r0 == 0) goto L11
            Bf.g r2 = (Bf.g) r2
            android.content.res.ColorStateList r1 = r1.f5486k
            r2.m(r1)
        L11:
            return
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(android.widget.AdapterView.OnItemSelectedListener r1) {
            r0 = this;
            super.setOnItemSelectedListener(r1)
            q.K r1 = r0.f5481e
            android.widget.AdapterView$OnItemSelectedListener r0 = r0.getOnItemSelectedListener()
            r1.f68707Q = r0
            return
    }

    @Override // android.widget.TextView
    public void setRawInputType(int r1) {
            r0 = this;
            super.setRawInputType(r1)
            com.google.android.material.textfield.TextInputLayout r0 = r0.b()
            if (r0 == 0) goto Lc
            r0.s()
        Lc:
            return
    }

    public void setSimpleItemSelectedColor(int r1) {
            r0 = this;
            r0.l = r1
            android.widget.ListAdapter r1 = r0.getAdapter()
            boolean r1 = r1 instanceof Gf.v.b
            if (r1 == 0) goto L13
            android.widget.ListAdapter r0 = r0.getAdapter()
            Gf.v$b r0 = (Gf.v.b) r0
            r0.b()
        L13:
            return
    }

    public void setSimpleItemSelectedRippleColor(android.content.res.ColorStateList r1) {
            r0 = this;
            r0.f5487x = r1
            android.widget.ListAdapter r1 = r0.getAdapter()
            boolean r1 = r1 instanceof Gf.v.b
            if (r1 == 0) goto L13
            android.widget.ListAdapter r0 = r0.getAdapter()
            Gf.v$b r0 = (Gf.v.b) r0
            r0.b()
        L13:
            return
    }

    public void setSimpleItems(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            java.lang.String[] r2 = r0.getStringArray(r2)
            r1.setSimpleItems(r2)
            return
    }

    public void setSimpleItems(java.lang.String[] r4) {
            r3 = this;
            Gf.v$b r0 = new Gf.v$b
            android.content.Context r1 = r3.getContext()
            int r2 = r3.f5484h
            r0.<init>(r3, r1, r2, r4)
            r3.setAdapter(r0)
            return
    }

    @Override // android.widget.AutoCompleteTextView
    public final void showDropDown() {
            r1 = this;
            boolean r0 = r1.c()
            if (r0 == 0) goto Lc
            q.K r1 = r1.f5481e
            r1.a()
            return
        Lc:
            super.showDropDown()
            return
    }
}
