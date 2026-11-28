package com.google.android.material.snackbar;

import android.view.View;

/* JADX INFO: renamed from: com.google.android.material.snackbar.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17666f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseTransientBottomBar f56549a;

    public C17666f(BaseTransientBottomBar baseTransientBottomBar) {
        this.f56549a = baseTransientBottomBar;
    }

    /* JADX INFO: renamed from: a */
    public final void m22497a(View view) {
        if (view.getParent() != null) {
            view.setVisibility(8);
        }
        this.f56549a.m22482c(0);
    }
}
