package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3305n1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f39227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f39228b;

    public C3305n1(boolean r1, com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2) {
            r0 = this;
            r0.<init>()
            r0.f39227a = r1
            r0.f39228b = r2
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
            goto L42
        L18:
            r4 = -1070731568(0xffffffffc02deed0, float:-2.717701)
            r3.P(r4)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r4 = r2.f39228b
            boolean r0 = r3.C(r4)
            java.lang.Object r1 = r3.A()
            if (r0 != 0) goto L2e
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r0) goto L37
        L2e:
            Sa.r r1 = new Sa.r
            r0 = 3
            r1.<init>(r4, r0)
            r3.t(r1)
        L37:
            oi.a r1 = (p308oi.a) r1
            r3.J()
            r4 = 0
            boolean r2 = r2.f39227a
            p453w7.I.d(r2, r1, r3, r4)
        L42:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
