package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class B implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4184y f51057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4184y.a f51058b;

    public B(C4184y c4184y, C4184y.a aVar) {
        this.f51057a = c4184y;
        this.f51058b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4184y c4184y = this.f51057a;
        c4184y.f51468f.removeCallbacks(this);
        if (this.f51058b == C4184y.a.FUSE_HEADER_ENRICHMENT) {
            c4184y.f();
        } else {
            c4184y.c();
        }
    }
}
