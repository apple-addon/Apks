package com.google.android.material.floatingactionbutton;

import android.view.ViewGroup;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements ExtendedFloatingActionButton.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f54807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f54808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ExtendedFloatingActionButton f54809c;

    public c(ExtendedFloatingActionButton extendedFloatingActionButton, b bVar, a aVar) {
        this.f54809c = extendedFloatingActionButton;
        this.f54807a = bVar;
        this.f54808b = aVar;
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
    public final ViewGroup.LayoutParams a() {
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f54809c;
        int i10 = extendedFloatingActionButton.f54773l0;
        if (i10 == 0) {
            i10 = -2;
        }
        int i11 = extendedFloatingActionButton.f54774m0;
        return new ViewGroup.LayoutParams(i10, i11 != 0 ? i11 : -2);
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
    public final int e() {
        int i10 = this.f54809c.f54774m0;
        if (i10 == -1) {
            return this.f54807a.e();
        }
        return (i10 == 0 || i10 == -2) ? this.f54808b.f54804a.getMeasuredHeight() : i10;
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
    public final int g() {
        int i10 = this.f54809c.f54773l0;
        if (i10 == -1) {
            return this.f54807a.g();
        }
        return (i10 == 0 || i10 == -2) ? this.f54808b.g() : i10;
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
    public final int getPaddingEnd() {
        return this.f54809c.f54767f0;
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
    public final int getPaddingStart() {
        return this.f54809c.f54766e0;
    }
}
