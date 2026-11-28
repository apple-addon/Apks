package com.apple.android.music.common.activity;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC3447m implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p451w5.d f41327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.activity.BaseActivity f41328b;

    public RunnableC3447m(com.apple.android.music.common.activity.BaseActivity r1, p451w5.d r2) {
            r0 = this;
            r0.<init>()
            r0.f41328b = r1
            r0.f41327a = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            com.apple.android.music.common.activity.BaseActivity r0 = r2.f41328b
            boolean r1 = r0.isFinishing()
            if (r1 != 0) goto L14
            w5.d r1 = r2.f41327a
            if (r1 == 0) goto L14
            r1.start()
            android.os.Handler r0 = r0.f41170v0
            r0.removeCallbacks(r2)
        L14:
            return
    }
}
