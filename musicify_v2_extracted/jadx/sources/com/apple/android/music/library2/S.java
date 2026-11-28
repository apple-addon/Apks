package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S extends p108ei.a implements Nj.D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J f44221a;

    /* JADX WARN: Illegal instructions before constructor call */
    public S(J j10) {
        Nj.D.a aVar = Nj.D.a.f13561a;
        this.f44221a = j10;
        super(aVar);
    }

    @Override // Nj.D
    public final void handleException(p108ei.e eVar, Throwable th2) {
        J j10 = this.f44221a;
        j10.getClass();
        j10.g0();
        j10.K(!j10.canLoadContent());
    }
}
