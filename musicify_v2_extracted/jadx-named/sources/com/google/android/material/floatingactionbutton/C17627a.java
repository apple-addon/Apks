package com.google.android.material.floatingactionbutton;

import android.view.ViewGroup;

/* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17627a implements ExtendedFloatingActionButton.InterfaceC17623i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ExtendedFloatingActionButton f56262a;

    public C17627a(ExtendedFloatingActionButton extendedFloatingActionButton) {
        this.f56262a = extendedFloatingActionButton;
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC17623i
    /* JADX INFO: renamed from: a */
    public final ViewGroup.LayoutParams mo22399a() {
        return new ViewGroup.LayoutParams(-2, -2);
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC17623i
    /* JADX INFO: renamed from: e */
    public final int mo22400e() {
        return this.f56262a.getMeasuredHeight();
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC17623i
    /* JADX INFO: renamed from: g */
    public final int mo22401g() {
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f56262a;
        return (extendedFloatingActionButton.getMeasuredWidth() - (extendedFloatingActionButton.getCollapsedPadding() * 2)) + extendedFloatingActionButton.f56223e0 + extendedFloatingActionButton.f56224f0;
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC17623i
    public final int getPaddingEnd() {
        return this.f56262a.f56224f0;
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC17623i
    public final int getPaddingStart() {
        return this.f56262a.f56223e0;
    }
}
