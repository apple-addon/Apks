package com.google.android.material.snackbar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseTransientBottomBar f55080a;

    public e(BaseTransientBottomBar baseTransientBottomBar) {
        this.f55080a = baseTransientBottomBar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f55080a.e(3);
    }
}
