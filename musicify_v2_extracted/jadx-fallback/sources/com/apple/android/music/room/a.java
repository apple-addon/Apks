package com.apple.android.music.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.room.BaseMediaApiRoomFragment<java.lang.Object, com.airbnb.epoxy.r> f48620a;

    public a(com.apple.android.music.room.BaseMediaApiRoomFragment<java.lang.Object, com.airbnb.epoxy.r> r1) {
            r0 = this;
            r0.<init>()
            r0.f48620a = r1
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
            goto L2d
        L18:
            z0.E1 r3 = Rb.n.f17006a
            com.apple.android.music.room.BaseMediaApiRoomFragment<java.lang.Object, com.airbnb.epoxy.r> r1 = r1.f48620a
            q8.n4 r1 = r1.f48554b
            if (r1 == 0) goto L30
            eightbitlab.com.blurview.BlurTarget r1 = r1.f73036Y
            z0.P0 r1 = r3.b(r1)
            H0.h r3 = com.apple.android.music.room.e.f48624a
            r0 = 56
            p506z0.F.a(r1, r3, r2, r0)
        L2d:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L30:
            java.lang.String r1 = "mBinding"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }
}
