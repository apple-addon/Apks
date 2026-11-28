package com.apple.android.music.library3;

/* JADX INFO: renamed from: com.apple.android.music.library3.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3723z extends p108ei.a implements Nj.D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.C f44819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44820b;

    public C3723z(com.apple.android.music.library3.LibraryComposeContentFragment r2, androidx.lifecycle.C r3) {
            r1 = this;
            Nj.D$a r0 = Nj.D.a.f13561a
            r1.f44819a = r3
            r1.f44820b = r2
            r1.<init>(r0)
            return
    }

    @Override // Nj.D
    public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
            r2 = this;
            androidx.lifecycle.C r3 = r2.f44819a
            androidx.lifecycle.x r3 = E.a.g(r3)
            com.apple.android.music.library3.x r0 = new com.apple.android.music.library3.x
            com.apple.android.music.library3.LibraryComposeContentFragment r2 = r2.f44820b
            r1 = 0
            r0.<init>(r2, r4, r1)
            r2 = 3
            Nj.C1699g.c(r3, r1, r1, r0, r2)
            return
    }
}
