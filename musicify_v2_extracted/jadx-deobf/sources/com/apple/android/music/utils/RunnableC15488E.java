package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC15488E implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C15597y f52453a;

    public RunnableC15488E(C15597y c15597y) {
        this.f52453a = c15597y;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15597y c15597y = this.f52453a;
        String str = c15597y.f52862q;
        int i10 = c15597y.f52861p;
        c15597y.f52851f.removeCallbacks(this);
        c15597y.m19489c();
    }
}
