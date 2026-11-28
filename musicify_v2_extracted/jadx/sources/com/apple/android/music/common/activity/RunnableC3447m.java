package com.apple.android.music.common.activity;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC3447m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p451w5.d f41327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseActivity f41328b;

    public RunnableC3447m(BaseActivity baseActivity, p451w5.d dVar) {
        this.f41328b = baseActivity;
        this.f41327a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p451w5.d dVar;
        BaseActivity baseActivity = this.f41328b;
        if (baseActivity.isFinishing() || (dVar = this.f41327a) == null) {
            return;
        }
        dVar.start();
        baseActivity.f41170v0.removeCallbacks(this);
    }
}
