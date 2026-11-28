package com.google.android.material.floatingactionbutton;

import android.view.ViewGroup;

/* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17629c implements ExtendedFloatingActionButton.InterfaceC17623i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17628b f56265a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17627a f56266b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ExtendedFloatingActionButton f56267c;

    public C17629c(ExtendedFloatingActionButton extendedFloatingActionButton, C17628b c17628b, C17627a c17627a) {
        this.f56267c = extendedFloatingActionButton;
        this.f56265a = c17628b;
        this.f56266b = c17627a;
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC17623i
    /* JADX INFO: renamed from: a */
    public final ViewGroup.LayoutParams mo22399a() {
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f56267c;
        int i10 = extendedFloatingActionButton.f56230l0;
        if (i10 == 0) {
            i10 = -2;
        }
        int i11 = extendedFloatingActionButton.f56231m0;
        return new ViewGroup.LayoutParams(i10, i11 != 0 ? i11 : -2);
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC17623i
    /* JADX INFO: renamed from: e */
    public final int mo22400e() {
        int i10 = this.f56267c.f56231m0;
        if (i10 == -1) {
            return this.f56265a.mo22400e();
        }
        return (i10 == 0 || i10 == -2) ? this.f56266b.f56262a.getMeasuredHeight() : i10;
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC17623i
    /* JADX INFO: renamed from: g */
    public final int mo22401g() {
        int i10 = this.f56267c.f56230l0;
        if (i10 == -1) {
            return this.f56265a.mo22401g();
        }
        return (i10 == 0 || i10 == -2) ? this.f56266b.mo22401g() : i10;
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC17623i
    public final int getPaddingEnd() {
        return this.f56267c.f56224f0;
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC17623i
    public final int getPaddingStart() {
        return this.f56267c.f56223e0;
    }
}
