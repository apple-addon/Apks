package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S extends p108ei.a implements Nj.D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library2.J f44221a;

    public S(com.apple.android.music.library2.J r2) {
            r1 = this;
            Nj.D$a r0 = Nj.D.a.f13561a
            r1.f44221a = r2
            r1.<init>(r0)
            return
    }

    @Override // Nj.D
    public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
            r0 = this;
            com.apple.android.music.library2.J r0 = r0.f44221a
            r0.getClass()
            r0.g0()
            boolean r1 = r0.canLoadContent()
            r1 = r1 ^ 1
            r0.K(r1)
            return
    }
}
