package com.google.android.material.floatingactionbutton;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.floatingactionbutton.a f54805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton f54806b;

    public b(com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r1, com.google.android.material.floatingactionbutton.a r2) {
            r0 = this;
            r0.<init>()
            r0.f54806b = r1
            r0.f54805a = r2
            return
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
    public final android.view.ViewGroup.LayoutParams a() {
            r2 = this;
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r2 = r2.f54806b
            int r2 = r2.f54774m0
            if (r2 != 0) goto L9
            r2 = -2
        L9:
            r1 = -1
            r0.<init>(r1, r2)
            return r0
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
    public final int e() {
            r4 = this;
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = r4.f54806b
            int r1 = r0.f54774m0
            com.google.android.material.floatingactionbutton.a r4 = r4.f54805a
            r2 = -1
            r3 = -2
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r4 = r4.f54804a
            if (r1 != r2) goto L55
            android.view.ViewParent r1 = r0.getParent()
            boolean r1 = r1 instanceof android.view.View
            if (r1 != 0) goto L19
            int r4 = r4.getMeasuredHeight()
            return r4
        L19:
            android.view.ViewParent r1 = r0.getParent()
            android.view.View r1 = (android.view.View) r1
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            if (r2 == 0) goto L2e
            int r2 = r2.height
            if (r2 != r3) goto L2e
            int r4 = r4.getMeasuredHeight()
            return r4
        L2e:
            int r4 = r1.getPaddingTop()
            int r2 = r1.getPaddingBottom()
            int r2 = r2 + r4
            android.view.ViewGroup$LayoutParams r4 = r0.getLayoutParams()
            boolean r4 = r4 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r4 == 0) goto L4d
            android.view.ViewGroup$LayoutParams r4 = r0.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
            if (r4 == 0) goto L4d
            int r0 = r4.topMargin
            int r4 = r4.bottomMargin
            int r0 = r0 + r4
            goto L4e
        L4d:
            r0 = 0
        L4e:
            int r4 = r1.getHeight()
            int r4 = r4 - r0
            int r4 = r4 - r2
            return r4
        L55:
            if (r1 == 0) goto L5b
            if (r1 != r3) goto L5a
            goto L5b
        L5a:
            return r1
        L5b:
            int r4 = r4.getMeasuredHeight()
            return r4
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
    public final int g() {
            r4 = this;
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = r4.f54806b
            android.view.ViewParent r1 = r0.getParent()
            boolean r1 = r1 instanceof android.view.View
            com.google.android.material.floatingactionbutton.a r4 = r4.f54805a
            if (r1 != 0) goto L11
            int r4 = r4.g()
            return r4
        L11:
            android.view.ViewParent r1 = r0.getParent()
            android.view.View r1 = (android.view.View) r1
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            if (r2 == 0) goto L27
            int r2 = r2.width
            r3 = -2
            if (r2 != r3) goto L27
            int r4 = r4.g()
            return r4
        L27:
            int r4 = r1.getPaddingLeft()
            int r2 = r1.getPaddingRight()
            int r2 = r2 + r4
            android.view.ViewGroup$LayoutParams r4 = r0.getLayoutParams()
            boolean r4 = r4 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r4 == 0) goto L46
            android.view.ViewGroup$LayoutParams r4 = r0.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
            if (r4 == 0) goto L46
            int r0 = r4.leftMargin
            int r4 = r4.rightMargin
            int r0 = r0 + r4
            goto L47
        L46:
            r0 = 0
        L47:
            int r4 = r1.getWidth()
            int r4 = r4 - r0
            int r4 = r4 - r2
            return r4
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
    public final int getPaddingEnd() {
            r0 = this;
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = r0.f54806b
            int r0 = r0.f54767f0
            return r0
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
    public final int getPaddingStart() {
            r0 = this;
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = r0.f54806b
            int r0 = r0.f54766e0
            return r0
    }
}
