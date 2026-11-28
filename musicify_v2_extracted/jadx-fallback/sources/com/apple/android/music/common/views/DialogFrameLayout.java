package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DialogFrameLayout extends android.widget.FrameLayout implements android.view.ViewGroup.OnHierarchyChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.util.TypedValue f42271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.util.TypedValue f42272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.util.TypedValue f42273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.util.TypedValue f42274d;

    public DialogFrameLayout(android.content.Context r2) {
            r1 = this;
            r1.<init>(r2)
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            r1.f42271a = r0
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            r1.f42272b = r0
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            r1.f42273c = r0
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            r1.f42274d = r0
            r1.b(r2)
            return
    }

    public DialogFrameLayout(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            r0.f42271a = r2
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            r0.f42272b = r2
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            r0.f42273c = r2
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            r0.f42274d = r2
            r0.b(r1)
            return
    }

    public DialogFrameLayout(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            r0.f42271a = r2
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            r0.f42272b = r2
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            r0.f42273c = r2
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            r0.f42274d = r2
            r0.b(r1)
            return
    }

    public final int a(android.util.TypedValue r3, int r4) {
            r2 = this;
            android.content.Context r2 = r2.getContext()
            android.content.res.Resources r2 = r2.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            int r0 = r3.type
            r1 = 5
            if (r0 != r1) goto L17
            float r2 = r3.getDimension(r2)
        L15:
            int r2 = (int) r2
            return r2
        L17:
            r2 = 6
            if (r0 != r2) goto L20
            float r2 = (float) r4
            float r2 = r3.getFraction(r2, r2)
            goto L15
        L20:
            r2 = 0
            return r2
    }

    public final void b(android.content.Context r4) {
            r3 = this;
            android.content.res.Resources r4 = r4.getResources()
            android.content.res.Resources$Theme r4 = r4.newTheme()
            r0 = 2132082715(0x7f15001b, float:1.9805552E38)
            r1 = 1
            r4.applyStyle(r0, r1)
            r0 = 2130970177(0x7f040641, float:1.7549057E38)
            android.util.TypedValue r2 = r3.f42271a
            r4.resolveAttribute(r0, r2, r1)
            r0 = 2130970178(0x7f040642, float:1.7549059E38)
            android.util.TypedValue r2 = r3.f42272b
            r4.resolveAttribute(r0, r2, r1)
            r0 = 2130970175(0x7f04063f, float:1.7549053E38)
            android.util.TypedValue r2 = r3.f42273c
            r4.resolveAttribute(r0, r2, r1)
            r0 = 2130970176(0x7f040640, float:1.7549055E38)
            android.util.TypedValue r2 = r3.f42274d
            r4.resolveAttribute(r0, r2, r1)
            r3.setOnHierarchyChangeListener(r3)
            return
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(android.view.View r4, android.view.View r5) {
            r3 = this;
            int r5 = r3.getChildCount()
            r0 = 0
            r1 = 1
            if (r5 == 0) goto La
            r2 = r1
            goto Lb
        La:
            r2 = r0
        Lb:
            r3.setClickable(r2)
            if (r5 != r1) goto L3d
            android.view.ViewParent r3 = r4.getParent()     // Catch: java.lang.Exception -> L3d
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3     // Catch: java.lang.Exception -> L3d
        L16:
            int r5 = r3.getChildCount()     // Catch: java.lang.Exception -> L3d
            if (r0 >= r5) goto L3d
            android.view.View r5 = r3.getChildAt(r0)     // Catch: java.lang.Exception -> L3d
            int r5 = r5.getId()     // Catch: java.lang.Exception -> L3d
            int r2 = r4.getId()     // Catch: java.lang.Exception -> L3d
            if (r5 != r2) goto L32
            android.view.View r5 = r3.getChildAt(r0)     // Catch: java.lang.Exception -> L3d
            r5.setImportantForAccessibility(r1)     // Catch: java.lang.Exception -> L3d
            goto L3a
        L32:
            android.view.View r5 = r3.getChildAt(r0)     // Catch: java.lang.Exception -> L3d
            r2 = 4
            r5.setImportantForAccessibility(r2)     // Catch: java.lang.Exception -> L3d
        L3a:
            int r0 = r0 + 1
            goto L16
        L3d:
            return
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(android.view.View r4, android.view.View r5) {
            r3 = this;
            int r5 = r3.getChildCount()
            r0 = 0
            r1 = 1
            if (r5 == 0) goto La
            r2 = r1
            goto Lb
        La:
            r2 = r0
        Lb:
            r3.setClickable(r2)
            if (r5 != 0) goto L3d
            android.view.ViewParent r3 = r4.getParent()     // Catch: java.lang.Exception -> L3d
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3     // Catch: java.lang.Exception -> L3d
        L16:
            int r5 = r3.getChildCount()     // Catch: java.lang.Exception -> L3d
            if (r0 >= r5) goto L3d
            android.view.View r5 = r3.getChildAt(r0)     // Catch: java.lang.Exception -> L3d
            int r5 = r5.getId()     // Catch: java.lang.Exception -> L3d
            int r2 = r4.getId()     // Catch: java.lang.Exception -> L3d
            if (r5 != r2) goto L33
            android.view.View r5 = r3.getChildAt(r0)     // Catch: java.lang.Exception -> L3d
            r2 = 4
            r5.setImportantForAccessibility(r2)     // Catch: java.lang.Exception -> L3d
            goto L3a
        L33:
            android.view.View r5 = r3.getChildAt(r0)     // Catch: java.lang.Exception -> L3d
            r5.setImportantForAccessibility(r1)     // Catch: java.lang.Exception -> L3d
        L3a:
            int r0 = r0 + 1
            goto L16
        L3d:
            return
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int r7, int r8) {
            r6 = this;
            super.onMeasure(r7, r8)
            android.content.Context r0 = r6.getContext()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            if (r0 == 0) goto L9c
            android.content.res.Resources r0 = r6.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.orientation
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L1d
            r0 = r2
            goto L1e
        L1d:
            r0 = r1
        L1e:
            if (r0 == 0) goto L23
            android.util.TypedValue r3 = r6.f42272b
            goto L25
        L23:
            android.util.TypedValue r3 = r6.f42271a
        L25:
            if (r0 == 0) goto L2a
            android.util.TypedValue r0 = r6.f42273c
            goto L2c
        L2a:
            android.util.TypedValue r0 = r6.f42274d
        L2c:
            int r4 = r3.type
            if (r4 == 0) goto L74
            int r4 = r0.type
            if (r4 == 0) goto L74
            android.content.Context r4 = r6.getContext()
            android.content.res.Resources r4 = r4.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            int r4 = r4.widthPixels
            int r3 = r6.a(r3, r4)
            android.content.Context r4 = r6.getContext()
            android.content.res.Resources r4 = r4.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            int r4 = r4.heightPixels
            int r0 = r6.a(r0, r4)
            int r4 = r6.getMeasuredWidth()
            r5 = 1073741824(0x40000000, float:2.0)
            if (r4 <= r3) goto L66
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r5)
            r3 = r2
            goto L67
        L66:
            r3 = r1
        L67:
            int r4 = r6.getMeasuredHeight()
            if (r4 <= r0) goto L72
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r5)
            goto L75
        L72:
            r2 = r3
            goto L75
        L74:
            r2 = r1
        L75:
            int r0 = r6.getChildCount()
            if (r1 >= r0) goto L9c
            android.view.View r0 = r6.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r3 = (android.widget.FrameLayout.LayoutParams) r3
            r4 = 17
            r3.gravity = r4
            r0.setLayoutParams(r3)
            int r3 = r0.getVisibility()
            r4 = 8
            if (r3 == r4) goto L99
            if (r2 == 0) goto L99
            r6.measureChild(r0, r7, r8)
        L99:
            int r1 = r1 + 1
            goto L75
        L9c:
            return
    }
}
