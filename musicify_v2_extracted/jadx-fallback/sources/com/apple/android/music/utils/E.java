package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class E implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.utils.C4184y f51075a;

    public E(com.apple.android.music.utils.C4184y r1) {
            r0 = this;
            r0.<init>()
            r0.f51075a = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            com.apple.android.music.utils.y r0 = r2.f51075a
            java.lang.String r1 = r0.f51478q
            int r1 = r0.f51477p
            android.os.Handler r1 = r0.f51468f
            r1.removeCallbacks(r2)
            r0.c()
            return
    }
}
