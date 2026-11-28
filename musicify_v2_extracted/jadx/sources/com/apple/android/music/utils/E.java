package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class E implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4184y f51075a;

    public E(C4184y c4184y) {
        this.f51075a = c4184y;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4184y c4184y = this.f51075a;
        String str = c4184y.f51478q;
        int i10 = c4184y.f51477p;
        c4184y.f51468f.removeCallbacks(this);
        c4184y.c();
    }
}
