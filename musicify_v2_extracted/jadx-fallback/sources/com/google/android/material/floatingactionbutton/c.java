package com.google.android.material.floatingactionbutton;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.floatingactionbutton.b f54807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.floatingactionbutton.a f54808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton f54809c;

    public c(com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r1, com.google.android.material.floatingactionbutton.b r2, com.google.android.material.floatingactionbutton.a r3) {
            r0 = this;
            r0.<init>()
            r0.f54809c = r1
            r0.f54807a = r2
            r0.f54808b = r3
            return
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
    public final android.view.ViewGroup.LayoutParams a() {
            r3 = this;
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r3 = r3.f54809c
            int r1 = r3.f54773l0
            r2 = -2
            if (r1 != 0) goto La
            r1 = r2
        La:
            int r3 = r3.f54774m0
            if (r3 != 0) goto Lf
            goto L10
        Lf:
            r2 = r3
        L10:
            r0.<init>(r1, r2)
            return r0
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
    public final int e() {
            r2 = this;
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = r2.f54809c
            int r0 = r0.f54774m0
            r1 = -1
            if (r0 != r1) goto Le
            com.google.android.material.floatingactionbutton.b r2 = r2.f54807a
            int r2 = r2.e()
            return r2
        Le:
            if (r0 == 0) goto L15
            r1 = -2
            if (r0 != r1) goto L14
            goto L15
        L14:
            return r0
        L15:
            com.google.android.material.floatingactionbutton.a r2 = r2.f54808b
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r2 = r2.f54804a
            int r2 = r2.getMeasuredHeight()
            return r2
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
    public final int g() {
            r2 = this;
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = r2.f54809c
            int r0 = r0.f54773l0
            r1 = -1
            if (r0 != r1) goto Le
            com.google.android.material.floatingactionbutton.b r2 = r2.f54807a
            int r2 = r2.g()
            return r2
        Le:
            if (r0 == 0) goto L15
            r1 = -2
            if (r0 != r1) goto L14
            goto L15
        L14:
            return r0
        L15:
            com.google.android.material.floatingactionbutton.a r2 = r2.f54808b
            int r2 = r2.g()
            return r2
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
    public final int getPaddingEnd() {
            r0 = this;
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = r0.f54809c
            int r0 = r0.f54767f0
            return r0
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
    public final int getPaddingStart() {
            r0 = this;
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = r0.f54809c
            int r0 = r0.f54766e0
            return r0
    }
}
