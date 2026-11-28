package com.apple.android.music.library.fragments;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3629l implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ eightbitlab.com.blurview.BlurTarget f44022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f44023b;

    public C3629l(eightbitlab.com.blurview.BlurTarget r1, com.apple.android.music.library.fragments.LibraryDetailsPageFragment r2) {
            r0 = this;
            r0.<init>()
            r0.f44022a = r1
            r0.f44023b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
            r2 = this;
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r4 = r4 & 3
            r0 = 2
            if (r4 != r0) goto L18
            boolean r4 = r3.j()
            if (r4 != 0) goto L14
            goto L18
        L14:
            r3.I()
            goto L2f
        L18:
            com.apple.android.music.library.fragments.k r4 = new com.apple.android.music.library.fragments.k
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r0 = r2.f44023b
            eightbitlab.com.blurview.BlurTarget r2 = r2.f44022a
            r4.<init>(r2, r0)
            r2 = 1797585206(0x6b24f936, float:1.994407E26)
            r0 = 1
            H0.h r2 = H0.i.c(r2, r0, r4, r3)
            r4 = 48
            r1 = 0
            p036bc.e.b(r1, r2, r3, r4, r0)
        L2f:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
