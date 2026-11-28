package com.google.android.material.floatingactionbutton;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17628b implements ExtendedFloatingActionButton.InterfaceC17623i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17627a f56263a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ExtendedFloatingActionButton f56264b;

    public C17628b(ExtendedFloatingActionButton extendedFloatingActionButton, C17627a c17627a) {
        this.f56264b = extendedFloatingActionButton;
        this.f56263a = c17627a;
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC17623i
    /* JADX INFO: renamed from: a */
    public final ViewGroup.LayoutParams mo22399a() {
        int i10 = this.f56264b.f56231m0;
        if (i10 == 0) {
            i10 = -2;
        }
        return new ViewGroup.LayoutParams(-1, i10);
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC17623i
    /* JADX INFO: renamed from: e */
    public final int mo22400e() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f56264b;
        int i10 = extendedFloatingActionButton.f56231m0;
        ExtendedFloatingActionButton extendedFloatingActionButton2 = this.f56263a.f56262a;
        if (i10 != -1) {
            return (i10 == 0 || i10 == -2) ? extendedFloatingActionButton2.getMeasuredHeight() : i10;
        }
        if (!(extendedFloatingActionButton.getParent() instanceof View)) {
            return extendedFloatingActionButton2.getMeasuredHeight();
        }
        View view = (View) extendedFloatingActionButton.getParent();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null || layoutParams.height != -2) {
            return (view.getHeight() - ((!(extendedFloatingActionButton.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) extendedFloatingActionButton.getLayoutParams()) == null) ? 0 : marginLayoutParams.topMargin + marginLayoutParams.bottomMargin)) - (view.getPaddingBottom() + view.getPaddingTop());
        }
        return extendedFloatingActionButton2.getMeasuredHeight();
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC17623i
    /* JADX INFO: renamed from: g */
    public final int mo22401g() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f56264b;
        boolean z10 = extendedFloatingActionButton.getParent() instanceof View;
        C17627a c17627a = this.f56263a;
        if (!z10) {
            return c17627a.mo22401g();
        }
        View view = (View) extendedFloatingActionButton.getParent();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null || layoutParams.width != -2) {
            return (view.getWidth() - ((!(extendedFloatingActionButton.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) extendedFloatingActionButton.getLayoutParams()) == null) ? 0 : marginLayoutParams.leftMargin + marginLayoutParams.rightMargin)) - (view.getPaddingRight() + view.getPaddingLeft());
        }
        return c17627a.mo22401g();
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC17623i
    public final int getPaddingEnd() {
        return this.f56264b.f56224f0;
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC17623i
    public final int getPaddingStart() {
        return this.f56264b.f56223e0;
    }
}
