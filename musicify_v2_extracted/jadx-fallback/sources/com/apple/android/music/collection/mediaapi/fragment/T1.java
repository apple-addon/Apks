package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f39035a;

    public T1(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f39035a = r1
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
            goto L38
        L18:
            z0.E1 r4 = Rb.n.f17006a
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r2 = r2.f39035a
            q8.tb r0 = r2.f38934d
            if (r0 == 0) goto L3b
            eightbitlab.com.blurview.BlurTarget r0 = r0.f73562X
            z0.P0 r4 = r4.b(r0)
            com.apple.android.music.collection.mediaapi.fragment.S1 r0 = new com.apple.android.music.collection.mediaapi.fragment.S1
            r0.<init>(r2)
            r2 = 47034909(0x2cdb21d, float:3.0224275E-37)
            r1 = 1
            H0.h r2 = H0.i.c(r2, r1, r0, r3)
            r0 = 56
            p506z0.F.a(r4, r2, r3, r0)
        L38:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L3b:
            java.lang.String r2 = "mBinding"
            kotlin.jvm.internal.l.m(r2)
            r2 = 0
            throw r2
    }
}
