package com.google.android.material.snackbar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.snackbar.BaseTransientBottomBar f55081a;

    public f(com.google.android.material.snackbar.BaseTransientBottomBar r1) {
            r0 = this;
            r0.<init>()
            r0.f55081a = r1
            return
    }

    public final void a(android.view.View r2) {
            r1 = this;
            android.view.ViewParent r0 = r2.getParent()
            if (r0 == 0) goto Lb
            r0 = 8
            r2.setVisibility(r0)
        Lb:
            com.google.android.material.snackbar.BaseTransientBottomBar r1 = r1.f55081a
            r2 = 0
            r1.c(r2)
            return
    }
}
