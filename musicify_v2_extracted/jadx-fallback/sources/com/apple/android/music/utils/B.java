package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class B implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.utils.C4184y f51057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.utils.C4184y.a f51058b;

    public B(com.apple.android.music.utils.C4184y r1, com.apple.android.music.utils.C4184y.a r2) {
            r0 = this;
            r0.<init>()
            r0.f51057a = r1
            r0.f51058b = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            com.apple.android.music.utils.y r0 = r2.f51057a
            android.os.Handler r1 = r0.f51468f
            r1.removeCallbacks(r2)
            com.apple.android.music.utils.y$a r2 = r2.f51058b
            com.apple.android.music.utils.y$a r1 = com.apple.android.music.utils.C4184y.a.FUSE_HEADER_ENRICHMENT
            if (r2 != r1) goto L11
            r0.f()
            return
        L11:
            r0.c()
            return
    }
}
