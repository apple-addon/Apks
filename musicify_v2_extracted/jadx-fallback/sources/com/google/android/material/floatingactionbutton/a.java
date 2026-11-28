package com.google.android.material.floatingactionbutton;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton f54804a;

    public a(com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r1) {
            r0 = this;
            r0.<init>()
            r0.f54804a = r1
            return
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
    public final android.view.ViewGroup.LayoutParams a() {
            r1 = this;
            android.view.ViewGroup$LayoutParams r1 = new android.view.ViewGroup$LayoutParams
            r0 = -2
            r1.<init>(r0, r0)
            return r1
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
    public final int e() {
            r0 = this;
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = r0.f54804a
            int r0 = r0.getMeasuredHeight()
            return r0
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
    public final int g() {
            r2 = this;
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r2 = r2.f54804a
            int r0 = r2.getMeasuredWidth()
            int r1 = r2.getCollapsedPadding()
            int r1 = r1 * 2
            int r0 = r0 - r1
            int r1 = r2.f54766e0
            int r0 = r0 + r1
            int r2 = r2.f54767f0
            int r0 = r0 + r2
            return r0
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
    public final int getPaddingEnd() {
            r0 = this;
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = r0.f54804a
            int r0 = r0.f54767f0
            return r0
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
    public final int getPaddingStart() {
            r0 = this;
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = r0.f54804a
            int r0 = r0.f54766e0
            return r0
    }
}
