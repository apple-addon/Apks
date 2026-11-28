package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC15482B implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C15597y f52435a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C15597y.a f52436b;

    public RunnableC15482B(C15597y c15597y, C15597y.a aVar) {
        this.f52435a = c15597y;
        this.f52436b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15597y c15597y = this.f52435a;
        c15597y.f52851f.removeCallbacks(this);
        if (this.f52436b == C15597y.a.FUSE_HEADER_ENRICHMENT) {
            c15597y.m19492f();
        } else {
            c15597y.m19489c();
        }
    }
}
