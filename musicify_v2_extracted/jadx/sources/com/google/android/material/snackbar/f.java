package com.google.android.material.snackbar;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseTransientBottomBar f55081a;

    public f(BaseTransientBottomBar baseTransientBottomBar) {
        this.f55081a = baseTransientBottomBar;
    }

    public final void a(View view) {
        if (view.getParent() != null) {
            view.setVisibility(8);
        }
        this.f55081a.c(0);
    }
}
