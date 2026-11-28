package com.google.android.material.textfield;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.SuppressLint({"ViewConstructor"})
public final class a extends android.widget.LinearLayout {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public android.widget.ImageView.ScaleType f55277H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public android.view.View.OnLongClickListener f55278L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.CharSequence f55279M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final p330q.A f55280Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f55281T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public android.widget.EditText f55282U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final android.view.accessibility.AccessibilityManager f55283V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public p488y2.d f55284W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.material.textfield.TextInputLayout f55285a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final com.google.android.material.textfield.a.C0640a f55286a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.widget.FrameLayout f55287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.material.internal.CheckableImageButton f55288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.content.res.ColorStateList f55289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.graphics.PorterDuff.Mode f55290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.view.View.OnLongClickListener f55291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.material.internal.CheckableImageButton f55292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.material.textfield.a.d f55293h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f55294j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.LinkedHashSet<com.google.android.material.textfield.TextInputLayout.g> f55295k;
    public android.content.res.ColorStateList l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public android.graphics.PorterDuff.Mode f55296x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f55297y;

    /* JADX INFO: renamed from: com.google.android.material.textfield.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0640a extends p365rf.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.textfield.a f55298a;

        public C0640a(com.google.android.material.textfield.a r1) {
                r0 = this;
                r0.<init>()
                r0.f55298a = r1
                return
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(android.text.Editable r1) {
                r0 = this;
                com.google.android.material.textfield.a r0 = r0.f55298a
                Gf.r r0 = r0.b()
                r0.a()
                return
        }

        @Override // p365rf.w, android.text.TextWatcher
        public final void beforeTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
                r0 = this;
                com.google.android.material.textfield.a r0 = r0.f55298a
                Gf.r r0 = r0.b()
                r0.b()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements com.google.android.material.textfield.TextInputLayout.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.textfield.a f55299a;

        public b(com.google.android.material.textfield.a r1) {
                r0 = this;
                r0.<init>()
                r0.f55299a = r1
                return
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public final void a(com.google.android.material.textfield.TextInputLayout r4) {
                r3 = this;
                com.google.android.material.textfield.a r3 = r3.f55299a
                android.widget.EditText r0 = r3.f55282U
                android.widget.EditText r1 = r4.getEditText()
                if (r0 != r1) goto Lb
                return
            Lb:
                android.widget.EditText r0 = r3.f55282U
                com.google.android.material.textfield.a$a r1 = r3.f55286a0
                if (r0 == 0) goto L2a
                r0.removeTextChangedListener(r1)
                android.widget.EditText r0 = r3.f55282U
                android.view.View$OnFocusChangeListener r0 = r0.getOnFocusChangeListener()
                Gf.r r2 = r3.b()
                android.view.View$OnFocusChangeListener r2 = r2.e()
                if (r0 != r2) goto L2a
                android.widget.EditText r0 = r3.f55282U
                r2 = 0
                r0.setOnFocusChangeListener(r2)
            L2a:
                android.widget.EditText r4 = r4.getEditText()
                r3.f55282U = r4
                if (r4 == 0) goto L35
                r4.addTextChangedListener(r1)
            L35:
                Gf.r r4 = r3.b()
                android.widget.EditText r0 = r3.f55282U
                r4.m(r0)
                Gf.r r4 = r3.b()
                r3.j(r4)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements android.view.View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.textfield.a f55300a;

        public c(com.google.android.material.textfield.a r1) {
                r0 = this;
                r0.<init>()
                r0.f55300a = r1
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(android.view.View r2) {
                r1 = this;
                com.google.android.material.textfield.a r1 = r1.f55300a
                y2.d r2 = r1.f55284W
                if (r2 == 0) goto L1c
                android.view.accessibility.AccessibilityManager r2 = r1.f55283V
                if (r2 == 0) goto L1c
                java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
                boolean r0 = r1.isAttachedToWindow()
                if (r0 == 0) goto L1c
                y2.d r1 = r1.f55284W
                y2.e r0 = new y2.e
                r0.<init>(r1)
                r2.addTouchExplorationStateChangeListener(r0)
            L1c:
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(android.view.View r2) {
                r1 = this;
                com.google.android.material.textfield.a r1 = r1.f55300a
                y2.d r2 = r1.f55284W
                if (r2 == 0) goto L12
                android.view.accessibility.AccessibilityManager r1 = r1.f55283V
                if (r1 == 0) goto L12
                y2.e r0 = new y2.e
                r0.<init>(r2)
                r1.removeTouchExplorationStateChangeListener(r0)
            L12:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.util.SparseArray<Gf.r> f55301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.google.android.material.textfield.a f55302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f55303c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f55304d;

        public d(com.google.android.material.textfield.a r2, p330q.X r3) {
                r1 = this;
                r1.<init>()
                android.util.SparseArray r0 = new android.util.SparseArray
                r0.<init>()
                r1.f55301a = r0
                r1.f55302b = r2
                android.content.res.TypedArray r2 = r3.f68786b
                r3 = 28
                r0 = 0
                int r3 = r2.getResourceId(r3, r0)
                r1.f55303c = r3
                r3 = 52
                int r2 = r2.getResourceId(r3, r0)
                r1.f55304d = r2
                return
        }
    }

    public a(com.google.android.material.textfield.TextInputLayout r18, p330q.X r19) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            android.content.Context r3 = r1.getContext()
            r0.<init>(r3)
            r3 = 0
            r0.f55294j = r3
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            r4.<init>()
            r0.f55295k = r4
            com.google.android.material.textfield.a$a r4 = new com.google.android.material.textfield.a$a
            r4.<init>(r0)
            r0.f55286a0 = r4
            com.google.android.material.textfield.a$b r4 = new com.google.android.material.textfield.a$b
            r4.<init>(r0)
            android.content.Context r5 = r0.getContext()
            java.lang.String r6 = "accessibility"
            java.lang.Object r5 = r5.getSystemService(r6)
            android.view.accessibility.AccessibilityManager r5 = (android.view.accessibility.AccessibilityManager) r5
            r0.f55283V = r5
            r0.f55285a = r1
            r5 = 8
            r0.setVisibility(r5)
            r0.setOrientation(r3)
            android.widget.FrameLayout$LayoutParams r6 = new android.widget.FrameLayout$LayoutParams
            r7 = -2
            r8 = -1
            r9 = 8388613(0x800005, float:1.175495E-38)
            r6.<init>(r7, r8, r9)
            r0.setLayoutParams(r6)
            android.widget.FrameLayout r6 = new android.widget.FrameLayout
            android.content.Context r9 = r0.getContext()
            r6.<init>(r9)
            r0.f55287b = r6
            r6.setVisibility(r5)
            android.widget.LinearLayout$LayoutParams r9 = new android.widget.LinearLayout$LayoutParams
            r9.<init>(r7, r8)
            r6.setLayoutParams(r9)
            android.content.Context r9 = r0.getContext()
            android.view.LayoutInflater r9 = android.view.LayoutInflater.from(r9)
            r10 = 2131364547(0x7f0a0ac3, float:1.8348934E38)
            com.google.android.material.internal.CheckableImageButton r10 = r0.a(r0, r9, r10)
            r0.f55288c = r10
            r11 = 2131364546(0x7f0a0ac2, float:1.8348932E38)
            com.google.android.material.internal.CheckableImageButton r9 = r0.a(r6, r9, r11)
            r0.f55292g = r9
            com.google.android.material.textfield.a$d r11 = new com.google.android.material.textfield.a$d
            r11.<init>(r0, r2)
            r0.f55293h = r11
            q.A r11 = new q.A
            android.content.Context r12 = r0.getContext()
            r11.<init>(r12)
            r0.f55280Q = r11
            android.content.res.TypedArray r12 = r2.f68786b
            r13 = 38
            boolean r14 = r12.hasValue(r13)
            if (r14 == 0) goto L9e
            android.content.Context r14 = r0.getContext()
            android.content.res.ColorStateList r13 = p480xf.c.b(r14, r2, r13)
            r0.f55289d = r13
        L9e:
            r13 = 39
            boolean r14 = r12.hasValue(r13)
            r15 = 0
            if (r14 == 0) goto Lb1
            int r13 = r12.getInt(r13, r8)
            android.graphics.PorterDuff$Mode r13 = p365rf.A.e(r13, r15)
            r0.f55290e = r13
        Lb1:
            r13 = 37
            boolean r14 = r12.hasValue(r13)
            if (r14 == 0) goto Lc0
            android.graphics.drawable.Drawable r13 = r2.b(r13)
            r0.i(r13)
        Lc0:
            android.content.res.Resources r13 = r0.getResources()
            r14 = 2132018364(0x7f1404bc, float:1.9675033E38)
            java.lang.CharSequence r13 = r13.getText(r14)
            r10.setContentDescription(r13)
            java.util.WeakHashMap<android.view.View, x2.Q> r13 = p468x2.E.f82782a
            r13 = 2
            r10.setImportantForAccessibility(r13)
            r10.setClickable(r3)
            r10.setPressable(r3)
            r10.setFocusable(r3)
            r13 = 53
            boolean r14 = r12.hasValue(r13)
            if (r14 != 0) goto L109
            r14 = 32
            boolean r16 = r12.hasValue(r14)
            if (r16 == 0) goto Lf7
            android.content.Context r7 = r0.getContext()
            android.content.res.ColorStateList r7 = p480xf.c.b(r7, r2, r14)
            r0.l = r7
        Lf7:
            r7 = 33
            boolean r14 = r12.hasValue(r7)
            if (r14 == 0) goto L109
            int r7 = r12.getInt(r7, r8)
            android.graphics.PorterDuff$Mode r7 = p365rf.A.e(r7, r15)
            r0.f55296x = r7
        L109:
            r7 = 30
            boolean r14 = r12.hasValue(r7)
            r5 = 1
            if (r14 == 0) goto L138
            int r7 = r12.getInt(r7, r3)
            r0.g(r7)
            r7 = 27
            boolean r13 = r12.hasValue(r7)
            if (r13 == 0) goto L12e
            java.lang.CharSequence r7 = r12.getText(r7)
            java.lang.CharSequence r13 = r9.getContentDescription()
            if (r13 == r7) goto L12e
            r9.setContentDescription(r7)
        L12e:
            r7 = 26
            boolean r7 = r12.getBoolean(r7, r5)
            r9.setCheckable(r7)
            goto L178
        L138:
            boolean r7 = r12.hasValue(r13)
            if (r7 == 0) goto L178
            r7 = 54
            boolean r14 = r12.hasValue(r7)
            if (r14 == 0) goto L150
            android.content.Context r14 = r0.getContext()
            android.content.res.ColorStateList r7 = p480xf.c.b(r14, r2, r7)
            r0.l = r7
        L150:
            r7 = 55
            boolean r14 = r12.hasValue(r7)
            if (r14 == 0) goto L162
            int r7 = r12.getInt(r7, r8)
            android.graphics.PorterDuff$Mode r7 = p365rf.A.e(r7, r15)
            r0.f55296x = r7
        L162:
            boolean r7 = r12.getBoolean(r13, r3)
            r0.g(r7)
            r7 = 51
            java.lang.CharSequence r7 = r12.getText(r7)
            java.lang.CharSequence r13 = r9.getContentDescription()
            if (r13 == r7) goto L178
            r9.setContentDescription(r7)
        L178:
            android.content.res.Resources r7 = r0.getResources()
            r13 = 2131166359(0x7f070497, float:1.7946961E38)
            int r7 = r7.getDimensionPixelSize(r13)
            r13 = 29
            int r7 = r12.getDimensionPixelSize(r13, r7)
            if (r7 < 0) goto L21d
            int r13 = r0.f55297y
            if (r7 == r13) goto L19d
            r0.f55297y = r7
            r9.setMinimumWidth(r7)
            r9.setMinimumHeight(r7)
            r10.setMinimumWidth(r7)
            r10.setMinimumHeight(r7)
        L19d:
            r7 = 31
            boolean r13 = r12.hasValue(r7)
            if (r13 == 0) goto L1b5
            int r7 = r12.getInt(r7, r8)
            android.widget.ImageView$ScaleType r7 = Gf.s.b(r7)
            r0.f55277H = r7
            r9.setScaleType(r7)
            r10.setScaleType(r7)
        L1b5:
            r7 = 8
            r11.setVisibility(r7)
            r7 = 2131364560(0x7f0a0ad0, float:1.834896E38)
            r11.setId(r7)
            android.widget.LinearLayout$LayoutParams r7 = new android.widget.LinearLayout$LayoutParams
            r8 = 1117782016(0x42a00000, float:80.0)
            r13 = -2
            r7.<init>(r13, r13, r8)
            r11.setLayoutParams(r7)
            r11.setAccessibilityLiveRegion(r5)
            r5 = 72
            int r3 = r12.getResourceId(r5, r3)
            r11.setTextAppearance(r3)
            r3 = 73
            boolean r5 = r12.hasValue(r3)
            if (r5 == 0) goto L1e6
            android.content.res.ColorStateList r2 = r2.a(r3)
            r11.setTextColor(r2)
        L1e6:
            r2 = 71
            java.lang.CharSequence r2 = r12.getText(r2)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 == 0) goto L1f3
            goto L1f4
        L1f3:
            r15 = r2
        L1f4:
            r0.f55279M = r15
            r11.setText(r2)
            r0.n()
            r6.addView(r9)
            r0.addView(r11)
            r0.addView(r6)
            r0.addView(r10)
            java.util.LinkedHashSet<com.google.android.material.textfield.TextInputLayout$f> r2 = r1.f55199G0
            r2.add(r4)
            android.widget.EditText r2 = r1.f55236d
            if (r2 == 0) goto L214
            r4.a(r1)
        L214:
            com.google.android.material.textfield.a$c r1 = new com.google.android.material.textfield.a$c
            r1.<init>(r0)
            r0.addOnAttachStateChangeListener(r1)
            return
        L21d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "endIconSize cannot be less than 0"
            r0.<init>(r1)
            throw r0
    }

    public final com.google.android.material.internal.CheckableImageButton a(android.view.ViewGroup r3, android.view.LayoutInflater r4, int r5) {
            r2 = this;
            r0 = 2131558909(0x7f0d01fd, float:1.8743147E38)
            r1 = 0
            android.view.View r3 = r4.inflate(r0, r3, r1)
            com.google.android.material.internal.CheckableImageButton r3 = (com.google.android.material.internal.CheckableImageButton) r3
            r3.setId(r5)
            android.content.Context r2 = r2.getContext()
            boolean r2 = p480xf.c.e(r2)
            if (r2 == 0) goto L20
            android.view.ViewGroup$LayoutParams r2 = r3.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            r2.setMarginStart(r1)
        L20:
            return r3
    }

    public final Gf.r b() {
            r4 = this;
            int r0 = r4.f55294j
            com.google.android.material.textfield.a$d r4 = r4.f55293h
            android.util.SparseArray<Gf.r> r1 = r4.f55301a
            java.lang.Object r2 = r1.get(r0)
            Gf.r r2 = (Gf.r) r2
            if (r2 != 0) goto L4e
            r2 = -1
            com.google.android.material.textfield.a r3 = r4.f55302b
            if (r0 == r2) goto L45
            if (r0 == 0) goto L3f
            r2 = 1
            if (r0 == r2) goto L36
            r4 = 2
            if (r0 == r4) goto L30
            r4 = 3
            if (r0 != r4) goto L24
            Gf.q r4 = new Gf.q
            r4.<init>(r3)
            goto L4a
        L24:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Invalid end icon mode: "
            java.lang.String r0 = F9.c.a(r0, r1)
            r4.<init>(r0)
            throw r4
        L30:
            Gf.g r4 = new Gf.g
            r4.<init>(r3)
            goto L4a
        L36:
            Gf.y r2 = new Gf.y
            int r4 = r4.f55304d
            r2.<init>(r3, r4)
            r4 = r2
            goto L4a
        L3f:
            Gf.w r4 = new Gf.w
            r4.<init>(r3)
            goto L4a
        L45:
            Gf.h r4 = new Gf.h
            r4.<init>(r3)
        L4a:
            r1.append(r0, r4)
            return r4
        L4e:
            return r2
    }

    public final int c() {
            r2 = this;
            boolean r0 = r2.d()
            if (r0 != 0) goto Lf
            boolean r0 = r2.e()
            if (r0 == 0) goto Ld
            goto Lf
        Ld:
            r0 = 0
            goto L20
        Lf:
            com.google.android.material.internal.CheckableImageButton r0 = r2.f55292g
            int r1 = r0.getMeasuredWidth()
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            int r0 = r0.getMarginStart()
            int r0 = r0 + r1
        L20:
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            int r1 = r2.getPaddingEnd()
            q.A r2 = r2.f55280Q
            int r2 = r2.getPaddingEnd()
            int r2 = r2 + r1
            int r2 = r2 + r0
            return r2
    }

    public final boolean d() {
            r1 = this;
            android.widget.FrameLayout r0 = r1.f55287b
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L12
            com.google.android.material.internal.CheckableImageButton r1 = r1.f55292g
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final boolean e() {
            r0 = this;
            com.google.android.material.internal.CheckableImageButton r0 = r0.f55288c
            int r0 = r0.getVisibility()
            if (r0 != 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    public final void f(boolean r6) {
            r5 = this;
            Gf.r r0 = r5.b()
            boolean r1 = r0.k()
            com.google.android.material.internal.CheckableImageButton r2 = r5.f55292g
            r3 = 1
            if (r1 == 0) goto L1b
            boolean r1 = r2.f54887d
            boolean r4 = r0.l()
            if (r1 == r4) goto L1b
            r1 = r1 ^ r3
            r2.setChecked(r1)
            r1 = r3
            goto L1c
        L1b:
            r1 = 0
        L1c:
            boolean r4 = r0 instanceof Gf.q
            if (r4 == 0) goto L30
            boolean r4 = r2.isActivated()
            boolean r0 = r0.j()
            if (r4 == r0) goto L30
            r0 = r4 ^ 1
            r2.setActivated(r0)
            goto L31
        L30:
            r3 = r1
        L31:
            if (r6 != 0) goto L37
            if (r3 == 0) goto L36
            goto L37
        L36:
            return
        L37:
            android.content.res.ColorStateList r6 = r5.l
            com.google.android.material.textfield.TextInputLayout r5 = r5.f55285a
            Gf.s.c(r5, r2, r6)
            return
    }

    public final void g(int r9) {
            r8 = this;
            int r0 = r8.f55294j
            if (r0 != r9) goto L5
            return
        L5:
            Gf.r r0 = r8.b()
            y2.d r1 = r8.f55284W
            android.view.accessibility.AccessibilityManager r2 = r8.f55283V
            if (r1 == 0) goto L19
            if (r2 == 0) goto L19
            y2.e r3 = new y2.e
            r3.<init>(r1)
            r2.removeTouchExplorationStateChangeListener(r3)
        L19:
            r1 = 0
            r8.f55284W = r1
            r0.s()
            r8.f55294j = r9
            java.util.LinkedHashSet<com.google.android.material.textfield.TextInputLayout$g> r0 = r8.f55295k
            java.util.Iterator r0 = r0.iterator()
        L27:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L37
            java.lang.Object r3 = r0.next()
            com.google.android.material.textfield.TextInputLayout$g r3 = (com.google.android.material.textfield.TextInputLayout.g) r3
            r3.a()
            goto L27
        L37:
            r0 = 1
            if (r9 == 0) goto L3c
            r3 = r0
            goto L3d
        L3c:
            r3 = 0
        L3d:
            r8.h(r3)
            Gf.r r3 = r8.b()
            com.google.android.material.textfield.a$d r4 = r8.f55293h
            int r4 = r4.f55303c
            if (r4 != 0) goto L4e
            int r4 = r3.d()
        L4e:
            if (r4 == 0) goto L59
            android.content.Context r5 = r8.getContext()
            android.graphics.drawable.Drawable r4 = Bj.a.f(r5, r4)
            goto L5a
        L59:
            r4 = r1
        L5a:
            com.google.android.material.internal.CheckableImageButton r5 = r8.f55292g
            r5.setImageDrawable(r4)
            com.google.android.material.textfield.TextInputLayout r6 = r8.f55285a
            if (r4 == 0) goto L6f
            android.content.res.ColorStateList r4 = r8.l
            android.graphics.PorterDuff$Mode r7 = r8.f55296x
            Gf.s.a(r6, r5, r4, r7)
            android.content.res.ColorStateList r4 = r8.l
            Gf.s.c(r6, r5, r4)
        L6f:
            int r4 = r3.c()
            if (r4 == 0) goto L7d
            android.content.res.Resources r1 = r8.getResources()
            java.lang.CharSequence r1 = r1.getText(r4)
        L7d:
            java.lang.CharSequence r4 = r5.getContentDescription()
            if (r4 == r1) goto L86
            r5.setContentDescription(r1)
        L86:
            boolean r1 = r3.k()
            r5.setCheckable(r1)
            int r1 = r6.getBoxBackgroundMode()
            boolean r1 = r3.i(r1)
            if (r1 == 0) goto Ld7
            r3.r()
            y2.d r9 = r3.h()
            r8.f55284W = r9
            if (r9 == 0) goto Lb6
            if (r2 == 0) goto Lb6
            java.util.WeakHashMap<android.view.View, x2.Q> r9 = p468x2.E.f82782a
            boolean r9 = r8.isAttachedToWindow()
            if (r9 == 0) goto Lb6
            y2.d r9 = r8.f55284W
            y2.e r1 = new y2.e
            r1.<init>(r9)
            r2.addTouchExplorationStateChangeListener(r1)
        Lb6:
            android.view.View$OnClickListener r9 = r3.f()
            android.view.View$OnLongClickListener r1 = r8.f55278L
            r5.setOnClickListener(r9)
            Gf.s.d(r5, r1)
            android.widget.EditText r9 = r8.f55282U
            if (r9 == 0) goto Lcc
            r3.m(r9)
            r8.j(r3)
        Lcc:
            android.content.res.ColorStateList r9 = r8.l
            android.graphics.PorterDuff$Mode r1 = r8.f55296x
            Gf.s.a(r6, r5, r9, r1)
            r8.f(r0)
            return
        Ld7:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "The current box background mode "
            r0.<init>(r1)
            int r1 = r6.getBoxBackgroundMode()
            r0.append(r1)
            java.lang.String r1 = " is not supported by the end icon mode "
            r0.append(r1)
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            r8.<init>(r9)
            throw r8
    }

    public final void h(boolean r2) {
            r1 = this;
            boolean r0 = r1.d()
            if (r0 == r2) goto L1c
            if (r2 == 0) goto La
            r2 = 0
            goto Lc
        La:
            r2 = 8
        Lc:
            com.google.android.material.internal.CheckableImageButton r0 = r1.f55292g
            r0.setVisibility(r2)
            r1.k()
            r1.m()
            com.google.android.material.textfield.TextInputLayout r1 = r1.f55285a
            r1.q()
        L1c:
            return
    }

    public final void i(android.graphics.drawable.Drawable r3) {
            r2 = this;
            com.google.android.material.internal.CheckableImageButton r0 = r2.f55288c
            r0.setImageDrawable(r3)
            r2.l()
            android.content.res.ColorStateList r3 = r2.f55289d
            android.graphics.PorterDuff$Mode r1 = r2.f55290e
            com.google.android.material.textfield.TextInputLayout r2 = r2.f55285a
            Gf.s.a(r2, r0, r3, r1)
            return
    }

    public final void j(Gf.r r3) {
            r2 = this;
            android.widget.EditText r0 = r2.f55282U
            if (r0 != 0) goto L5
            goto L23
        L5:
            android.view.View$OnFocusChangeListener r0 = r3.e()
            if (r0 == 0) goto L14
            android.widget.EditText r0 = r2.f55282U
            android.view.View$OnFocusChangeListener r1 = r3.e()
            r0.setOnFocusChangeListener(r1)
        L14:
            android.view.View$OnFocusChangeListener r0 = r3.g()
            if (r0 == 0) goto L23
            com.google.android.material.internal.CheckableImageButton r2 = r2.f55292g
            android.view.View$OnFocusChangeListener r3 = r3.g()
            r2.setOnFocusChangeListener(r3)
        L23:
            return
    }

    public final void k() {
            r4 = this;
            com.google.android.material.internal.CheckableImageButton r0 = r4.f55292g
            int r0 = r0.getVisibility()
            r1 = 8
            r2 = 0
            if (r0 != 0) goto L13
            boolean r0 = r4.e()
            if (r0 != 0) goto L13
            r0 = r2
            goto L14
        L13:
            r0 = r1
        L14:
            android.widget.FrameLayout r3 = r4.f55287b
            r3.setVisibility(r0)
            java.lang.CharSequence r0 = r4.f55279M
            if (r0 == 0) goto L23
            boolean r0 = r4.f55281T
            if (r0 != 0) goto L23
            r0 = r2
            goto L24
        L23:
            r0 = r1
        L24:
            boolean r3 = r4.d()
            if (r3 != 0) goto L32
            boolean r3 = r4.e()
            if (r3 != 0) goto L32
            if (r0 != 0) goto L33
        L32:
            r1 = r2
        L33:
            r4.setVisibility(r1)
            return
    }

    public final void l() {
            r3 = this;
            com.google.android.material.internal.CheckableImageButton r0 = r3.f55288c
            android.graphics.drawable.Drawable r1 = r0.getDrawable()
            com.google.android.material.textfield.TextInputLayout r2 = r3.f55285a
            if (r1 == 0) goto L18
            Gf.t r1 = r2.f55250k
            boolean r1 = r1.f5466q
            if (r1 == 0) goto L18
            boolean r1 = r2.m()
            if (r1 == 0) goto L18
            r1 = 0
            goto L1a
        L18:
            r1 = 8
        L1a:
            r0.setVisibility(r1)
            r3.k()
            r3.m()
            int r3 = r3.f55294j
            if (r3 == 0) goto L28
            return
        L28:
            r2.q()
            return
    }

    public final void m() {
            r5 = this;
            com.google.android.material.textfield.TextInputLayout r0 = r5.f55285a
            android.widget.EditText r1 = r0.f55236d
            if (r1 != 0) goto L7
            return
        L7:
            boolean r1 = r5.d()
            if (r1 != 0) goto L1d
            boolean r1 = r5.e()
            if (r1 == 0) goto L14
            goto L1d
        L14:
            android.widget.EditText r1 = r0.f55236d
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            int r1 = r1.getPaddingEnd()
            goto L1e
        L1d:
            r1 = 0
        L1e:
            android.content.Context r2 = r5.getContext()
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131166183(0x7f0703e7, float:1.7946604E38)
            int r2 = r2.getDimensionPixelSize(r3)
            android.widget.EditText r3 = r0.f55236d
            int r3 = r3.getPaddingTop()
            android.widget.EditText r0 = r0.f55236d
            int r0 = r0.getPaddingBottom()
            java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
            q.A r5 = r5.f55280Q
            r5.setPaddingRelative(r2, r3, r1, r0)
            return
    }

    public final void n() {
            r4 = this;
            q.A r0 = r4.f55280Q
            int r1 = r0.getVisibility()
            java.lang.CharSequence r2 = r4.f55279M
            r3 = 0
            if (r2 == 0) goto L11
            boolean r2 = r4.f55281T
            if (r2 != 0) goto L11
            r2 = r3
            goto L13
        L11:
            r2 = 8
        L13:
            if (r1 == r2) goto L1f
            Gf.r r1 = r4.b()
            if (r2 != 0) goto L1c
            r3 = 1
        L1c:
            r1.p(r3)
        L1f:
            r4.k()
            r0.setVisibility(r2)
            com.google.android.material.textfield.TextInputLayout r4 = r4.f55285a
            r4.q()
            return
    }
}
