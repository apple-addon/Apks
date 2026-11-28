package com.google.android.material.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class NavigationMenuItemView extends p365rf.h implements androidx.appcompat.view.menu.k.a {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final int[] f54894l0 = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f54895a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f54896b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f54897c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f54898d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final android.widget.CheckedTextView f54899e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public android.widget.FrameLayout f54900f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public androidx.appcompat.view.menu.h f54901g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public android.content.res.ColorStateList f54902h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f54903i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public android.graphics.drawable.Drawable f54904j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final com.google.android.material.internal.NavigationMenuItemView.a f54905k0;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends p468x2.C6757a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.internal.NavigationMenuItemView f54906d;

        public a(com.google.android.material.internal.NavigationMenuItemView r1) {
                r0 = this;
                r0.f54906d = r1
                r0.<init>()
                return
        }

        @Override // p468x2.C6757a
        public final void d(android.view.View r2, p488y2.j r3) {
                r1 = this;
                android.view.View$AccessibilityDelegate r0 = r1.f82839a
                android.view.accessibility.AccessibilityNodeInfo r3 = r3.f84798a
                r0.onInitializeAccessibilityNodeInfo(r2, r3)
                com.google.android.material.internal.NavigationMenuItemView r1 = r1.f54906d
                boolean r1 = r1.f54897c0
                r3.setCheckable(r1)
                return
        }
    }

    static {
            r0 = 16842912(0x10100a0, float:2.3694006E-38)
            int[] r0 = new int[]{r0}
            com.google.android.material.internal.NavigationMenuItemView.f54894l0 = r0
            return
    }

    public NavigationMenuItemView(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public NavigationMenuItemView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public NavigationMenuItemView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
            r2 = this;
            r2.<init>(r3, r4, r5)
            r4 = 1
            r2.f54898d0 = r4
            com.google.android.material.internal.NavigationMenuItemView$a r5 = new com.google.android.material.internal.NavigationMenuItemView$a
            r5.<init>(r2)
            r2.f54905k0 = r5
            r0 = 0
            r2.setOrientation(r0)
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r3)
            r1 = 2131558908(0x7f0d01fc, float:1.8743145E38)
            r0.inflate(r1, r2, r4)
            android.content.res.Resources r3 = r3.getResources()
            r0 = 2131165442(0x7f070102, float:1.7945101E38)
            int r3 = r3.getDimensionPixelSize(r0)
            r2.setIconSize(r3)
            r3 = 2131362545(0x7f0a02f1, float:1.8344874E38)
            android.view.View r3 = r2.findViewById(r3)
            android.widget.CheckedTextView r3 = (android.widget.CheckedTextView) r3
            r2.f54899e0 = r3
            r3.setDuplicateParentStateEnabled(r4)
            p468x2.E.k(r3, r5)
            return
    }

    private void setActionView(android.view.View r2) {
            r1 = this;
            if (r2 == 0) goto L30
            android.widget.FrameLayout r0 = r1.f54900f0
            if (r0 != 0) goto L17
            r0 = 2131362544(0x7f0a02f0, float:1.8344872E38)
            android.view.View r0 = r1.findViewById(r0)
            android.view.ViewStub r0 = (android.view.ViewStub) r0
            android.view.View r0 = r0.inflate()
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r1.f54900f0 = r0
        L17:
            android.view.ViewParent r0 = r2.getParent()
            if (r0 == 0) goto L26
            android.view.ViewParent r0 = r2.getParent()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r0.removeView(r2)
        L26:
            android.widget.FrameLayout r0 = r1.f54900f0
            r0.removeAllViews()
            android.widget.FrameLayout r1 = r1.f54900f0
            r1.addView(r2)
        L30:
            return
    }

    @Override // androidx.appcompat.view.menu.k.a
    public final void c(androidx.appcompat.view.menu.h r7) {
            r6 = this;
            r6.f54901g0 = r7
            int r0 = r7.f29457a
            if (r0 <= 0) goto L9
            r6.setId(r0)
        L9:
            boolean r0 = r7.isVisible()
            r1 = 8
            r2 = 0
            if (r0 == 0) goto L14
            r0 = r2
            goto L15
        L14:
            r0 = r1
        L15:
            r6.setVisibility(r0)
            android.graphics.drawable.Drawable r0 = r6.getBackground()
            if (r0 != 0) goto L57
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            android.content.Context r3 = r6.getContext()
            android.content.res.Resources$Theme r3 = r3.getTheme()
            r4 = 2130968914(0x7f040152, float:1.7546495E38)
            r5 = 1
            boolean r3 = r3.resolveAttribute(r4, r0, r5)
            if (r3 == 0) goto L51
            android.graphics.drawable.StateListDrawable r3 = new android.graphics.drawable.StateListDrawable
            r3.<init>()
            int[] r4 = com.google.android.material.internal.NavigationMenuItemView.f54894l0
            android.graphics.drawable.ColorDrawable r5 = new android.graphics.drawable.ColorDrawable
            int r0 = r0.data
            r5.<init>(r0)
            r3.addState(r4, r5)
            android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable
            r0.<init>(r2)
            int[] r4 = android.view.ViewGroup.EMPTY_STATE_SET
            r3.addState(r4, r0)
            goto L52
        L51:
            r3 = 0
        L52:
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            r6.setBackground(r3)
        L57:
            boolean r0 = r7.isCheckable()
            r6.setCheckable(r0)
            boolean r0 = r7.isChecked()
            r6.setChecked(r0)
            boolean r0 = r7.isEnabled()
            r6.setEnabled(r0)
            java.lang.CharSequence r0 = r7.f29461e
            r6.setTitle(r0)
            android.graphics.drawable.Drawable r0 = r7.getIcon()
            r6.setIcon(r0)
            android.view.View r0 = r7.getActionView()
            r6.setActionView(r0)
            java.lang.CharSequence r0 = r7.f29472q
            r6.setContentDescription(r0)
            java.lang.CharSequence r7 = r7.f29473r
            p330q.b0.a(r6, r7)
            androidx.appcompat.view.menu.h r7 = r6.f54901g0
            java.lang.CharSequence r0 = r7.f29461e
            android.widget.CheckedTextView r3 = r6.f54899e0
            if (r0 != 0) goto Lb5
            android.graphics.drawable.Drawable r7 = r7.getIcon()
            if (r7 != 0) goto Lb5
            androidx.appcompat.view.menu.h r7 = r6.f54901g0
            android.view.View r7 = r7.getActionView()
            if (r7 == 0) goto Lb5
            r3.setVisibility(r1)
            android.widget.FrameLayout r7 = r6.f54900f0
            if (r7 == 0) goto Lca
            android.view.ViewGroup$LayoutParams r7 = r7.getLayoutParams()
            androidx.appcompat.widget.LinearLayoutCompat$a r7 = (androidx.appcompat.widget.LinearLayoutCompat.a) r7
            r0 = -1
            r7.width = r0
            android.widget.FrameLayout r6 = r6.f54900f0
            r6.setLayoutParams(r7)
            return
        Lb5:
            r3.setVisibility(r2)
            android.widget.FrameLayout r7 = r6.f54900f0
            if (r7 == 0) goto Lca
            android.view.ViewGroup$LayoutParams r7 = r7.getLayoutParams()
            androidx.appcompat.widget.LinearLayoutCompat$a r7 = (androidx.appcompat.widget.LinearLayoutCompat.a) r7
            r0 = -2
            r7.width = r0
            android.widget.FrameLayout r6 = r6.f54900f0
            r6.setLayoutParams(r7)
        Lca:
            return
    }

    @Override // androidx.appcompat.view.menu.k.a
    public androidx.appcompat.view.menu.h getItemData() {
            r0 = this;
            androidx.appcompat.view.menu.h r0 = r0.f54901g0
            return r0
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int r2) {
            r1 = this;
            int r2 = r2 + 1
            int[] r2 = super.onCreateDrawableState(r2)
            androidx.appcompat.view.menu.h r0 = r1.f54901g0
            if (r0 == 0) goto L1d
            boolean r0 = r0.isCheckable()
            if (r0 == 0) goto L1d
            androidx.appcompat.view.menu.h r1 = r1.f54901g0
            boolean r1 = r1.isChecked()
            if (r1 == 0) goto L1d
            int[] r1 = com.google.android.material.internal.NavigationMenuItemView.f54894l0
            android.view.View.mergeDrawableStates(r2, r1)
        L1d:
            return r2
    }

    public void setCheckable(boolean r2) {
            r1 = this;
            r1.refreshDrawableState()
            boolean r0 = r1.f54897c0
            if (r0 == r2) goto L12
            r1.f54897c0 = r2
            android.widget.CheckedTextView r2 = r1.f54899e0
            r0 = 2048(0x800, float:2.87E-42)
            com.google.android.material.internal.NavigationMenuItemView$a r1 = r1.f54905k0
            r1.h(r2, r0)
        L12:
            return
    }

    public void setChecked(boolean r3) {
            r2 = this;
            r2.refreshDrawableState()
            android.widget.CheckedTextView r0 = r2.f54899e0
            r0.setChecked(r3)
            android.graphics.Typeface r1 = r0.getTypeface()
            if (r3 == 0) goto L14
            boolean r2 = r2.f54898d0
            if (r2 == 0) goto L14
            r2 = 1
            goto L15
        L14:
            r2 = 0
        L15:
            r0.setTypeface(r1, r2)
            return
    }

    public void setHorizontalPadding(int r3) {
            r2 = this;
            int r0 = r2.getPaddingTop()
            int r1 = r2.getPaddingBottom()
            r2.setPadding(r3, r0, r3, r1)
            return
    }

    public void setIcon(android.graphics.drawable.Drawable r4) {
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L21
            boolean r1 = r3.f54903i0
            if (r1 == 0) goto L1b
            android.graphics.drawable.Drawable$ConstantState r1 = r4.getConstantState()
            if (r1 != 0) goto Le
            goto L12
        Le:
            android.graphics.drawable.Drawable r4 = r1.newDrawable()
        L12:
            android.graphics.drawable.Drawable r4 = r4.mutate()
            android.content.res.ColorStateList r1 = r3.f54902h0
            r4.setTintList(r1)
        L1b:
            int r1 = r3.f54895a0
            r4.setBounds(r0, r0, r1, r1)
            goto L49
        L21:
            boolean r1 = r3.f54896b0
            if (r1 == 0) goto L49
            android.graphics.drawable.Drawable r4 = r3.f54904j0
            if (r4 != 0) goto L47
            android.content.res.Resources r4 = r3.getResources()
            android.content.Context r1 = r3.getContext()
            android.content.res.Resources$Theme r1 = r1.getTheme()
            java.lang.ThreadLocal<android.util.TypedValue> r2 = p253m2.g.f65057a
            r2 = 2131232600(0x7f080758, float:1.8081314E38)
            android.graphics.drawable.Drawable r4 = r4.getDrawable(r2, r1)
            r3.f54904j0 = r4
            if (r4 == 0) goto L47
            int r1 = r3.f54895a0
            r4.setBounds(r0, r0, r1, r1)
        L47:
            android.graphics.drawable.Drawable r4 = r3.f54904j0
        L49:
            android.widget.CheckedTextView r3 = r3.f54899e0
            r0 = 0
            r3.setCompoundDrawablesRelative(r4, r0, r0, r0)
            return
    }

    public void setIconPadding(int r1) {
            r0 = this;
            android.widget.CheckedTextView r0 = r0.f54899e0
            r0.setCompoundDrawablePadding(r1)
            return
    }

    public void setIconSize(int r1) {
            r0 = this;
            r0.f54895a0 = r1
            return
    }

    public void setIconTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            r0.f54902h0 = r1
            if (r1 == 0) goto L6
            r1 = 1
            goto L7
        L6:
            r1 = 0
        L7:
            r0.f54903i0 = r1
            androidx.appcompat.view.menu.h r1 = r0.f54901g0
            if (r1 == 0) goto L14
            android.graphics.drawable.Drawable r1 = r1.getIcon()
            r0.setIcon(r1)
        L14:
            return
    }

    public void setMaxLines(int r1) {
            r0 = this;
            android.widget.CheckedTextView r0 = r0.f54899e0
            r0.setMaxLines(r1)
            return
    }

    public void setNeedsEmptyIcon(boolean r1) {
            r0 = this;
            r0.f54896b0 = r1
            return
    }

    public void setTextAppearance(int r1) {
            r0 = this;
            android.widget.CheckedTextView r0 = r0.f54899e0
            r0.setTextAppearance(r1)
            return
    }

    public void setTextColor(android.content.res.ColorStateList r1) {
            r0 = this;
            android.widget.CheckedTextView r0 = r0.f54899e0
            r0.setTextColor(r1)
            return
    }

    public void setTitle(java.lang.CharSequence r1) {
            r0 = this;
            android.widget.CheckedTextView r0 = r0.f54899e0
            r0.setText(r1)
            return
    }
}
