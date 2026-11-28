package com.google.android.material.snackbar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.snackbar.BaseTransientBottomBar f55080a;

    public e(com.google.android.material.snackbar.BaseTransientBottomBar r1) {
            r0 = this;
            r0.<init>()
            r0.f55080a = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            com.google.android.material.snackbar.BaseTransientBottomBar r1 = r1.f55080a
            r0 = 3
            r1.e(r0)
            return
    }
}
