package com.apple.android.music.listennow;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.listennow.ListenNowFragment f45181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p338q8.L4 f45182b;

    public M(com.apple.android.music.listennow.ListenNowFragment r1, p338q8.L4 r2) {
            r0 = this;
            r0.<init>()
            r0.f45181a = r1
            r0.f45182b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
            r1 = this;
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r3 = r3 & 3
            r0 = 2
            if (r3 != r0) goto L18
            boolean r3 = r2.j()
            if (r3 != 0) goto L14
            goto L18
        L14:
            r2.I()
            goto L35
        L18:
            z0.E1 r3 = Rb.n.f17014i
            com.apple.android.music.listennow.ListenNowFragment r0 = r1.f45181a
            z0.P0 r3 = r3.b(r0)
            z0.E1 r0 = Rb.n.f17006a
            q8.L4 r1 = r1.f45182b
            eightbitlab.com.blurview.BlurTarget r1 = r1.f70415X
            z0.P0 r1 = r0.b(r1)
            z0.P0[] r1 = new p506z0.P0[]{r3, r1}
            H0.h r3 = com.apple.android.music.listennow.C3751a.f45214a
            r0 = 56
            p506z0.F.b(r1, r3, r2, r0)
        L35:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
